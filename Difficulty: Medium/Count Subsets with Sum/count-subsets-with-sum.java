class Solution {
    static int perfectSum(int[] arr, int target) {
        int n=arr.length;
        int[][] ans=new int[target+1][n+1];
        ans[0][0]=1;
        for(int j=0;j<=n;j++){
            ans[0][j]=1;
        }
        for(int i=0;i<=target;i++){
            for(int j=1;j<=n;j++){
                if(i>=arr[j-1]){
                    int rem=i-arr[j-1];
                    ans[i][j]=ans[i][j-1]+ans[rem][j-1];
                }
                else{
                    ans[i][j]=ans[i][j-1];
                }
            }
        }
        return ans[target][n];
    }
}