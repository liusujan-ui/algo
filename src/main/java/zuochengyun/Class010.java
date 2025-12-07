package zuochengyun;

public class Class010 {

    public static Node reversePartial(Node head,int from,int to) {
        if (head == null || head.next == null) {return head;}
        Node post= head.next;
        Node pre = head;
        Node temp;

        for (int i=2;i<from;i++) {
            pre = pre.next;
            post = post.next;
        }
        pre.next = null;
        Node res=head;
        Node tail= post;
        pre=post;
        post=post.next;
        pre.next=null;
        for (int i=from;i<to && post!=null;i++) {
            temp = post;
            post = post.next;
            temp.next = pre;
            pre = temp;
        }
        tail.next=post;
        res.next=pre;

        return res;


    }

    public static void main(String[] args) {
        Node head = new Node(1);
        Node head2 = new Node(2);
        head.next=head2;
        Node head3 = new Node(3);
        head2.next=head3;
        Node head4 = new Node(4);
        head3.next=head4;
        Node head5 = new Node(5);
        head4.next=head5;
        Node head6 = new Node(6);
        head5.next=head6;
        Node head7 = new Node(7);
        head6.next=head7;
        System.out.println(reversePartial(head,3,6));
    }
}
