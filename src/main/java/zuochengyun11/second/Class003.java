package zuochengyun11.second;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.StringJoiner;

//(B卷,100分)- 找最小数（Java & JS & Python）
public class Class003 {
    static ArrayList<Integer> values=new ArrayList<>();

    public static void calc(int[] nums,int num) {

        int minI=0;
        int len=nums.length-num;//最终刘书的长度 3
        int maxLen=nums.length; //7

        for (int i = 0; i < num; i++) {
            if (len==0) {
                break;
            }
            if (i==0) {
                minI = getMin(nums, 0, maxLen-len); // min : 表示的是最小的那个位置
                values.add(nums[minI]);
                len--;
            }else{
                minI = getMin(nums, minI+1, maxLen-len);
                len--;
                values.add(nums[minI]);
            }
        }
        StringJoiner stringJoiner = new StringJoiner("");
        for (int i = 0; i < values.size(); i++) {
            stringJoiner.add(String.valueOf(values.get(i)));
        }
        System.out.println(stringJoiner.toString());
    }

    public static int getMin(int[] nums,int start,int end) { //每一次找最小的那一位
        int temp=10;
        int minI=0;
        for (int i = start; i <= end; i++) {
            if (nums[i]<temp) {
                temp=nums[i];
                minI=i;
            }
        }
        return minI;
    }
    public static void main(String[] args) {
        int[] arr={2,6,3,5,3,0,1};
        calc(arr,4);
    }
}
