package zuochengyun;

//向有序的环形单链表中插入新节点
public class Class018 {

    public static Node orderNodeInsert(Node head,int num) {
        Node newNode=new Node(num);
        if(head.value==num){
            newNode.next=head.next;
            head.next=newNode;
            return head;
        }
        if(head.value>num){
            Node temp=head;
            while(true){
                if(temp.next==head){
                    newNode.next=head;
                    temp.next=newNode;
                    break;
                }
                temp=temp.next;
            }
            return newNode;
        }
        if(head.value<num){
            Node temp=head;
            while(true){
                if(temp.next==head){
                    newNode.next=head;
                    temp.next=newNode;
                    break;
                }
                if(temp.value<num&&temp.next.value>=num){
                    newNode.next=temp.next;
                    temp.next=newNode;
                    break;
                }
            temp=temp.next;
            }
        }
        return head;
    }



    public static void traverseOnce(Node head) {
        if(head==null){return;}
        Node cur=head;
        do{
            System.out.println(cur.value);
            cur=cur.next;
        }while(cur!=head);

    }

    public static void main(String[] args) {
        Node head = new Node(1);
        Node n2 = new Node(3);
        head.next = n2;
        Node n3 = new Node(3);
        n2.next = n3;
        n3.next = head;

        Node cur = orderNodeInsert(head, 2);
        traverseOnce(cur);
    }
}
