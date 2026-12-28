class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean[] isValid = new boolean[3];

        for (int[] triplet : triplets) {
            if (triplet[0] > target[0] || triplet[1] > target[1] || triplet[2] > target[2]) {
                continue;
            }

            for (int i = 0; i < 3; i++) {
                if (triplet[i] == target[i]) {
                    isValid[i] = true;
                }
            }
        }

        return isValid[0] && isValid[1] && isValid[2];
    }
}
