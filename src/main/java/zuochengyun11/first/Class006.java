package zuochengyun11.first;


import java.util.ArrayList;

//(B卷,100分)- 五子棋迷（Java & JS & Python & C）
public class Class006 {


//    -1代表白子，0代表空位，1 代表黑子
//    数组长度L，满足 1 < L < 40，L为奇数

//    找到一个空位(0)，用棋子(1/-1)填充该位置，可以使得当前子的最大连续长度变大
//    如果存在多个位置，返回最靠近中间的较小的那个坐标
    public static void calc(String[] arr,String target){
//        [start,end]
        ArrayList<int[]> list = new ArrayList<>();
        ArrayList<Integer> list1 = new ArrayList<>();
        int left=0;
        int right=0;
        boolean flag=false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(target)) {
                if (!flag) {
                    left = i;
                    right =i;
                }
                if (right+1 == i) {
                    right = i; // right keep move
                }
                flag=true;
                continue;
            }
            if (flag) {
                list.add(new int[]{left,right});
                list1.add(right-left);
                flag=false;
            }
        }

//        看总共有多少种看法
    }
    public static void main(String[] args) {

    }
}
