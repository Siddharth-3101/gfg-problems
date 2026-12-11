class Solution {
    public String largestSwap(String s) {
        char[] ch=s.toCharArray();
        int n=s.length();
        char max='0';
        int idx=-1;
        int min=-1;
        int l=-1;
        int r=-1;
        for(int i=n-1;i>=0;i--){
            if(ch[i]>max){
                max=ch[i];
                idx=i;
            }
            else if(ch[i]<max){
                l=i;
                r=idx;
            }
        }
        if(l==-1){return s;}
        char temp=ch[l];
        ch[l]=ch[r];
        ch[r]=temp;
        return(new String(ch));
    }
}