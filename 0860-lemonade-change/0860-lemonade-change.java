class Solution {
    public boolean lemonadeChange(int[] bills) {
        int ch[]= new int[3];
        //[5,10,20]
        int curr=0;
        for(int x:bills){
            if(x==5) {
                ch[0]++;
            }
            else if(x==10){
                if(ch[0]==0) return false;
                ch[0]--;
                ch[1]++;
            }
            else{
                if(ch[0] >=1 && ch[1]>=1){
                    ch[0]--;
                    ch[1]--;
                }
                else if(ch[0]>=3){
                    ch[0]-=3;
                }
                else return false;
                ch[2]++;
            }
        }
        return true;
    }
}