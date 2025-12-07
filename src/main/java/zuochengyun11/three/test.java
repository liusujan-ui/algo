package zuochengyun11.three;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author 观自在
 * @date 2025-11-09 19:37
 */
public class test {

//    1-2abcd
    public void calc(){

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Pattern compile = Pattern.compile("([0-9]+[\\-+*][0-9]+)+");
        Matcher matcher = compile.matcher(s);
        ArrayList<String> list = new ArrayList<>();
        while(matcher.find()){
            String group = matcher.group();
            if(!group.isEmpty()){
                list.add(group);
            }
        }
        if(list.size()>0){



//            long[] split = Arrays.stream(temp.split("[\\-+*]")).mapToLong(Long::parseLong).toArray();
            long sum = 0;
//            if(temp.contains("+")){
//                sum= split[0]+split[1];
//            }
//            if(temp.contains("-")){
//                sum=split[0]-split[1];
//            }
//            if(temp.contains("*")){
//                sum=split[0]*split[1];
//            }
            System.out.println(Math.round(sum));
        }else {
            System.out.println(0);
        }

    }
}
