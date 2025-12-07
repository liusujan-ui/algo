package zuochengyun10;


import java.util.Arrays;
import java.util.zip.Inflater;

//(B卷,100分)- 食堂供餐（Java & JS & Python & C）
public class Class042 {



//    使用二分查找法，查找满足的公式
    public static void calc(int readyNum,int[] take){
        int maxp=0;
        for (int i : take) {
            maxp=Math.max(maxp,i);
        }
//        0-maxp

        int res=binarySearch(take,maxp,readyNum);
        System.out.println(res);

    }

    private static int binarySearch(int[] take, int maxp,int readyNum) {
        int left=0,right=maxp;
        int mid=0;
        while (left<right) {
            mid=left+(right-left)/2;
            boolean provide = provide(mid, readyNum, take);
            if (provide) {
                right=mid;
            }else {
                left=mid+1;
            }
        }

        return mid;
    }

    private static boolean provide(int x,int readyNum,int[] take){
        int left=0;
        for (int i = 0; i < take.length; i++) {
            if (i == 0) {
                left=readyNum-take[i];
                continue;
            }
            left=left+x-take[i];
            if (left<0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        calc(14,new int[]{10,4,5});
    }
}
