class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        
        boolean[] isTriplet = new boolean[3];
        for(int[] triplet : triplets){
            if(triplet[0] > target[0] || triplet[1] > target[1] || triplet[2] > target[2]){
                continue;
            }

            isTriplet[0] = triplet[0] == target[0] || isTriplet[0];
            isTriplet[1] = triplet[1] == target[1] || isTriplet[1];
            isTriplet[2] = triplet[2] == target[2] || isTriplet[2];
        }

        return isTriplet[0] && isTriplet[1] && isTriplet[2];
    }
}
