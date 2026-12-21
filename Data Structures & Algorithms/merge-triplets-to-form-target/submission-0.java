class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        
        boolean[] isTriplet = new boolean[3];
        for(int[] triplet : triplets){
            if(triplet[0] == target[0] && triplet[1] <= target[1] && triplet[2] <= target[2]){
                isTriplet[0] = true;
            }

            if(triplet[0] <= target[0] && triplet[1] == target[1] && triplet[2] <= target[2]){
                isTriplet[1] = true;
            }

            if(triplet[0] <= target[0] && triplet[1] <= target[1] && triplet[2] == target[2]){
                isTriplet[2] = true;
            }
        }

        return isTriplet[0] && isTriplet[1] && isTriplet[2];
    }
}
