class Solution {
    public int minLights(int[] light) {
        int n=light.length;
        int[] p=new int[n];
        int[] s=new int[n];
        p[0]= (light[0]>0) ? light[0] : -1;
        int x;
        for(int i=1;i<n;i++){
            x=light[i];
            if(x==0){
                if(p[i-1]==-1) p[i]=-1;
                else p[i]=p[i-1]-1;
            }
            else p[i]=Math.max(p[i-1]-1,x);
        }
        s[n-1]=(light[n-1]>0)?light[n-1]:-1;
        for(int i=n-2;i>=0;i--){
            x=light[i];
            if(x==0){
                if(s[i+1]==-1) s[i]=-1;
                else s[i]=s[i+1]-1;
            }
            else s[i]=Math.max(s[i+1]-1,x);
        }
        int ans=0;
        int c=0;
        int i=0;
        while(i<n){
            if(p[i]==-1 && s[i]==-1){
                c++;
            }
            else{
                ans+=(c%3==0)?c/3:((c/3)+1);
                c=0;
            }
            i++;
        }
        ans+=(c%3==0)?c/3:((c/3)+1);
        return ans;
    }
}