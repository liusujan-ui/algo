package zuochengyun10;


import java.util.Arrays;
import java.util.stream.IntStream;

//(B卷,100分)- 分苹果（Java & JS & Python & C）
public class Class013 {

    public static void print(String str){
        String[] split = str.split(" ");
        int total = 0;
        for (int i = 0; i < split.length; i++) {
            int weight=Integer.parseInt(split[i]);
            total ^= weight;
        }
        System.out.println(total);
    }
//  11 101 110

    public static int getResult(int n, int[] arr) {
        Arrays.sort(arr);

        int min = arr[0];
        int fault = min, correct = min;

        for (int i = 1; i < arr.length; i++) {
            int w = arr[i];
            fault ^= w;
            correct += w;
        }

        if (fault == 0) {
            return correct - min;
        } else {
            return -1;
        }
    }

    public static void seperatorApple(String str){
        String[] split = str.split(" ");
        IntStream intStream = Arrays.stream(split).mapToInt(Integer::parseInt);
        int[] array = intStream.toArray();
        Arrays.sort(array);
        for (int i = 0; i < array.length; i++) {

        }

    }
    public static void main(String[] args) {
        int[] arr={3,5,6};
        method(arr);

    }

    public static void method(int[] weights) {
        int total = 0;
        for (int i = 0; i < weights.length; i++) {
            total += weights[i];
        }

        if (total % 2 != 0) {
            System.out.println(-1);
            return;
        }

        int target = total / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        for (int w : weights) {
            for (int j = target; j >= w; j--) {
                if (dp[j - w]) {
                    dp[j] = true;
                }
            }
        }

        System.out.println(dp[target] ? target : -1);
    }
}
