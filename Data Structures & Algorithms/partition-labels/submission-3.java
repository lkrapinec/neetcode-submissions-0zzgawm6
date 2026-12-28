class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character, Integer> charToLastPosition = new HashMap<>();

        int length = s.length();

        for (int i = 0; i < length; i++) {
            charToLastPosition.put(s.charAt(i), i);
        }

        List<Integer> result = new ArrayList<>();
        int start = 0;
        int end = 0;
        for (int i = 0; i < length; i++) {
            int lastPosition = charToLastPosition.get(s.charAt(i));
            end = Math.max(end, lastPosition);
            if (i == end) {
                result.add(end - start + 1);
                start = i + 1;
                end = i + 1;
            }
        }

        return result;
    }
}

// x = [0, 3]
// y = [1, 4]
// z = [5, 7]