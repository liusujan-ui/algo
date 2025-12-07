package zuochengyun10;

import java.util.Arrays;

//(B卷,100分)- 路灯照明问题（Java & JS & Python & C）
public class Class031 {


    public static void calc(String str,int n){
        String[] split = str.split(" ");
        int[] array = Arrays.stream(split).mapToInt(Integer::parseInt).toArray();

        int shadow=0;

        for (int i = 0; i < n-1; i++) {
            shadow+=Math.max(100-array[i]-array[i+1],0);
        }

        System.out.println(shadow);
    }
    public static void main(String[] args) {
        calc("50 70 20 70",4);
    }
}
