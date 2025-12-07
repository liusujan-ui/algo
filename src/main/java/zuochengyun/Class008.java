package zuochengyun;


//删除链表的中间节点和a/b处的节点
public class Class008 {

    public static Node removeMidNode(Node head,int a,int b){
        if(head==null||head.next==null)return head;
        if (head.next.next==null){return head.next;}



        Node temp = head;
//        是不是要先获取链表的长度
        int length = 0;
        while(temp!=null){
            length++;
            temp = temp.next;
        }
        int mid=0;
        mid = length/2;


        temp=head;
        while(temp!=null&&mid!=1){
            mid--;
            temp=temp.next;
        }
//        1 2 3 4
        if (temp != null) {
            temp.next=temp.next.next;
        }
        return head;
    }

    public static void main(String[] args) {
        Node node = new Node(1);
        node.next = new Node(2);
        node.next.next = new Node(3);
        node.next.next.next = new Node(4);
        node.next.next.next.next = new Node(5);
//        System.out.println(removeMidNode(node));

        System.out.println(1/2);
    }
}
