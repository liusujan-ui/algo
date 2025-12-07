package zuochengyun;

import javax.xml.transform.Source;

//(B卷,100分)- 按单词下标区间翻转文章内容（Java & JS & Python & C）
public class Class034 {

    public static String reverseWords(String s,int start, int end) {
        if (start <0) {start = 0;}
        String[] split = s.split(" ");
        for (int i = start; i <=end; i++) {
            String temp = split[i];
            split[i] = split[end - i+start];
            split[end - i+start] = temp;
            if (i>=(end-start)/2) {break;}
        }
        return String.join(" ", split);
    }
    public static void main(String[] args) {
        System.out.println(reverseWords("I am a developer", 1, 2));
    }
}
