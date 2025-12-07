package zuochengyun10;
//(B卷,100分)- 数组拼接（Java & JS & Python & C）
public class Class048 {


    public static void calc(String[] arr,int n) {//n 表示每个截取的长度
        StringBuffer sb = new StringBuffer();
        int num=0;
        int breakCount=0;
        while (true) {
            for (int i = 0; i < arr.length; i++) {//每一次都是遍历n个 string
                String temp = arr[i];
                if (temp.length() < num+n&&temp.length()>num) {
                    sb.append(temp.substring(num,temp.length()));
                }else if (temp.length() >= num+n) {
                    sb.append(temp.substring(num, num + n));
                }else{
                    breakCount++;
                }
            }
            if (breakCount==n){
                break;
            }
            num+=n;
        }
        System.out.println(sb.toString());
    }
    public static void main(String[] args) {
        calc(new String[]{"2,5,6,7,9,5,7","1,7,4,3,4"},3);
    }
}
