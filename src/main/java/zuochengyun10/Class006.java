package zuochengyun10;


import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Stream;

//(B卷,100分)- 补种未成活胡杨（Java & JS & Python & C）
public class Class006 {

//    思想：不管补种多少树，都是需要连续补种的
    public static void addAlive(String str){

        String[] split = str.split("\n");
        int treeNum = Integer.parseInt(split[0]); // 树的总数量
        int dieNum = Integer.parseInt(split[1]);  // 死亡的数量
        Object[] dieNos = Arrays.stream(split[2].split(" ")).map(new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                return Integer.parseInt(s);
            }
        }).toArray();
        int addNum = Integer.parseInt(split[3]); // 补种的数量

        if (addNum==dieNum){
            System.out.println(treeNum);
            return;
        }
        if (addNum>dieNum){
            System.out.println(-1);
            return;
        }
        int maxAlive=0;
        for (int i = 0; i < dieNos.length; i++) {
//            窗口函数
            int addMaxIndex=i+addNum-1; // 补种最大No树的下标
            if (addMaxIndex>dieNos.length){
                break;
            }
            if (i==0){
                maxAlive=(int)dieNos[addMaxIndex+1]-1;
                continue;
            }
            if (addMaxIndex==dieNos.length-1){
                int temp=(int)dieNos[addMaxIndex-addNum-1]+1;
                maxAlive= Math.max(temp, maxAlive);
                break;
            }
            int temp=(int)dieNos[addMaxIndex+1]-(int)dieNos[i];
            maxAlive= Math.max(temp, maxAlive);

        }
        System.out.println(maxAlive);
    }

    public static void main(String[] args) {
        addAlive("10\n" +
                "3\n" +
                "2 4 7\n" +
                "1");
    }
}
