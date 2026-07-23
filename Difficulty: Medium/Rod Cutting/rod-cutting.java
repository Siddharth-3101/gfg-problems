class Solution {
    public int cutRod(int[] price) {
        int m=price.length;
        int[][] ans=new int[m+1][m+1];
        for(int i=1;i<=m;i++){
            for(int j=1;j<=m;j++){
                if(i>=j){
                    int rem=i-j;
                    ans[i][j]=Math.max(ans[i][j-1],price[j-1]+ans[rem][j]);
                }
                else{
                    ans[i][j]=ans[i][j-1];
                }
            }
        }
        return ans[m][m];
    }
}