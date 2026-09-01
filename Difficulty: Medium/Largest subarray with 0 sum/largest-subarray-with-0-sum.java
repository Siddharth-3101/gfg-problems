class Solution {
    int maxLength(int arr[]) {
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,-1);
        int sum=0;
        int ans=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(map.containsKey(sum)){
                int temp=i-map.get(sum);
                ans=Math.max(ans,temp);
            }
            else{
                map.put(sum,i);
            }
        }
        return ans;
    }
}