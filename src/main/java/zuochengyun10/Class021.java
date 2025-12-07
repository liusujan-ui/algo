package zuochengyun10;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Set;

//(B卷,100分)- 关联子串（Java & JS & Python & C）
public class Class021 {

//    滑动窗口的方式
    public static void find(String str1, String str2) {
        char[] arr1 = str1.toCharArray();
        HashMap<Character, Integer> map = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        for (int i = 0; i < arr1.length; i++) {
            map.put(arr1[i], map.getOrDefault(arr1[i], 0) + 1);
            map2.put(arr1[i], map2.getOrDefault(arr1[i], 0) + 1);
        }
        for (int i = 0; i < str2.length(); i++) {

            int k=i+arr1.length;//尾部index
            if (k==str2.length()) {
                break;
            }
            int j=i;
            for (; j < k; j++) {
                char temp=str2.charAt(j);
                if (map.containsKey(temp)&&map.get(temp)>0) {
                    map.put(temp, map.get(temp)-1);
                }else{
                    break;
                }
            }
            if (j == k) {
                System.out.println(i);
                return;
            }
            if (i!=j){
                Set<Character> keys = map2.keySet();
                for (Character key : keys) {
                    map.put(key, map2.get(key));
                }
            }
        }
        System.out.println(-1);
    }

    public static void main(String[] args) {
        find("abc", "efghicbaiii");
    }
}
