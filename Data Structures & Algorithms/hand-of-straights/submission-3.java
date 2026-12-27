class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if(hand.length % groupSize != 0){
            return false;
        }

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

            int first = minHeap.peek();
            for(int card = first; card < first + groupSize; card++){
                if(!cardAmounts.containsKey(card)){
                    return false;
                }
                

                int amount = cardAmounts.get(card);
                amount--;

                if(amount <= 0){
                    cardAmounts.remove(card);
                    if(card != minHeap.peek()){
                        return false;
                    }

                    minHeap.poll();

                }else{
                    cardAmounts.put(card, amount);
                }
            }
        }

        return true;
    }
}
