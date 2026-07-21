class Solution {
    public int findMaxSum(int arr[]) {
        int[] ans=new int[arr.length];
        if(arr.length==0){
            return 0;
        }
        if(arr.length==1){
            return arr[0];
        }
        ans[0]=arr[0];
        ans[1]=Math.max(arr[1],arr[0]);
        for(int i=2;i<arr.length;i++){
            ans[i]=Math.max(ans[i-1],(ans[i-2]+arr[i]));
        }
        return ans[arr.length-1];
    }
}