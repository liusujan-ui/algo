package zuochengyun11.four;

import java.util.ArrayList;

/**
 * @author 观自在
 * @description (B卷,100分)- 字符串分割（Java & JS & Python）
 * @date 2025-11-29 13:02
 */
public class Test2 {

    /**
     * valueList：计算当前不停在迭代的水仙花数，当某一组水仙花数迭代完成则为0，并将valueList在该基础数上新添一个继续迭代
     * sonCnt：计算每个迭代的水仙花数，已经分为的个数
     * @param str
     */
    public static void cut(String str){
        ArrayList<Integer> valueList=new ArrayList<>();
        ArrayList<Integer> sonCnt=new ArrayList<>();
        valueList.add(0);sonCnt.add(0);
        int ValueCnt=1;
        for(int i=0;i<str.length();i++){
            int temp=str.charAt(i);
            for (int j = 0; j < ValueCnt; j++) {
                int temp1=valueList.get(j)+temp;
                if(isaffodil(temp1)){ // 如果已经是水仙花数：将该位置算为0，在原基础上新增一个
                    valueList.set(j,0);
                    sonCnt.set(j,sonCnt.get(j)+1);
                    valueList.add(temp1);
                    sonCnt.add(sonCnt.get(j));
                }else { //如果不是水仙花数
                    valueList.set(j,temp1);
                }
            }
            ValueCnt=valueList.size();
        }

        int index=0;
        int res=0;
        for(int i=0;i<valueList.size();i++){
            if(valueList.get(i)==0){
                res++;
                if (res==1){
                    index=i;
                }
            }
        }
        if(res==0){
            System.out.println(0);
        }else if (res>=2){
            System.out.println(-1);
        }else {
            System.out.println(sonCnt.get(index));
        }
    }

    public static boolean isaffodil(int num){
        int temp=num;
        int sum=0;
        while(temp>0){
            sum+= (int) Math.pow(temp%10,3);
            temp/=10;
        }
        return sum==num;
    }
    public static void main(String[] args) {
        int b='A',a='X';
//        System.out.println(a);
//        System.out.println(b);

//        System.out.println(isaffodil(151));
        cut("f3@d5a8");
    }

}
