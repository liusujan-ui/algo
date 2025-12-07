package zuochengyun;

//两个单链表生成相加链表
public class Class013 {

    public static int twoSingleLinkListAdd(Node head1,Node head2) {
//
        return getValue(head1)+getValue(head2);
    }

    private static int getValue(Node head2) {
        int sum2=0;
        int cnt2=10;
        while (head2 != null) {
            sum2=sum2*cnt2;
            sum2+=head2.value;
            head2=head2.next;
        }
        return sum2;
    }

    public static void main(String[] args) {
        Node head1 = new Node(7);
        Node head2 = new Node(2);
        head1.next = head2;
        head2.next = new Node(1);
        Node head4 = new Node(8);
        head4.next = new Node(9);
        head4.next.next = new Node(3);

        System.out.println(twoSingleLinkListAdd(head1,head4));
    }
}
