class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        
        List<Integer> l=new ArrayList<>();
        int f[]=new int[1001];
        for(int x:nums1){
            f[x]=1;
        }
        for(int x:nums2){
            if(f[x]==1){ 
                l.add(x);
                f[x]=0;
            }
        }
        int n=l.size();
        int ans[]=new int[n];
        for(int i=0;i<n;i++){
            ans[i]=l.get(i);
        }
        return ans;
    }
}