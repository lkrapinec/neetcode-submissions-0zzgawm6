class Solution {
    public int splitArray(int[] nums, int k) {
        int right = 0;
        int left = nums[0];
        for(int num : nums){
            right += num;
            left = Math.max(left, num);
        }
        int result = right;
        while(left <= right){
            int middle = left + (right - left) / 2;

            int arrays = 1;
            int sum = 0;
            for(int num : nums){
                if(sum + num > middle){
                    arrays++;
                    sum = 0;
                }

                sum += num;
            }

            if(arrays <= k){
                result = middle;
                right = middle - 1;
            }else{
                left = middle + 1;
            }
        }

        return result;
    }
}