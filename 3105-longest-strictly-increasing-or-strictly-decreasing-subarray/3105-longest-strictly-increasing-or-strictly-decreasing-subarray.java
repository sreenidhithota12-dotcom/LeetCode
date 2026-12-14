class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int maxi=1;
        int n=nums.length;
        int c1=1,c2=1;
        for(int i=1;i<n;i++){
            if(nums[i-1]<nums[i]) {
                c1++;
                c2=1;
            }
            else if(nums[i-1]>nums[i]){
                c2++;
                c1=1;
            }
            else{
                c1=1;
                c2=1;
            }
            maxi=Math.max(maxi,Math.max(c2,c1));
        }
        return maxi;
    }
}