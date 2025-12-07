package zuochengyun10;


import java.util.Arrays;
import java.util.HashMap;

//(B卷,100分)- 流水线（Java & JS & Python & C）
public class Class030 {


    public static void calc(String str,int m,int n){// m:表示流水线  n:任务数
        int[] array = Arrays.stream(str.split(" ")).mapToInt(Integer::parseInt).toArray();
        Arrays.sort(array);
        if (m>=n){
            System.out.println(array[n - 1]);
            return;
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        int maxTime=0;
        for (int i = 0; i < n; i++) {
            map.put(i%m,map.getOrDefault(i%m,0)+array[i]);
            maxTime = Math.max(map.get(i%m),maxTime);
        }
        System.out.println(maxTime);
    }
    public static void main(String[] args) {
        calc("8 4 3 2 10",3,5);
    }
}
