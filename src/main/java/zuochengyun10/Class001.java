package zuochengyun10;


import java.util.Arrays;

//(B卷,100分)- 拔河比赛（Java & JS & Python & C）
//身高优先，体重次优先
public class Class001 {

    public static String[][] sort(String[] arr) {
        int num=10;
        String[][] res = new String[10][2];

        for (String s : arr) {
            String[] split = s.split(" ");
//            使用竞争模式
            insertArr(res, split);
        }
        return res;
    }

    private static void insertArr(String[][] res, String[] split) {
        int splitHeight=Integer.parseInt(split[0]);
        int splitTall=Integer.parseInt(split[1]);
        if (res[0][0]==null) {
            res[0]=split;
            return;
        }
        boolean flag=false;
        int i = 0;
        for (; i < res.length; i++) {
            if (res[i][0]==null) { //如果这个位置是空的
                flag=true;
                break;
            }
            int resHeight=Integer.parseInt(res[i][0]);
            int resTall=Integer.parseInt(res[i][1]);
            if ((splitHeight>resHeight)||((splitHeight==resHeight)&&(splitTall>resTall))) {
                flag=true;
                break;
            }
        }
        if (flag) {
            if (res[i][0]==null) {
                res[i]=split;
            }else{//从 i 位置都往后挪
                for (int j = res.length-1; j > i; j--) {
                    res[j]=res[j-1];
                }
                res[i]=split;
            }
        }
    }


    public static void main(String[] args) {
        String[] arr={"181 70","182 70","183 70","184 70","185 70","186 70","180 71","180 72","180 73","180 74","180 75"};
        String[][] sort = sort(arr);
        for (String[] strings : sort) {
            System.out.println(Arrays.toString(strings));
        }
    }
}
