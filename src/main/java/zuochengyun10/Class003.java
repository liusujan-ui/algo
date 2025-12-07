package zuochengyun10;


import java.util.StringJoiner;

//(B卷,100分)- 报文重排序（Java & JS & Python & C）
public class Class003 {


    public static String reportRecover(String report){
        String[] split = report.split("\n");
        int num = Integer.parseInt(split[0]);
        String[] split1 = split[1].split(" ");
        String[] arr=new String[num];
        for (String s:split1) {
            int i = Integer.parseInt(s.charAt(s.length() - 1) + "")-1;
            arr[i]=s.substring(0,s.length()-1);
        }
        return String.join(" ", arr);
    }
    public static void main(String[] args) {
//        System.out.println("123".substring(1,2));
        String s="8\n" +
                "gifts6 and7 Exchanging1 all2 precious5 things8 kinds3 of4";
        System.out.println(reportRecover(s));
    }
}
