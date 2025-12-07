package zuochengyun;

import java.util.Stack;

public class Class001 {
    private final Stack<Integer> stackData;
    private final Stack<Integer> stackGetMin;
    public Class001(Stack<Integer> stackData) {
        this.stackData = stackData;
        Stack<Integer> objects = new Stack<>();
        for (int i = 0; i < stackData.size(); i++) {
            if (objects.isEmpty()) {
                objects.push(stackData.get(i));
            } else {
              if (objects.peek()>=stackData.get(i)) {
                  objects.push(stackData.get(i));
              }
            }
        }
        this.stackGetMin = objects;
    }

    public int popMin() {
        int min = stackGetMin.peek();
        Integer pop = stackData.pop();
        if(pop==min){
            stackGetMin.pop();
        }
        return min;
    }

    public int pushMin(int num) {
        int min = stackGetMin.peek();
        stackData.push(num);
        if(num<=min){
            stackGetMin.push(num);
            min=num;
        }
        return min;
    }


    @Override
    public String toString() {
        StringBuilder stackDataSB = new StringBuilder();
        StringBuilder stackGetMinSB = new StringBuilder();
        for (int i = 0; i < stackGetMin.size(); i++) {
            stackGetMinSB.append(stackGetMin.get(i));
            stackGetMinSB.append(" ");
        }
        for (int i = 0; i < stackData.size(); i++) {
            stackDataSB.append(stackData.get(i));
            stackDataSB.append(" ");
        }
        return "Class001{" +
                "stackData=" + stackDataSB.toString() +
                ", stackGetMin=" + stackGetMinSB.toString() +
                '}';
    }

    public static void main(String[] args) {
        Stack<Integer> objects = new Stack<>();
        objects.push(3);
        objects.push(4);
        objects.push(5);
        objects.push(1);
        objects.push(2);
        objects.push(1);


        Class001 class001 = new Class001(objects);
        System.out.println(class001.toString());


        System.out.println(class001.popMin());
        System.out.println(class001.popMin());
        System.out.println(class001.popMin());
        System.out.println(class001.popMin());
        System.out.println(class001.popMin());
        System.out.println(class001.pushMin(0));

    }
}
