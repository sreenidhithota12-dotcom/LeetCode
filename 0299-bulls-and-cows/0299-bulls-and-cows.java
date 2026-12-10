class Solution {
    public String getHint(String secret, String guess) {
        int n=secret.length();
        int bulls=0;
        int []d = new int[10];
        for(int i=0;i<n;i++){
            if(secret.charAt(i)==guess.charAt(i)) bulls++;
            else d[secret.charAt(i)-'0']++;
        }
        int cows=0;
        for(int i=0;i<n;i++){
            if(secret.charAt(i)!=guess.charAt(i)){
                if(d[guess.charAt(i)-'0']>0){ 
                    cows++;
                    d[guess.charAt(i)-'0']--;
                }
            }
        }
        

        return new StringBuilder().append(bulls).append('A').
                    append(cows).append('B').toString();
    }
}