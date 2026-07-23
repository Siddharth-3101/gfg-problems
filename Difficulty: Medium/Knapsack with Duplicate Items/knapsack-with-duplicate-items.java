class Solution {
    public int knapSack(int val[], int wt[], int capacity) {
        int m=val.length;
        int[][] ans=new int[capacity+1][m+1];
        for(int i=1;i<=capacity;i++){
            for(int j=1;j<=m;j++){
                if(i>=wt[j-1]){
                    int rem=i-wt[j-1];
                    ans[i][j]=Math.max(ans[i][j-1],val[j-1]+ans[rem][j ]);
                }
                else{
                    ans[i][j]=ans[i][j-1];
                }
            }
        }
        return ans[capacity][m];
    }
}