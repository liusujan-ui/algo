package zuochengyun10;


import java.util.Arrays;

//(B卷,100分)- 数字反转打印（Java & JS & Python）
public class Class047 {

    public static void calc(int n){ //打印多少行
//        先计算每一行开头打印什么
        if(n==1){
            System.out.println("1***");
            return;
        }
        int[] ints = firstNum(n);
        StringBuffer sb = new StringBuffer();
        for (int i = 1; i <= n; i++) {
            int blackSpace=n-i;
            for(int j=0;j<blackSpace;j++){sb.append("    ");}// 打印头部的空格
            int firstNum = ints[i-1];//拿到头部数字
            if(i%2==1){  // 第i行 奇数行
                for (int j = 0; j < i; j++) {
                    int temp = firstNum+j;
                    sb.append(addLen(temp)).append("    ");
                }
                System.out.println(sb.toString());
                sb.setLength(0);
                
            }
            if(i%2==0){ // 第i行 偶数行
                for (int j = 0; j < i; j++) {
                    int temp=firstNum-j;
                    sb.append(addLen(temp)).append("    ");
                }
                System.out.println(sb.toString());
                sb.setLength(0);
            }
        }
    }

    private static String addLen(int firstNum) {
        String s = String.valueOf(firstNum);
        StringBuilder sb = new StringBuilder(s);
        for (int i = 0; i < 4-s.length(); i++) {
            sb.append("*");
        }
        return sb.toString();
    }

    public static int[] firstNum(int n){ // 应该返回的是一个list数组
        if(n==1){
            return new int[]{1};
        }
        if(n==2){
            return new int[]{1,3};
        }
//       n==偶数的情况
        int even=1;
        int odd=0;
        int[] arr=new int[n];

        for (int i = 1; i <= n; i++) { //这里的i 对应的打印的行号
            even+=i-1;
            odd+=i;
            if(i%2==1){ // 奇数的时候正常
                arr[i-1]=even;
            }
            if(i%2==0){ // 偶数的时候
                arr[i-1]=odd;
            }

        }
        return arr;
    }

    public static void main(String[] args) {
        calc(30);
    }
}
