class Solution {

    public List<List<Integer>> kSmallestPairs(
        int[] nums1, int[] nums2, int k) {

        List<List<Integer>> ans = new ArrayList<>();

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a.sum, b.sum)
        );

        for (int i = 0; i < Math.min(nums1.length, k); i++) {

            pq.offer(new Pair(i, 0,
                (long) nums1[i] + nums2[0]));
        }

        while (k > 0 && !pq.isEmpty()) {

            Pair p = pq.poll();

            int i = p.i;
            int j = p.j;

            ans.add(Arrays.asList(nums1[i], nums2[j]));

            if (j + 1 < nums2.length) {

                pq.offer(new Pair(i, j + 1,
                    (long) nums1[i] + nums2[j + 1]));
            }

            k--;
        }

        return ans;
    }
}

class Pair {
    int i;
    int j;
    long sum;

    Pair(int i, int j, long sum) {
        this.i = i;
        this.j = j;
        this.sum = sum;
    }
}