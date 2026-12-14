class Solution {
    public String digitSum(String s, int k) {
        int n=s.length();
        StringBuilder sb= new StringBuilder();
        if(k>=n) return s;
        int i=0;
        while(i<n){
            int c=0;
            for(int j=i;j<i+k && j<n;j++){
                c+=s.charAt(j)-'0';
            }
            sb.append(c);
            i=i+k;
        }
        return digitSum(sb.toString(), k);
    }
}