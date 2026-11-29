class Solution {
    public boolean canAliceWin(int n) {
        if(n<10) return false;
        int c=10;
        n=n-c;
        int t=1;//1 alice 2 bob
        while(n>0){
            t=(t==1)?2:1;
            c--;
            if(n<c){
                if(t==1) return false;
                return true;
            }
            n=n-c;
        }
        if(n==0) return t==1;
        return true;
    }
}