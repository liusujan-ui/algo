package zuochengyun;

//比较怪异的方式删除其中的节点信息
public class Class017 {

    public static Node delNodeWerid(Node head,int num){//将num处的数据给删除掉
        Node temp = head;
        Node cur = head;
        Node post=head;
        for(int i=1;i<num;i++){
            temp=temp.next;
        }
        if(temp.next==null){
            temp=temp.next;
        }else {
            cur=temp.next;
            temp.value=cur.value;
            temp.next=temp.next.next;
        }
        return head;
    }
    public static void main(String[] args) {
        Node head = new Node(9);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);

        System.out.println(delNodeWerid(head,4));
    }
}
