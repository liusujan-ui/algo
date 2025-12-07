package zuochengyun;


//合并两个有序的单链表
public class Class019 {

    public static Node combineNode(Node n1, Node n2) {
        if (n1 == null) {return n2;}
        if (n2 == null) {return n1;}
        Node head=n1.value>=n2.value?n2:n1;
        Node temp=n1.value>=n2.value?n1:n2;
        Node temp_cur=temp;
        Node temp_head=head;
        while (temp_head.next != null || temp.next != null) {
            if (temp_head.value <= temp.value && temp_head.next.value >= temp.value) {
                temp_cur = temp_cur.next;
                temp.next = temp_head.next;
                temp_head.next = temp;
            }
            temp = temp_cur;
            temp_head = temp_head.next;
        }
        temp_head.next = temp;

        return head;
    }
    public static void main(String[] args) {
        Node n1 = new Node(0);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(7);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;

        Node k1 = new Node(1);
        Node k2 = new Node(3);
        Node k3 = new Node(5);
        Node k4 = new Node(7);
        Node k5 = new Node(9);
        k1.next = k2;
        k2.next = k3;
        k3.next = k4;
        k4.next = k5;

        System.out.println(combineNode(n1, k1));
    }
}
