class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int length = gas.length;
        
        int validPosition = 0;
        int currentGas = 0;
        int total = 0;

        for(int i = 0; i < length; i++){
            int diff = gas[i] - cost[i];
            currentGas += diff;
            total += diff;
            
            if(currentGas < 0){
               validPosition = i + 1;
               currentGas = 0;
            }
        }

        return total < 0 ? -1 : validPosition;
    }
}
