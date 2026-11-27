class Solution {
    public int maxProduct(int[] nums) {
        int maxp=Integer.MIN_VALUE;
        int p=1,s=1;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(p==0) p=1;
            if(s==0) s=1;
            p=p*nums[i];
            s=s*nums[n-i-1];
            maxp=Math.max(maxp,Math.max(p,s));
        }
        
        return maxp;
    }
}