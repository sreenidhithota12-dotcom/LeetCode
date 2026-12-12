class Solution {
    public long maxProduct(int[] nums) {
        
        int n=nums.length;
        int first=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            nums[i]=Math.abs(nums[i]);
            first=Math.max(first,nums[i]);
        }
        int sec=Integer.MIN_VALUE;
        int c=0;
        for(int x:nums){
            if(x<first && x>sec) sec=x;
            if(x==first) c++;
            if(c==2){
                sec=first;
                break;
            }
        }
        if(sec==Integer.MIN_VALUE) sec=first;
        long a=first;
        long b=sec;
        long pro=a*b;
        
        return pro*100000;

    }
}