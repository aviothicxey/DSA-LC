class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->b-a);
        //Arrays.sort(stones,(a,b)-> b-a);
        for(int n : stones){
            pq.offer(n);
        }
        while(pq.size()>1){
            int a = pq.poll();
            int b = pq.poll();
            pq.offer(a-b);
        }
        return pq.poll();
    }
}