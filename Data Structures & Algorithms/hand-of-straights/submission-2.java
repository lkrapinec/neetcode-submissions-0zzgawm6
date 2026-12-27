class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        Map<Integer, Integer> cardAmounts = new HashMap<>();

        for(int card : hand){
            cardAmounts.put(card, cardAmounts.getOrDefault(card, 0) + 1);
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a,b) -> Integer.compare(a,b));

        for(Map.Entry<Integer, Integer> entry : cardAmounts.entrySet()){
            minHeap.offer(entry.getKey());
        }
        
        while(!minHeap.isEmpty()){
            if(minHeap.size() < groupSize){
                return false;
            }

            int prev = -1;
            Set<Integer> used = new HashSet<>();

            for(int i = 0; i < groupSize; i++){
                int card = minHeap.poll();

                if(prev != -1 && card != prev + 1){
                    return false;
                }
                prev = card;

                int amount = cardAmounts.get(card);
                amount--;

                if(amount <= 0){
                    cardAmounts.remove(card);
                }else{
                    cardAmounts.put(card, amount);
                    used.add(card);
                }
            }

            for(Integer card : used){
                minHeap.offer(card);
            }
        }

        return true;
    }
}
