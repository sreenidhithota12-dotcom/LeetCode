class Solution {
    public int minPathSum(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[][] dp=new int[m][n];
        return count(0,0,m,n,dp,grid);
    }
    int count(int i,int j,int m,int n,int[][] dp,int[][] grid){
        if(i>=m||j>=n) return Integer.MAX_VALUE;;
        if(i==m-1&&j==n-1) return grid[i][j];
        if(dp[i][j]!=0) return dp[i][j];
        int down=count(i+1,j,m,n,dp,grid);
        int right=count(i,j+1,m,n,dp,grid);
        return dp[i][j]=grid[i][j]+Math.min(down,right);
    }
}