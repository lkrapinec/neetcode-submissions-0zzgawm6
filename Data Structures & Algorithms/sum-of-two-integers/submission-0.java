class Solution {
    public int getSum(int a, int b) {
        int xor = (a ^ b);
        int carry = (a & b) << 1;
        while(carry != 0){
            int tmp = (xor & carry) << 1;
            xor = xor ^ carry;
            carry = tmp;
        }

        return xor;
    }
}