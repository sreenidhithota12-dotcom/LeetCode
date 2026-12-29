class Solution {
    public int heightChecker(int[] heights) {
        int[] count=new int[101];
        int c=0;
        for(int i=0;i<heights.length;i++)
        {
            count[heights[i]]++;
        }
        int p=0;
        for(int h=1;h<=100;h++)
        {
            while(count[h]>0)
            {
                if(heights[p]!=h)
                    c++;
                p++;
                count[h]--;
            }
        }
        return c;
    }
}