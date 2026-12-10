class Solution {
    public int longestPalindrome(String s) {
        int n=s.length();
        int[] freq = new int[52];
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'a' && c <= 'z')
                freq[c - 'a']++;      
            else if (c >= 'A' && c <= 'Z')
                freq[c - 'A' + 26]++;
        }
        int ans=0;
        int max=0;
        for(int i=0;i<52;i++){
            int x=freq[i];
            if(x%2==0) ans+=x;
            else {
                ans+=x-1;
                max=1;
            };
        }
        return ans+max;
    }
}