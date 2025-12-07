package zuochengyun10;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

//(B卷,100分)- 比赛的冠亚季军（Java & JS & Python）
public class Class005 {

    public static void compete(int[] arr){
        Queue<Integer> left = new LinkedList<>();
        Queue<Integer> right = new LinkedList<>();
        for (int i = 0; i < arr.length; i++) {
            int index1=i*2;
            int index2=i*2+1;
            if(index2<arr.length){

            }
        }
    }


    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int score = Arrays.stream(arr).reduce(0, (x,y)->x+y);
        System.out.println(score);
    }
}
