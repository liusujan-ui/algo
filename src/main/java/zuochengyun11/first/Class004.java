package zuochengyun11.first;

import java.util.Arrays;

//(B卷,100分)- 玩牌高手（Java & JS & Python & C）
public class Class004 {


//    动态规划的思想，马尔科夫链的思想
    public static void calc(String str){
        int[] array = Arrays.stream(str.split(",")).mapToInt(Integer::parseInt).toArray();

        int cur=0;
        int[] threeBeforeV=new int[3];
//      其实每一次都是跟三轮前的分数进行对比
        for (int i = 0; i < array.length; i++) {
            int temp=array[i];
            if (i<3){
                threeBeforeV[i]=0;
            }
            cur=Math.max(cur+temp,threeBeforeV[i%3]);
            if (i>=3){
                threeBeforeV[i%3]=cur;
            }
        }
        System.out.println(cur);

    }
    public static void main(String[] args) {
        calc("1,-5,-6,4,3,6,-2");
    }
}
