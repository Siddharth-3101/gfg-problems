class Solution {
    int countFreq(int[] arr, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        if(!map.containsKey(target)){
            return 0;
        }
        return map.get(target);
    }
}
