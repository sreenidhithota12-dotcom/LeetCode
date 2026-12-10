class Solution {
    public String originalDigits(String s) {
        int[] f = new int[26];
        for (int i = 0; i < s.length(); i++) {
            f[s.charAt(i) - 'a']++;
        }
        int ans[]=new int[10];
        if(f[25]>0){//z in zero
            int x=f[25];
            ans[0]=x;
            f[4]-=x;
            f[17]-=x;
            f[14]-=x;
        }
        if(f[22]>0){//w in two
            int x=f[22];
            ans[2]=x;
            f[19]-=x;
            f[14]-=x;
        }
        if(f[20]>0){//u in four
            int x=f[20];
            ans[4]=x;
            f[5]-=x;
            f[14]-=x;
            f[17]-=x;
        }
        if(f[23]>0){//x in six
            int x=f[23];
            ans[6]=x;
            f[18]-=x;
            f[8]-=x;
        }
        if(f[6]>0){//g in eight
            int x=f[6];
            ans[8]=x;
            f[4]-=x;
            f[8]-=x;
            f[7]-=x;
            f[19]-=x;
        }
        if(f[14]>0){//o in one
            int x=f[14];
            ans[1]=x;
            f[13]-=x;
            f[4]-=x;
        }
        if(f[7]>0){//h in three
            int x=f[7];
            ans[3]=x;
            f[19]-=x;
            f[17]-=x;
            f[4]-=x;
            f[4]-=x;
        }
        if(f[5]>0){//f in five
            int x=f[5];
            ans[5]=x;
            f[8]-=x;
            f[21]-=x;
            f[4]-=x;
        }
        if(f[18]>0){//s in seven
            int x=f[18];
            ans[7]=x;
            f[4]-=x;
            f[4]-=x;
            f[21]-=x;
            f[13]-=x;
        }
        ans[9]=f[4];
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<10;i++){
            sb.append(String.valueOf(i).repeat(ans[i]));
        }
        return sb.toString();
    }
}