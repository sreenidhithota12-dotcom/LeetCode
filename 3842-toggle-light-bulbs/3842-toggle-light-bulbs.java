class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> l = new ArrayList<>();
        int s[]=new int[101];
        for(int x:bulbs){
            s[x]++;
        }
        for(int i=1;i<101;i++){
            if(s[i]%2==1) l.add(i);
        }
        return l;
    }
}