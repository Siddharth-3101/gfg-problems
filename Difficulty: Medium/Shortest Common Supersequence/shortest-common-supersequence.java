class Solution {
    public static int minSuperSeq(String s1, String s2) {
        int m=s1.length();
        int n=s2.length();
        int[][] ans=new int[m+1][n+1];
        for(int i=1;i<m+1;i++){
            for(int j=1;j<n+1;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    ans[i][j]=1+ans[i-1][j-1];
                }
                else{
                    ans[i][j]=Math.max(ans[i-1][j],ans[i][j-1]);
                }
            }
        }
        return m+n-ans[m][n];
    }
}