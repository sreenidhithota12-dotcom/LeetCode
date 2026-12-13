class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb= new StringBuilder();
        int n=s.length();
        for(int i=1;i<n;i+=2){
            char ch=s.charAt(i-1);
            sb.append(ch);
            int a=s.charAt(i)-'0';
            sb.append((char)(ch+a));
            
        }
        if(n%2==1) sb.append(s.charAt(n-1));
        
        return sb.toString();
    }
}