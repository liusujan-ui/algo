package zuochengyun;

import java.util.LinkedList;
import java.util.Stack;

//先解决的是【士】级别的问题
//打印两个有序链表的公共部分
public class Class006 {

    /**
     * 给定两个有序链表的头指针head1和head2，打印两个链表的公共部分。
     */
    public static void judgeLinkList(Node head1,Node head2) {
        while (head1 != null && head2 != null) {
            if (head1.value<head2.value) {
                head1 = head1.next;
            }else if (head1.value>head2.value){
                head2 = head2.next;
            }else if (head1.value==head2.value){
                System.out.println(head1.value);
                head1 = head1.next;
                head2 = head2.next;
            }
        }
    }

    public static void main(String[] args) {
        Node head1 = new Node(1);
        head1.next = new Node(2);
        head1.next.next = new Node(3);
        head1.next.next.next = new Node(5);
        head1.next.next.next.next = new Node(6);


        Node head2 = new Node(2);
        head2.next = new Node(3);
        head2.next.next = new Node(5);
        head2.next.next.next = new Node(6);
        head2.next.next.next.next = new Node(6);

        judgeLinkList(head1,head2);
    }
}

class Node {
    public int value;
    public Node next;
    public Node(int data) {
        this.value = data;
    }

    @Override
    public String toString() {
        return "Node{" +
                "value=" + value +
                ", next=" + next +
                '}';
    }
}

