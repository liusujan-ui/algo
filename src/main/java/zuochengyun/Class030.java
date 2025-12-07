package zuochengyun;

import java.util.*;

//(B卷,100分)- 阿里巴巴找黄金宝箱(II)（Java & JS & Python）
public class Class030 {

    public static int find(String cases){
        String[] split = cases.split(",");
        TreeMap<String,Integer> map = new TreeMap<>();
        for (int i = 0; i < split.length; i++) {
            map.put(split[i],map.getOrDefault(split[i],0)+1);
        }

        List<Integer> list = new ArrayList<Integer>();
        Iterator<Integer> iterator = map.values().iterator();
        int sum=0;
        while (iterator.hasNext()) {
            Integer next = iterator.next();
            list.add(next);
            sum+=next;
        }
        list.sort(Collections.reverseOrder());
        int sum2=0;
        int i=0;
        while(true){
            sum2+=list.get(i);
            i++;
            if(sum2>=(sum>>1)){
                return i;
            }
        }
    }
    public static void main(String[] args) {
        System.out.println(find("2,2,2,2"));
    }
}
