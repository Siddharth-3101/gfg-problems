class Solution {
    public String findOrder(String[] words) {
        int n=words.length;
        List<List<Character>> adj=new ArrayList<>();
        Queue<Character> queue=new LinkedList<>();
        int[] indegree=new int[26];
        for(int i=0;i<26;i++){adj.add(new ArrayList<>());}
        for(int i=0;i<n-1;i++){
            String word1=words[i];String word2=words[i+1];int a=0;
            while(a<word1.length() && a<word2.length() && word1.charAt(a)==word2.charAt(a)){a++;}
            if(word1.length()>word2.length() && a==word2.length()){return "";}
            if(a<word1.length() && a<word2.length() ){
                char ch1=word1.charAt(a);char ch2=word2.charAt(a);
                if(!adj.get(ch1-'a').contains(ch2)){
                    adj.get(ch1-'a').add(ch2);
                    indegree[ch2-'a']++;}}
        }
        Set<Character> set=new HashSet<>();
        for(String word:words){for(char ch:word.toCharArray()){
                set.add(ch);
            }}
        for(char ch:set){if(indegree[ch-'a']==0){queue.offer(ch);}}
        StringBuilder res=new StringBuilder();
        while(!queue.isEmpty()){
            char ch=queue.poll();
            for(char ch1:adj.get(ch-'a')){
                indegree[ch1-'a']--;
                if(indegree[ch1-'a']==0){queue.offer(ch1);}
            }
            res.append(ch);
        }
        if(res.length()!=set.size()){return "";}
        return res.toString();
    }
}