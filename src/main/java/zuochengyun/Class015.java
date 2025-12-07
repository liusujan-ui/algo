package zuochengyun;
//在单链表中删除指定值的节点
public class Class015 {

    public static Node deleteNode(Node head1,int num) {
        if (head1 == null) {return null;}
        while (head1.value == num) {
            head1 = head1.next;
        }
        Node temp=head1;
        while (temp!=null&&temp.next!=null) {
            if (temp.next.value == num) {
                temp.next = temp.next.next;
            }
            temp = temp.next;
        }
        return head1;
    }

    public static void main(String[] args) {
        Node head1 = new Node(3);
        head1.next = new Node(2);
        head1.next.next = new Node(3);
        head1.next.next.next = new Node(4);
        head1.next.next.next.next = new Node(3);

        System.out.println(deleteNode(head1,3));
    }
}
