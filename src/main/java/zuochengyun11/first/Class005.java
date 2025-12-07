package zuochengyun11.first;


import java.util.HashMap;

//(B卷,100分)- 文件目录大小（Java & JS & Python）
public class Class005 {

    static int resV=0;

    public static void calc(String[] arr,String target){
        HashMap<String,String> map=new HashMap<>();
        for (String string : arr) {
            String[] temp = string.split(" ");
            map.put(temp[0], temp[1]+" "+temp[2]);
        }

        solution(map,target);
        System.out.println(resV);
    }

    private static void solution(HashMap<String, String> map, String target) {
        if (!map.containsKey(target)) {
            return ;
        }
        String[] s = map.get(target).split(" ");
//        10 (4,5)
        resV+=Integer.parseInt(s[0]);
        String temp=s[1].substring(s[1].indexOf("(")+1,s[1].indexOf(")"));

        String[] split = temp.split(",");
        for (String string : split) {
            solution(map, string);
        }
//        return resV;
    }


    public static void main(String[] args) {
        String[] arr=new String[]{"4 20 ()","5 30 ()","2 10 (4,5)","1 40 ()"};
        calc(arr,"2");
    }
}
