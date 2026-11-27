class Solution {
    public String frequencySort(String s) {
        int[] freq = new int[128];
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b[1], a[1])
        );
        StringBuilder sb = new StringBuilder();
        for (char ch : s.toCharArray()) {
            freq[ch]++;
        }
        for (int i = 0; i < 128; i++) {
            if (freq[i] > 0) {
                pq.offer(new int[]{i, freq[i]});
            }
        }
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            char ch = (char) curr[0];
            for(int i=1;i<=curr[1];i++)
            sb.append(ch);
        }
        return sb.toString();
    }
}