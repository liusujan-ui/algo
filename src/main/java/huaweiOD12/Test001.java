package huaweiOD12;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * @author 观自在
 * @description (B卷,100分)- 字符串摘要（Java & JS & Python & C）
 * @date 2025-12-07 17:27
 */
public class Test001 {
    @Data
    @AllArgsConstructor
    static class Tool{
        private int count;
        private boolean order=true; // true:不连续, false:连续
        private boolean current=false; // 是不是当前的统计量
    }

    public static void test(String s1){
        HashMap<Character,Tool> map = new HashMap<>();
        String s = s1.replaceAll("[^a-zA-Z]", "");
        char pre;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            // 如果是首次键
            if(!map.containsKey(c)){
                pre=c;
                map.put(c,new Tool(1,false,true));
            }
            // 如果是连续的键
            if(map.containsKey(c)&&map.get(c).current){
                map.get(c).order=false;
                map.get(c).count++;
            }
            // 如果不是连续的键
            if (map.containsKey(c)) {
                map.get(c);
            }
        }




        System.out.println(s);
    }

    public static void main(String[] args) throws FileNotFoundException {
//        test("aabbcc");


        // 打印默认的 System.out
        System.out.println("默认输出");

        // 创建一个文件输出流
        FileOutputStream fileOut = new FileOutputStream("output.txt");
        PrintStream filePrintStream = new PrintStream(fileOut);

        // 改变 System.out 的指向
        System.setOut(filePrintStream);

        // 现在的输出会被写入文件
        System.out.println("这个输出会被写入文件");

        // 关闭流
        filePrintStream.close();
    }
}
