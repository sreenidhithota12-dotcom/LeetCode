class Solution {
    public String getHint(String secret, String guess) {
        int n=secret.length();
        int bulls=0;
        int []d = new int[10];
        for(int i=0;i<n;i++){
            d[secret.charAt(i)-'0']++;
            if(secret.charAt(i)==guess.charAt(i)) bulls++;
        }
        int cows=0;
        for(int i=0;i<n;i++){
            if(d[guess.charAt(i)-'0']>0){ 
                cows++;
                d[guess.charAt(i)-'0']--;
            }
        }
        cows-=bulls;
        StringBuilder sb=new StringBuilder();
        sb.append(bulls);
        sb.append('A');
        sb.append(cows);
        sb.append('B');
        
        return sb.toString();
    }
}