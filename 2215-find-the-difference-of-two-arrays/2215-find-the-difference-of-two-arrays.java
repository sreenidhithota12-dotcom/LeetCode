class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<Integer> l1= new ArrayList<>();
        List<Integer> l2= new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        for(int x:nums1){
            if(!l1.contains(x)) l1.add(x);
        }
        for(int x:nums2){
            if(!l1.contains(x) && !l2.contains(x)) l2.add(x);
        }
        for(int x:nums2){
            if(l1.contains(x))  l1.remove(Integer.valueOf(x));
        }
        ans.add(l1);
        ans.add(l2);
        return ans;
    }
}