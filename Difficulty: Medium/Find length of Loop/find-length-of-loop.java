/*
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    public int lengthOfLoop(Node head) {
        Node slow=head;
        Node fast=head;
        int count=0;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                count++;
                slow=slow.next;
                while(slow!=fast){
                    count++;
                    slow=slow.next;
                }
                break;
            }
        }
        return count;
        
    }
}