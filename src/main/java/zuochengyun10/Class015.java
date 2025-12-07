package zuochengyun10;

public class Class015 {

//    上楼，每次一步，或者两步
//    结束条件
//    递归一次的逻辑
    public static int step(int steps){
        if(steps==1){
            return 1;
        }
        if(steps==2){
            return 2;
        }
        int cnt=0;
        cnt=step(steps-1)+step(steps-2);
        return cnt;
    }

    public static void main(String[] args) {
        System.out.println(step(4)); //1111、121 211 112 22
    }
}
