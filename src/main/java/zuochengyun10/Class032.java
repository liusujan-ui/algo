package zuochengyun10;


import java.util.Arrays;

//(B卷,100分)- 乱序整数序列两数之和绝对值最小（Java & JS & Python）
public class Class032 {


    public static void calc(String n) {
        int[] array = Arrays.stream(n.split(" ")).mapToInt(Integer::parseInt).toArray();
        Arrays.sort(array);
        int maxMinusIndex=-1;
        int min=Integer.MAX_VALUE;
        int minI=-1;
        int minJ=-1;
        for (int i = 0; i < array.length; i++) {
            if (array[i]<0) {
                maxMinusIndex++;
            }
            break;
        }
        if (maxMinusIndex==-1) {
            System.out.println(array[0]+" "+array[1]+" "+(array[0]+array[1]));
            return;
        }
        for (int i = maxMinusIndex; i >=0 ; i--) {
            for (int j = maxMinusIndex+1; j < array.length; j++) {
                int temp=Math.abs(array[i]+array[j]);
                if (temp==0){
                    System.out.println(array[i]+" "+array[j]+" "+(array[i]+array[j]));
                    return;
                }
                if (temp<min) {
                    min=temp;
                    minI=i;
                    minJ=j;
                }else {
                    break;
                }
            }
        }
        System.out.println(array[minI]+" "+array[minJ]+" "+(array[minI]+array[minJ]));
    }
    public static void main(String[] args) {
        calc("-1 -3 7 5 11 15");
    }
}
