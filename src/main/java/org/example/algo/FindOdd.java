package org.example.algo;

public class FindOdd {

        /**
     * 找出数组中唯一一个出现一次的奇数。
     * 假设数组中只有一个奇数出现一次，其余的数都出现两次。
     *
     * @param num 包含整数的数组
     */
    public static void findOdd(int[] num){
        int count = 0; // 用于存储数组中所有元素的异或结果
        for (int j : num) {
            count ^= j; // 将每个元素与count进行异或运算
        }
        System.out.println(count); // 输出唯一一个出现一次的奇数
    }



        /**
     * 找出数组中两个不同的奇数。
     * 假设数组中有且仅有两个奇数出现一次，其余的数都出现两次。
     *
     * @param num 包含整数的数组
     */
    public static void findOdd2(int[] num){
        int temp = 0; // 用于存储数组中所有元素的异或结果，即两个奇数的异或结果
        for (int i : num) {
            temp ^= i; // 将每个元素与temp进行异或运算
        }
        // 找到temp的二进制表示中最右边的1的位置
        int zero = temp & (~temp + 1);
        int a = 0; // 用于存储其中一个奇数
        for (int i : num) {
            // 根据最右边的1的位置将数组中的元素分成两组
            if ((i & zero) != 0) {
                a = a ^ i; // 将满足条件的元素与a进行异或运算
            }
        }
        // 输出两个奇数
        System.out.println(a + " " + (temp ^ a));
    }

    public static void main(String[] args) {
        int[] arr={1,1,1,2,2,3,3,4,4,4,5,5};
//        findOdd(arr);
        findOdd2(arr);
    }
}
