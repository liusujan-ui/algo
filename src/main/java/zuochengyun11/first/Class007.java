package zuochengyun11.first;


import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//(B卷,100分)- 相对开音节（Java & JS & Python）
public class Class007 {

    public static void calc(String str){
        String[] split = str.split(" ");
        StringBuffer sb=new StringBuffer();
        for(int i=0;i<split.length;i++){
            String temp = split[i];
            for (int j = temp.length()-1; j >= 0; j--) {
                sb.append(temp.charAt(j));
            }
            sb.append(" ");
        }
        System.out.println(sb.toString().trim());
    }

    public static void calc2(String str){
        Pattern p = Pattern.compile("[^a-z]");
        Matcher matcher = p.matcher(str.replaceAll(" ", ""));
        if(matcher.find()){
            System.out.println(matcher.group());
            return;
        }

        Stack<Character> stack=new Stack<>();
        for(int i=0;i<str.length();i++){
            char c=str.charAt(i);
            stack.push(c);
        }
        while(!stack.isEmpty()){
            char c=stack.pop();
            System.out.print(c);
        }
    }

    public static void main(String[] args) {
        calc2("ekam a ekac");
    }
}
