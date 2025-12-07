package zuochengyun;

public class Class011 {
    public static int josephus(Node head) {
        Node temp=head;
        while (temp.next != temp) {
            temp=temp.next;
            temp.next=temp.next.next;
            temp=temp.next;
        }
        return temp.value;
    }

    public static void main(String[] args) {
        Node head = new Node(0);
        Node temp=head;
        for (int i = 1; i < 4; i++) {
            temp.next=new Node(i);
            temp=temp.next;
        }
        temp.next=head;
        System.out.println(josephus(head));
    }
}
