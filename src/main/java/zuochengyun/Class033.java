package zuochengyun;

//(B卷,100分)- 阿里巴巴找黄金宝箱(V)（Java & JS & Python & C）
public class Class033 {

    public static int find(String lst, int k) {
        String[] split = lst.split(",");
        if (split.length < k) {
            return -1;
        }
        int max=0;
        int cur=0;
        for (int i = 0; i < split.length; i++) {
            if (i<=k-1) {
                max+=Integer.parseInt(split[i]);
                cur=max;
            }else {
                cur+=Integer.parseInt(split[i]);
                cur-=Integer.parseInt(split[i-k]);
                if (max<cur) {
                    max=cur;
                }
            }
        }
        return max;
    }
    public static void main(String[] args) {
        System.out.println(find("8", 1));
    }
}
