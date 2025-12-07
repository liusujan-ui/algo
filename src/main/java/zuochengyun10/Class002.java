package zuochengyun10;

import java.util.HashMap;

//(B卷,100分)- 报文回路（Java & JS & Python）
public class Class002 {


    public static boolean judge(String s){
        String[] split = s.split("\n");
        HashMap<String, Integer> map = new HashMap<>();
        for (String string : split) {
            if (!map.containsKey(string)) {//不包含这个key
                String temp=string.split(" ")[1]+" "+string.split(" ")[0];
                if (map.containsKey(temp)) { //判断它是否包含反的
                    map.remove(temp);
                }else {
                    map.put(string, 1);
                }
            }
        }
        return map.isEmpty();
    }
    public static void main(String[] args) {
        String s="4\n" +
                "1 3\n" +
                "3 2\n" +
                "2 3\n" +
                "3 1";
        int i = s.indexOf("\n");
        String substring = s.substring(i).trim();

        System.out.println(judge(substring));
    }
}
