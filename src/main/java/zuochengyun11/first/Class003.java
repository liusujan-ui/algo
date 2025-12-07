package zuochengyun11.first;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

//(B卷,100分)- 统计射击比赛成绩（Java & JS & Python）
public class Class003 {

    public static void calc(String str,String score){
        String[] array = str.split(","); // id index
        int[] array1 = Arrays.stream(score.split(",")).mapToInt(Integer::parseInt).toArray(); // score

        HashMap<String,int[]> map = new HashMap<>();
        for (int i = 0; i < array.length; i++) {
            if(map.containsKey(array[i])){
                map.get(array[i])[0]+=array1[i];
                map.get(array[i])[1]+=1;
                map.put(array[i],map.get(array[i]));
                continue;
            }
            map.put(array[i],new int[]{array1[i],1});
        }

        map.entrySet().stream().filter(e -> e.getValue()[1]>=3)
                .sorted((x,y)->
                        x.getValue()[0]==y.getValue()[0]
                                ?y.getKey().compareTo(x.getKey()):y.getValue()[0]-x.getValue()[0])
                .map(Map.Entry::getKey)
                .forEach(System.out::println);

    }
    public static void main(String[] args) {
        calc("3,3,7,4,4,4,4,7,7,3,5,5,5,2,2","53,80,68,24,39,76,66,16,100,55,53,80,55,100,100");
    }
}
