package zuochengyun11.three;

import com.sun.org.apache.bcel.internal.generic.FALOAD;

import java.util.Scanner;

/**
 * @author 观自在
 * @date 2025-11-09 20:35
 */
public class test1 {



    static int share=0; //分的分数
    static int cnt=0; //分的次数

    public static boolean calc(int num){
        if(num<=2){return false;}
        int left = num/2;
        int right = num-left;
        cnt++;
        boolean calc = calc(left);
        if(calc){share+=1;}

        boolean calc1 = calc(right);
        if (calc1) {share+=1;}
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        if(i<=3){
            System.out.println(0+" "+3);
        }else {
            calc(11);
            System.out.println(cnt);
            System.out.println(share+2);
        }

    }
}
