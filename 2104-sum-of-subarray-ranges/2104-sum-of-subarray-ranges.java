class Solution {
    static final int MOD = 1_000_000_007;
    int [] nextSmaller(int[] arr){
        Stack<Integer> nse = new Stack<>();
        int n = arr.length;
        int []suf = new int [n];
        for(int i= n-1; i>=0 ;i--){
            while(!nse.empty() && arr[nse.peek()]>=arr[i]){
                nse.pop();
            }
            suf[i]= nse.empty() ? n : nse.peek();
            nse.push(i);
        }
        return suf;
    }
    int [] nextGreater(int[] arr){
        Stack<Integer> nge = new Stack<>();
        int n = arr.length;
        int []suf1 = new int [n];
        for(int i= n-1; i>=0 ;i--){
            while(!nge.empty() && arr[nge.peek()]<=arr[i]){
                nge.pop();
            }
            suf1[i]= nge.empty() ? n : nge.peek();
            nge.push(i);
        }
        return suf1;
    }
    int [] prevSmaller(int[] arr){
        Stack<Integer> pse = new Stack<>();
        int n = arr.length;
        int []pre = new int [n];
        for(int i= 0; i<n ;i++){
            while(!pse.empty() && arr[pse.peek()]>arr[i]){
                pse.pop();
            }
            pre[i]= pse.empty() ? -1 : pse.peek();
            pse.push(i);
        }
        return pre;
    }
    int [] prevGreater(int[] arr){
        int n = arr.length;
        Stack<Integer> pge = new Stack<>();
        int []pre1 = new int [n];
        for(int i= 0; i<n ;i++){
            while(!pge.empty() && arr[pge.peek()]<arr[i]){
                pge.pop();
            }
            pre1[i]= pge.empty() ? -1 : pge.peek();
            pge.push(i);
        }
        return pre1;
    }
    public long subArrayRanges(int[] nums) {
        long res=0;
        long res1=0;
        int n=nums.length;
        int []pre = prevSmaller(nums);
        int []suf = nextSmaller(nums);
        int []pre1 =prevGreater(nums);
        int []suf1 =nextGreater(nums);
        for (int i=0;i<n;i++){
            long left = i - pre[i];
            long right = suf[i] - i;
            long left1 = i - pre1[i];
            long right1 = suf1[i] - i;
            res += (long)nums[i] * left * right;
            res1 += (long)nums[i] * left1 * right1;
            
        }
        return res1-res;
    }
}