package zuochengyun10;


//(B卷,100分)- 求最小步数（Java & JS & Python & C）
public class Class037 {


    public static void calc(int str){
        if(str==1){
            System.out.println(2);return;
        }
        int num1=str/3;
        int num2=str%3;
        if (num2==0){
            System.out.println(num1);return;
        }
        System.out.println(num1 + 1);
    }
    public static void main(String[] args) {
        calc(1);
    }
}
