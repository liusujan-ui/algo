package zuochengyun11.four;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Predicate;

/**
 * @author 观自在
 * @description (B卷,100分)- 支持优先级的队列（Java & JS & Python）
 *  	(10,1),(20,1),(30,2),(40,3)->40,30,10,20
 * @date 2025-11-29 12:30
 */
public class Test1 {

    public static void queueT(String element){
        String[] split = element.split("\\),\\(");
        int[][] arr=new int[split.length][2];
        for(int i=0;i<split.length;i++){  // 将内容封存在数据中
            String temp=split[i].replace("(","");
            temp=temp.replace(")","");
            String[] split1 = temp.split(",");
            arr[i][0]=Integer.parseInt(split1[0]);
            arr[i][1]=Integer.parseInt(split1[1]);
        }

        Arrays.stream(arr).sorted(new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return o2[1]-o1[1];
            }
        }).map(Arrays::toString).distinct()//  将数组转化成string，再进行去重
                .map(s -> s.substring(1, s.length() - 1).split(","))//将string再转换成数组
                .map(x -> new int[]{Integer.parseInt(x[0].trim()), Integer.parseInt(x[1].trim())})
                .forEach(x -> System.out.print(x[0] + ","));
    }

    public static void main(String[] args) {
        String temp="(10,1),(20,1),(30,2),(40,3)";
        queueT(temp);
    }
}
