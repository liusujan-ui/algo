package zuochengyun10;
//(B卷,100分)- 分糖果（Java & JS & Python & C）
public class Class014 {


    public static int divideSugar(int num,int cnt){ // 返回值是分多少次
        if (num==1){return cnt;}

        if (num%2==0){
            num = num/2;
            cnt++;
            return divideSugar(num,cnt);
        }
        if (num%2==1){
            int addOne=divideSugar(num+1,cnt+1);
            int minusOne=divideSugar(num-1,cnt+1);
            cnt=Math.min(minusOne,addOne);
        }

        return cnt;

    }
    public static void main(String[] args) {
        int i = divideSugar(6, 0);
        System.out.println(i);
    }
}
