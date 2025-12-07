package zuochengyun10;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

//(B卷,100分)- 喊7的次数重排（Java & JS & Python）
public class Class022 {

//    21 / 5  7mod5=2 14/10=4
    public static void yell(String str){
        String[] split = str.split(" ");  //喊过的情况
        int num=split.length; // 总共有多少人
        int yellTotal=0;
        for(int i=0;i<num;i++){
            yellTotal+=Integer.parseInt(split[i]);
        }
        int i=1;
        HashMap<Integer,Integer> map=new HashMap<>();
        for (int j = 1; j <= num; j++) {
            map.put(j, 0);
        }
        int cnt=0;
//      喊7  或者数字中包含 7
        for (int j = 1; j <= yellTotal*7; j++) {
            if (j % 7 == 0||String.valueOf(j).contains("7")) {
                int key=j%num;
                map.put(key,map.get(key)+1);
                cnt++;
            }
            if (cnt==yellTotal) {
                break;
            }
        }
        Set<Integer> keys = map.keySet();
        StringBuffer sb=new StringBuffer();
        for (int j = 1; j <= num; j++) {
            sb.append(map.get(j)).append(" ");
        }
        System.out.println(sb.toString().trim());
    }



    public static void main(String[] args) {
        yell("0 0 0 2 1");
    }
}
