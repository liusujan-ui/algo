package zuochengyun10;


//(B卷,100分)- 计算最大乘积（Java & JS & Python & C）
public class Class024 {
    public static void similarity(String str,String str2){
        int length = str.length();
        int length2=str2.length();
        if(length<length2){
            String temp=str;
            str=str2;
            str2=temp;
        }
        boolean flag=true;
        for(int i=0;i<str2.length();i++){
            char c = str2.charAt(i);
            if(str.contains(String.valueOf(c))){
                flag=false;
                break;
            }
        }
        System.out.println(flag);
    }

    public static void main(String[] args) {

    }
}
