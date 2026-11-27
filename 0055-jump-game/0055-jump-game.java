class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        if(nums[0]==0 && n>1) return false;
        
        int s=nums[0];
        for(int i=1;i<n;i++){
            s--;
            if(s<nums[i]) s=nums[i];
            if(s==0) {
                if(i==n-1) return true;
                return false;
            }
        }
        return true;
    }
}