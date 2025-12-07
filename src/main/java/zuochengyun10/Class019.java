package zuochengyun10;

import java.util.Arrays;

//(B卷,100分)- 高矮个子排队（Java & JS & Python & C）
public class Class019 {

    public static void reorder(int[] arr) {
        if (arr[0]>=arr[1]) { //   高 低 高
            for (int i = 1; i < arr.length; i++) {
                if(i%2==1) {
                    if(arr[i]>arr[i-1]) {
                        int temp = arr[i];
                        arr[i] = arr[i-1];
                        arr[i-1] = temp;
                    }
                }else {
                    if(arr[i]<arr[i-1]) {
                        int temp = arr[i];
                        arr[i] = arr[i-1];
                        arr[i-1] = temp;
                    }
                }
            }
            return;
        }
        for (int i = 1; i < arr.length; i++) { //  低 高 低
            if(i%2==1) {
                if(arr[i]<arr[i-1]) {
                    int temp = arr[i];
                    arr[i] = arr[i-1];
                    arr[i-1] = temp;
                }
            }else {
                if(arr[i]>arr[i-1]) {
                    int temp = arr[i];
                    arr[i] = arr[i-1];
                    arr[i-1] = temp;
                }
            }
        }

    }

    public static void main(String[] args) {
        int[] arr={4,1,3,5,2};
        reorder(arr);
        System.out.println(Arrays.toString(arr));
    }
}
