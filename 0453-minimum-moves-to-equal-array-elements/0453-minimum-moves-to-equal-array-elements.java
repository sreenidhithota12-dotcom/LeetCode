class Solution {
    public int minMoves(int[] nums) {
        int mini=Integer.MAX_VALUE;
        int ans=0;
        for(int x: nums) {
        mini=Math.min(mini,x);
        ans+=x;
        }
            
        return ans-nums.length*mini ;
    }
}