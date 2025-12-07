package org.example.algo;


import org.springframework.stereotype.Component;

@Component
public class loopExer {

    //100文100机 文买公鸡3、母鸡2、小鸡1/3
    public int loop1(){
        for (int i = 0; i < 33; i++) {
            for (int j = 0; j < 50; j++) {
                int k=(100-i*3-2*j)*3;
                if (k>=0&&i+j+k==100){
                    System.out.printf("%d %d %d\n",i,j,k);
                }
            }
        }
        System.out.println(8<<1);
        return 0;
    }
    //10层台阶的做法有多少种，一次1接或者2节。动态规划
    public static int loop2(int num){
        if (num==1){
            return 1;
        }
        if (num==2){
            return 2;
        }
        return loop2(num-1)+loop2(num-2);
    }
    public static void main(String[] args) {
        System.out.println(loop2(10));
    }
}
