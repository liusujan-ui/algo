package zuochengyun10;


//(B卷,100分)- 矩阵稀疏扫描（Java & JS & Python & C）
public class Class028 {

    public static String calc(int[][] arr){
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum+=maxV(arr[i]);
        }
        return String.valueOf(sum);
    }

    private static int maxV(int[] ints) {
        int max=-1;
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < ints.length; i++) {
            for (int j = i; j < ints.length+i; j++) {
                sb.append(ints[j%ints.length]);
            }
            int k = Integer.parseInt(sb.toString(),2);
            sb.setLength(0);
            max=Math.max(max,k);
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(calc(new int[][]{{1,0,0,0,1},{0,0,0,1,1},{0,1,0,1,0},{1,0,0,1,1},{1,0,1,0,1}}));
    }
}
