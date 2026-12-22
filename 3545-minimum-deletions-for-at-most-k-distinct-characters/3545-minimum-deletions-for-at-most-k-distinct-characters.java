class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        int f[]=new int[26];
        int ans=0;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(f[ch-'a']==0) ans++;
            f[ch-'a']++;
        }
        if(ans<=k) return 0;
        PriorityQueue<Integer> pq= new PriorityQueue<>();
        for(int i=0;i<26;i++){
            if(f[i]>0)  pq.offer(f[i]);
        }
        ans=0;
        while(pq.size()>k){
            ans+=pq.poll();
        }
        return ans;
        
    }
}