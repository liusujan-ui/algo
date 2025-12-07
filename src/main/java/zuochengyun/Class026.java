package zuochengyun;

//(B卷,100分)- IPv4地址转换成整数（Java & JS & Python）
public class Class026 {
    public static long parseInt(String oStr) {
        long sum=0;
        String[] split = oStr.split("#");
        for (int i = 0; i < split.length; i++) {
//            31~24 23~16 15~8 7-1
            long l= (long) (1L <<(8L *(3-i)));
            sum+=Integer.parseInt(split[i])*l;
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println(parseInt("1#0#0#0"));
    }
}
