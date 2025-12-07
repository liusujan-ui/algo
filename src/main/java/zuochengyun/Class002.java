package zuochengyun;

import java.util.Stack;

public class Class002 {
    private final Stack<Integer> left;
    private final Stack<Integer> right;

    public Class002() {
        this.left = new Stack<>();
        this.right = new Stack<>();
    }

    //    add、poll、peek
    public synchronized void add(int a) {
        left.push(a);
    }

    public synchronized int poll() {
        if (right.isEmpty()&&left.isEmpty()){
            return -1;
        }
        if (!right.isEmpty()){
            return right.pop();
        }
        while (!left.isEmpty()) {
            right.push(left.pop());
        }
        return right.pop();
    }

    public  int peek() {
        if (right.isEmpty()&&left.isEmpty()){
            return -1;
        }
        if (!right.isEmpty()){
            return right.peek();
        }
        while (!left.isEmpty()) {
            right.push(left.pop());
        }
        return right.peek();

    }

    @Override
    public String toString() {
        StringBuilder rightSB = new StringBuilder();
        StringBuilder leftSB = new StringBuilder();
        for (int i = 0; i < right.size(); i++) {
            rightSB.append(right.get(i));
            rightSB.append(" ");
        }
        for (int i = 0; i < left.size(); i++) {
            leftSB.append(left.get(i));
            leftSB.append(" ");
        }
        return "Class002{" +
                "right=" + right.toString() +
                ", leftSB=" + leftSB.toString() +
                '}';
    }
    public static void main(String[] args) {
        Class002 class002 = new Class002();
        class002.add(1);
        class002.add(2);
        class002.add(3);
        class002.add(4);
        class002.add(5);

        System.out.println(class002);

        System.out.println(class002.poll());
        System.out.println(class002);
//        System.out.println(class002.peek());
        System.out.println(class002.poll());


        class002.add(6);
        class002.add(7);
        class002.add(8);

        System.out.println(class002);
        System.out.println(class002.poll());
        System.out.println(class002);
        System.out.println(class002.poll());
        System.out.println(class002);
        System.out.println(class002.poll());
        System.out.println(class002);
        System.out.println(class002.poll());
        System.out.println(class002);




    }
}
