package zuochengyun11.first;


import java.util.Arrays;
import java.util.HashMap;

//(B卷,100分)- 跳房子I（Java & JS & Python）
public class Class002 {

    /**
     * 要知道慢工出细活，学习不是为了完成任务，不是为了做完。现在完全没有人让你做完，这不是作业
     */
    public static void calc(String str,int aim){
        int[] array = Arrays.stream(str.split(",")).mapToInt(Integer::parseInt).toArray();

        HashMap<Integer,Integer> map = new HashMap<>(); // value , index
        int maxCnt=0;
        boolean flag=false;
        for (int i = 0; i < array.length; i++) {
            int temp=aim-array[i];
            if (map.containsKey(temp)){
                System.out.println(i+" : "+map.get(temp)+" = "+temp+" : "+array[i]);
                flag=true;
                continue;
            }
            if (flag&&i+map.get(temp)>maxCnt){
                break;
            }
            map.put(array[i],i);
        }
    }
    public static void main(String[] args) {
        calc("-1,2,4,9,6",8);
    }
}
