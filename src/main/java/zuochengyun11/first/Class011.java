package zuochengyun11.first;

import java.util.Arrays;

//(B卷,100分)- 运维日志排序（Java & JS & Python & C）
public class Class011 {

    public static void calc(String str){
        String[] split = str.split("\n");
        Arrays.stream(split).sorted(
                (x,y)->{
//                    23:41:08.023
                    String[] splitx = x.split(":");
                    String[] splity = y.split(":");

                    for (int i = 0; i < 2; i++) {
                        int t1=Integer.parseInt(splitx[i]);
                        int t2=Integer.parseInt(splity[i]);
                        if(t1<t2){return -1;}
                        if(t1>t2){return 1;}
                    }
                    String[] split1 = splitx[2].split("\\.");
                    String[] split2 = splity[2].split("\\.");
                    for (int i = 0; i < 2; i++) {
                        int t1=Integer.parseInt(split1[i]);
                        int t2=Integer.parseInt(split2[i]);
                        if(t1<t2){return -1;}
                        if(t1>t2){return 1;}
                    }
                    return 0;
                }
        ).forEach(System.out::println);
    }

    public static void main(String[] args) {
        calc("22:41:08.023\n" +
                "22:41:08.23");
    }
}
