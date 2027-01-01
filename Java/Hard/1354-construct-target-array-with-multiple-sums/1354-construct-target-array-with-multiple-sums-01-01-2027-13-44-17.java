class Solution {
    public boolean isPossible(int[] target) {

        if (target.length == 1)
            return target[0] == 1;

        PriorityQueue<Long> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        long sum = 0;

        for (int t : target) {
            pq.add((long) t);
            sum += t;
        }

        while (pq.peek() > 1) {

            long curr = pq.poll();
            long rest = sum - curr;

            if (rest == 1)
                return true;

            if (curr <= rest)
                return false;

            long x = curr % rest;

            if (x == 0)
                return false;

            sum = rest + x;
            pq.add(x);
        }

        return true;
    }
}