package zuochengyun;

import java.util.HashMap;

//(B卷,100分)- 阿里巴巴找黄金宝箱(III) （Java & JS & Python）
//编号只差小于等于target的绝对值
public class Class032 {

    public static int find(String lst1,int target){
        String[] lst = lst1.split(",");
        HashMap<String, Integer> map = new HashMap<>();
        for (int i = 0; i < lst.length; i++) {
            String s = lst[i];

            if (map.containsKey(s)) {
                if ((i-map.get(s))>=target) {
                    return Integer.parseInt(lst[i-1]);
                }
            }
            map.put(s,i);
        }
        return -1;
    }
    public static void main(String[] args) {
        System.out.println(find("6,3,1,4,6", 3));
    }
}
