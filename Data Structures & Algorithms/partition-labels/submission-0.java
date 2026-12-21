class Solution {
    public List<Integer> partitionLabels(String s) {
        Map<Character, Integer> ends = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            ends.put(s.charAt(i), i);
        }

        int end = ends.get(s.charAt(0));
        int start = 0;
        List<Integer> result = new ArrayList<>();
        for(int i = 0; i < s.length(); i++){
             if(ends.get(s.charAt(i)) > end){
                end = ends.get(s.charAt(i));
            }

            if(i == end){
                result.add(end - start + 1);
                start = i + 1;
                end = -1;
                continue;
            }

           
        }
        
        return result;
    }
}


