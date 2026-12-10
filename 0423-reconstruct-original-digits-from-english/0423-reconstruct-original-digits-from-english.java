class Solution {
    public String originalDigits(String s) {
        int[] f = new int[26];
        for (int i = 0; i < s.length(); i++) {
            f[s.charAt(i) - 'a']++;
        }
        int ans[]=new int[10];
        ans[0]=f[25];
        ans[2]=f[22];
        ans[4]=f[20];
        ans[6]=f[23];
        ans[8]=f[6];
        ans[1]=f[14]-ans[0]-ans[2]-ans[4];
        ans[3]=f[7]-ans[8];
        ans[5]=f[5]-ans[4];
        ans[7]=f[18]-ans[6];
        ans[9]=f[8]-ans[5]-ans[6]-ans[8];
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<10;i++){
            for(int j=0;j<ans[i];j++)
                sb.append(i);
        }
        return sb.toString();
    }
}