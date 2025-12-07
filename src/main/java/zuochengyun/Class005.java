package zuochengyun;

import java.util.Stack;

public class Class005 {
    public static void sortStackByStack(Stack<Integer> stack) {
        Stack<Integer> help = new Stack<Integer>();
        while (!stack.isEmpty()) {
            int cur = stack.pop();
            while (!help.isEmpty() && help.peek() < cur) {
                stack.push(help.pop());
            }
            help.push(cur);
        }
        while (!help.isEmpty()) {
            stack.push(help.pop());
        }
    }


    public static void sort(Stack<Integer> stack) {
        Stack<Integer> help = new Stack<>();
        int cur = stack.pop();
        help.push(cur);
        while (!stack.isEmpty()) {
            cur=stack.pop();
            if (cur<=help.peek()) {
                help.push(cur);
                continue;
            }
            while (!(help.isEmpty())&&cur>help.peek()) {
                stack.push(help.pop());
            }
            help.push(cur);
        }
        while (!help.isEmpty()) {
            stack.push(help.pop());
        }
    }
    public static void main(String[] args) {
        Stack<Integer> integers = new Stack<>();
        integers.push(1);
        integers.push(2);
        integers.push(4);
        integers.push(3);
        integers.push(2);
        integers.push(1);
        integers.push(3);
        integers.push(4);
        sort(integers);
        while (!integers.isEmpty()) {
            System.out.println(integers.pop());
        }
    }
}
