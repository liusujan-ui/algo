package zuochengyun10;


import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

//(B卷,100分)- 数组去重和排序（Java & JS & Python）
public class Class049 {


    public static void calc(String str){
        String[] split = str.split(",");
        HashMap<String,Integer> map=new HashMap<>();
        for (int i = 0; i < split.length; i++) {
            String temp = split[i];
            map.put(temp,map.getOrDefault(temp,0)+1);
        }

        map.entrySet().stream()
                .sorted((a,b)-> Objects.equals(b.getValue(), a.getValue()) ?a.getKey().compareTo(b.getKey()):b.getValue()-a.getValue())
                .map(Map.Entry::getKey).forEach(System.out::println);

    }
//    3,4,1,2,5,
    public static void main(String[] args) {
        calc("1,4,4,4,3,3,3,2,5");
    }
}
