class Solution {
    public int jump(int[] nums) {
        int result = 0;

        int[] range = new int[]{0,0};

        while(range[1] < nums.length -1){
            result++;

            int maxJump = 0;
            for(int i = range[0]; i <= range[1]; i++){
                maxJump = Math.max(maxJump, nums[i] + i);
            }

            range[0] = range[1] + 1;
            range[1] = maxJump;
        }

        return result;
    }
}
