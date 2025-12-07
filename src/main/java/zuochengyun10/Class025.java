package zuochengyun10;


import java.util.Arrays;

//(B卷,100分)- 计算最接近的数（Java & JS & Python & C）
public class Class025 {


    public static void calc(int[] strs,int num){
        int[] temp = new int[strs.length];
        System.arraycopy(strs, 0, temp, 0, strs.length);
        Arrays.sort(temp);
        int mid=temp[strs.length/2];
        int min=Integer.MAX_VALUE;
        int minIndex=0;
        for (int i = 0; i < strs.length; i++) {
            if(i==strs.length-num){
                break;
            }
            int cnt = 1;
            int t=strs[i];
            while (cnt!=num) {
                t-=strs[i+cnt];
                cnt++;
            }
            t=Math.abs(t-mid);
            if(t==0){
                System.out.println(i);
                break;
            }
            if(t<min){
                minIndex=i;
                min=t;
            }
        }
        System.out.println(minIndex);
    }

    public static void main(String[] args) {
        calc(new int[]{50,50,2,3},2);
    }
}
