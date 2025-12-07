package zuochengyun10;

import java.util.*;
import java.util.stream.Stream;

//(B卷,100分)- 斗地主之顺子（Java & JS & Python）
public class Class009 {


    public static void maxLen(String str) {
        Object[] array = getObjects(str);
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < array.length; i++) {
            if ((int)array[i] == 2) {continue;}
            int o=-1;
            if (i !=array.length - 1 ) {
                if(array[i]==array[i+1]){
                    continue;
                }
                if((int)array[i]+1!=(int)(array[i+1])){
                    sb.append(array[i]).append(";");
                    continue;
                }
                o = (Integer)array[i];
            }else {
                o = (Integer)array[i];
            }
            String temp="";
            switch (o){
                case 11:
                    temp = "J";break;
                case 12:
                    temp = "Q";break;
                case 13:
                    temp = "K";break;
                case 14:
                    temp = "A";break;
            }
            if (!temp.isEmpty()) {
                sb.append(temp).append(",");
            }else {
            sb.append(array[i]).append(",");
            }
        }
        System.out.println(sb.toString().replaceAll(",$",""));
    }

    private static Object[] getObjects(String str) {
        String s = str.replace("J", "11")
                .replace("Q", "12")
                .replace("K", "13")
                .replace("A", "14");
        String[] split = s.split(",");
        Stream<Integer> integerStream = Arrays.stream(split).map(Integer::parseInt);
        Stream<Integer> sorted = integerStream.sorted(new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1.compareTo(o2);
            }
        });
        return sorted.toArray();
    }


    public static void maxNum(Object[] strs,ArrayList<String> cards) {
        StringBuffer resStr= new StringBuffer();

        Stack<Integer> left = new Stack<>();//参与弹出的
        for (int i=0;i<strs.length;i++) {
            int str = Integer.parseInt(strs[i].toString());

            if(left.isEmpty()){
                left.push(str);
                strs[i]=-1;
                continue;
            }
            if(left.size()==5){
                while(true){
                    int pop = left.pop();
                    resStr.append(pop).append(",");
                    if(left.isEmpty()){
                        cards.add(resStr.reverse().toString());//顺子放在cards中
                        System.out.println(resStr.reverse());
                        break;
                    }
                }
//                Object[] strs1 = removeMinusOne(strs);
//                maxNum(strs1, cards);
                return;
            }
            if (str-1==left.peek()){
                left.push(str);
                strs[i]=-1;
            }

        }


    }

//    private static Object[] removeMinusOne(Object[] strs) {
////        Object[] objects = getObjects(strs);
//
//    }


    public static void main(String[] args) {
//        maxLen("2,3,4,3,4,5,6,4,7,8,9,10,J,Q,K");
        String str="-1,-1,3,4,5,6,6,7,7,8,9,10";
//        Object[] objects = getObjects(str);
//        System.out.println(Arrays.toString(objects));
//        System.out.println(Arrays.toString(removeMinusOne(objects)));


//        maxNum(objects);
//        Queue<Object> left = new LinkedList<>();
//        left.add(objects[0]);
//        left.add(objects[1]);
//        left.add(objects[2]);
//
//        System.out.println(left.peek());
//        System.out.println(left.poll());
//
//        Stack<Integer> right = new Stack<>();
//        right.push(1);
//        right.push(2);
//        System.out.println(right.peek());

    }
}
