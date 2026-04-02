/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return null;
        insertcopy(head);
        copyrandom(head);
        Node res=copynext(head);
        return res;
        
    }
    void insertcopy(Node head){
        Node temp=head;
        while(temp!=null){
        Node copyNode=new Node(temp.val);
       copyNode.next=temp.next;
       temp.next=copyNode;
        temp=temp.next.next;
        }
    }
    void copyrandom(Node head){
        Node temp=head;
        while(temp!=null){
        Node copy=temp.next;
        if(temp.random!=null){
            copy.random=temp.random.next;
        }
        else{
            copy.random=null;
        }
        temp=temp.next.next;
        }
    }
    Node copynext(Node head){
        Node temp=head;
        Node dummy=new Node(-1);
        Node res=dummy;
        while(temp!=null){
            res.next=temp.next;
            temp.next=temp.next.next;
            res=res.next;
            temp=temp.next;
        }
        return dummy.next;
    }
}
