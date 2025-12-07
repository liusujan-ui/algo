package zuochengyun10;

import java.util.Arrays;

//(B卷,100分)- 生日礼物（Java & JS & Python & C）
public class Class041 {

//    二分查找法
    public static int binarySearch(int[] arr, int target) { //如果有target直接返回 位置i，如果没有target返回最大<target 位置i
        int left = 0, right = arr.length - 1;
        if (arr[left]>target) {
            return -1;
        }
        if (arr[right]<=target) {
            return right;
        }
        if (arr[left]==target) {
            return left;
        }
        while(true){
            int mid = left + (right - left)/2;
            if (arr[mid]==target) {
                return mid;
            }
            if (arr[mid]>target) {
                if (arr[mid-1]<target) {
                    return mid-1;
                }
                right=mid-1;
            }
            if (arr[mid]<target) {
                if (arr[mid+1]>target) {
                    return mid;
                }
                left=mid+1;
            }
        }
    }
    public static void calc1(String cake,String gift,int money) {
        int[] oCake = Arrays.stream(cake.split(",")).mapToInt(Integer::parseInt).toArray();
        int[] oGift = Arrays.stream(gift.split(",")).mapToInt(Integer::parseInt).toArray();
        Arrays.sort(oCake);
        Arrays.sort(oGift);
        int count = 0;
        for (int i = 0; i < oCake.length; i++) {
            int cakePrice = oCake[i];
            int targetPrice = money-cakePrice;
            int i1 = binarySearch(oGift, targetPrice);
            if (i1!=-1) {
                count+=i1+1;
            }
        }
        System.out.println(count);
    }

    public static void calc(String cake,String gift,int money){
        int[] oCake = Arrays.stream(cake.split(",")).mapToInt(Integer::parseInt).toArray();
        int[] oGift = Arrays.stream(gift.split(",")).mapToInt(Integer::parseInt).toArray();
        Arrays.sort(oCake);
        Arrays.sort(oGift);
        int cnt=0; //表示能够购买的方案的数量
        for (int i = 0; i < oCake.length; i++) {
            for (int j = 0; j < oGift.length; j++) {
                int temp=oCake[i]+oGift[j];
                if(temp>money){
                    break;
                }
                System.out.println(oCake[i]+"-"+oGift[j]);
                cnt++;
            }
        }

        System.out.println(cnt);


    }
    public static void main(String[] args) {
        calc1("10,20,5","5,5,2",15);
    }
}
