class Solution {
    public int knapsack(int W, int val[], int wt[]) {
        int m=val.length;
        int[][] ans=new int[W+1][m+1];
        for(int i=1;i<=W;i++){
            for(int j=1;j<=m;j++){
                if(i>=wt[j-1]){
                    int rem=i-wt[j-1];
                    ans[i][j]=Math.max(ans[i][j-1],val[j-1]+ans[rem][j-1]);
                }
                else{
                    ans[i][j]=ans[i][j-1];
                }
            }
        }
        return ans[W][m];
        
    }
}
