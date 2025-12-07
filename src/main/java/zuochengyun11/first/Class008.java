package zuochengyun11.first;


//(B卷,100分)- 响应报文时间（Java & JS & Python & C）
public class Class008 {


    static int minTime=Integer.MAX_VALUE;

    public static int solve(int num){
        String binaryString = Integer.toBinaryString(num);
        int low=Integer.parseInt(binaryString.substring(0,binaryString.length()-4),2);
        int high=Integer.parseInt(binaryString.substring(4,binaryString.length()-1),2);
        return (low | 0x10) << (high + 3);
    }
    public static void calc(String str){
        String[] split = str.split("\n");
        for(int i=0;i<split.length;i++){
            String[] temp = split[i].split(" ");
            int t1=Integer.parseInt(temp[0]);
            int t2=Integer.parseInt(temp[1]);
            if(t2>=128){
                minTime=Math.min(minTime,solve(t2)+t1);
                continue;
            }
            minTime=Math.min(minTime,t2+t1);

        }
        System.out.println(minTime);
    }
    public static void main(String[] args) {
        String str="0 255\n" +
                "200 60";
        calc(str);
    }
}
