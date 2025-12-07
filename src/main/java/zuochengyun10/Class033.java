package zuochengyun10;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

//(B卷,100分)- 敏感字段加密（Java & JS & Python）
public class Class033 {

    public static void calc(String str,int n){
        String strR = str.replace("__", "_");
        Pattern compile = Pattern.compile("_");
        Matcher matcher = compile.matcher(strR);
        int left=0;
        int right=0;
        boolean flag=false;
        String res="";
        while (matcher.find()) {
            int start = matcher.start();
            n--;
            if (n==0) {// 找到需要隐藏的地方
                left=start;
                if(String.valueOf(strR.charAt(start+1)).equals("\"")){
                    flag=true;
                }
            }
            if(!flag&&n==-1){
                right=start;
            }
            if(flag&&String.valueOf(strR.charAt(start-1)).equals("\"")){
                right=start;
            }

            if(right>left){
                res+="password"+strR.substring(left,right);
                strR=strR.replace(res,"password_******");
                System.out.println(strR.replaceAll("_$",""));
                return;
            }
        }
            System.out.println("ERROR");
    }
    public static void main(String[] args) {
        String strR = "aaa_password_\"a12_45678\"_timeout__100_\"\"_";
        char x = strR.charAt(0);
//        System.out.println(x);
        calc(strR,2);
    }
}
