package zuochengyun11.first;

import java.util.Arrays;

//(B卷,100分)- 太阳能板最大面积（Java & JS & Python & C）
public class Class001 {


//    暴力破解的方式解此题
    public static void calc(String str){
        int[] split = Arrays.stream(str.split(",")).mapToInt(Integer::parseInt).toArray();
        int area=0;
        for (int i = 0; i < split.length; i++) {
            for (int j = i+1; j < split.length; j++) {
                area = Math.max(area,(j-i)* Math.min(split[i],split[j]));
            }
        }
        System.out.println(area);
    }

//    双指针法
    public static void calc1(String str){
        int[] array = Arrays.stream(str.split(",")).mapToInt(Integer::parseInt).toArray();
        int k= array.length-1;
        int i=0;
        int area = 0;
        while (i < k) {
            int temp=Math.min(array[i],array[k]);
            int tempArea=(k-i)*temp;
            area = Math.max(area,tempArea);
            if (array[i]==temp) {
                i++;
                continue;
            }
            k--;
        }
        System.out.println(area);
    }
    public static void main(String[] args) {
        calc1("10,9,8,7,6,5,4,3,2,1");
    }
}
