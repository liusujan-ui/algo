package zuochengyun10;


//(B卷,100分)- 分割数组的最大差值（Java & JS & Python & C）
public class Class012 {


    public static void maxStep(String str){
        String[] split = str.split(" ");
        int[] arr = new int[split.length];
        int sum=0;
        int left=0;
        int max=0;
        for (int i = 0; i < split.length; i++) {
            int i1 = Integer.parseInt(split[i]);
            arr[i] = i1;
            sum+=i1;
        }
        for (int i = 0; i < arr.length; i++) {
            left+=arr[i];
            max=Math.max(Math.abs(sum-left-left),max);
        }
        System.out.println(max);
    }

    public static void maxStep1(String str){
        String[] split = str.split(" ");
        for (int i = 0; i < split.length; i++) {

        }
    }
    public static void main(String[] args) {
        String str = "1 -2 3 4 -9 7";
        maxStep(str);
    }
}
