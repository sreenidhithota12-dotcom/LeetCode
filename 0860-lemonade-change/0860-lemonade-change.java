class Solution {
    public boolean lemonadeChange(int[] bills) {
        
        //[5,10,20]
        int curr=0;
        int five=0;
        int ten=0;
        for(int x:bills){
            if(x==5) {
                five++;
            }
            else if(x==10){
                if(five==0) return false;
                five--;
                ten++;
            }
            else{
                if(five >=1 && ten>=1){
                    five--;
                    ten--;
                }
                else if(five>=3){
                    five-=3;
                }
                else return false;
            }
        }
        return true;
    }
}