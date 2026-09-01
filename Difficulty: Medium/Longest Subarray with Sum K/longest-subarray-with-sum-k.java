class Solution {
    public int longestSubarray(int[] arr, int k) {
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        int sum=0;
        int ans=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(sum==k){
                ans=Math.max(ans,i+1);
            }
            if(map.containsKey(sum-k)){
                int temp=i-map.get(sum-k);
                ans=Math.max(ans,temp);
            }
            if(!map.containsKey(sum)){
                map.put(sum,i);
            }
        }
        return ans;
    }
}
