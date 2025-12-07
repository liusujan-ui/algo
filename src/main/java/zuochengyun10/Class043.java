package zuochengyun10;

//(B卷,100分)- 事件推送（Java & JS & Python & C）
public class Class043 {

    public static void calc(int[] A,int[] B,int R){
//        Ai<=Bj  Bj-Ai<=R
        for (int i=0;i<A.length;i++) {
            int Bindex=binarySearch(A[i],B,R);
            if (Bindex!=-1) {
                System.out.println(A[i]+" "+B[Bindex]);
            }
        }
    }

    private static int binarySearch(int a, int[] b, int r) {
        int low=0,high=b.length-1,mid=0;
        if (b[b.length-1]<a) {return -1;}
        while (low<high) {
            mid=low+(high-low)/2;
            if (b[mid]>=a+r) {
                high=mid-1;
            }else {
                low=mid+1;
            }
        }
        if (b[mid]>=a) {
            return mid;
        }
        return -1;
    }

    public static void main(String[] args) {
        calc(new int[]{1,5,5,10},new int[]{1,3,8,8,20},5);
    }
}
