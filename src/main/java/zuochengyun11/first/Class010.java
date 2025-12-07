package zuochengyun11.first;


import java.util.*;
import java.util.stream.Collectors;

//(B卷,100分)- 选修课（Java & JS & Python）
public class Class010 {

    static HashMap<String,String> map=new HashMap<>();

    public static void calc(String col1,String col2){
        String[] students1 = col1.split(";");
        String[] students2 = col2.split(";");


        for (String s : students1) {
            String[] st1 = s.split(",");
            map.put(st1[0],st1[1]);
        }

        for (String s : students2) {
            String[] st2 = s.split(",");
            if(!map.containsKey(st2[0])){
                map.put(st2[0],st2[1]);
                continue;
            }
            map.put(st2[0],map.get(st2[0])+" "+st2[1]);
        }

        map.entrySet().stream()
                .filter(x -> x.getValue().split(" ").length == 2)
                .map(entry -> new AbstractMap.SimpleEntry<>(
                        entry.getKey(),
                        Integer.parseInt(entry.getValue().split(" ")[0]) +
                                Integer.parseInt(entry.getValue().split(" ")[1])
                ))
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()) // 按值降序排列
                .collect(Collectors.toList()).forEach(x -> System.out.println(x.getKey()+":"+x.getValue()));


    }
    public static void main(String[] args) {
        calc("01202021,75;01201033,95;01202008,80;01203006,90;01203088,100"
                ,"01202008,70;01203088,85;01202111,80;01202021,75;01201100,88");

    }
}
