package zuochengyun10;


import java.time.Year;
import java.util.Arrays;
import java.util.Collections;

//(B卷,100分)- 比赛（Java & JS & Python）
public class Class004 {


    public static String judge(String str) {
        String[] split = str.split("\n");
        int teacher = Integer.parseInt(split[0].split(",")[0]);
        int student = Integer.parseInt(split[0].split(",")[1]);
        String scores=split[1];
        int[][] arr=new int[student][teacher];
        String[] split1 = scores.split("\n");
        for (int t=0;t<teacher;t++) {
            String[] split2 = split1[t].split(",");// 每一个专家的打分
            for (int s = 0; s < student; s++) {//每个学生的得分
                arr[s][t]=Integer.parseInt(split2[s]);
            }
        }

        String[] arr1=top3Select(arr);
        return String.join(",",arr1);

    }

    private static String[] top3Select(int[][] arr) {
        String[] top=new String[3];
        int[] fullScore=new int[3];

        for (int i = 0; i < arr.length; i++) { //不同学生
            int score = Arrays.stream(arr[i]).reduce(0, Integer::sum);
            if (top[0] == null) {
                top[0]=String.valueOf(i);
                fullScore[0]=score;
                continue;
            }


        }
        return top;
    }

    public static void main(String[] args) {

    }
}
