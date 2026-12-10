class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long []p = new long[n];
        p[n-1]=0;
        for(int i=n-2;i>=0;i--){
            p[i]+=p[i+1]+nums[i+1];
        }
        long sum=nums[0];
        long ans=Long.MAX_VALUE;
        int f=0;
        for(int i=1;i<n;i++){
            long avg=Math.abs((sum/i)-(p[i-1]/(n-i)));
            if(avg<ans){
                ans=avg;
                f=i-1;
            }
            sum+=nums[i];
        }
        long avg=Math.abs((sum/n));
       
        return (avg<ans) ? n-1:f;
    }
}