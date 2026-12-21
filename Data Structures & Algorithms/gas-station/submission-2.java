class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int sumCost = 0;
        int sumGas = 0;

        int length = gas.length;
        for(int i = 0; i < length; i++){
            sumCost += cost[i];
            sumGas += gas[i];
        }

        if(sumCost > sumGas){
            return -1;
        }

        int result = 0;
        int sum = 0;
        for(int i = 0; i < length; i++){
            sum += gas[i] - cost[i];

            if(sum < 0){
                result = i + 1;
                sum = 0;
            }

            
        }

        return result;
    }
}
