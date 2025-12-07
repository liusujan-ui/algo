package zuochengyun10;


import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;

//(B卷,100分)- 数大雁（Java & JS & Python）
public class Class044 {
    static HashMap<String,Integer> map=new HashMap<>();


    public static void calc(String input) {
//        先将不同的quack拼接起来
        String voice="quack";
        for (int i=1;i<=voice.length();i++) {
            map.put(voice.substring(0,i),0);
        }
        for (int i = 0; i < input.length(); i++) {
            String s = input.substring(i,i+1);
            if(s.equals("q")){
                map.put(s,map.get(s)+1);
            }else if(s.equals("u")){
                if(map.get("q")>=1){
                    map.put("q",map.get("q")-1);
                    map.put("qu",map.get("qu")+1);
                }
            }else if(s.equals("a")){
                if(map.get("qu")>=1){
                    map.put("qu",map.get("qu")-1);
                    map.put("qua",map.get("qua")+1);
                }
            }else if(s.equals("c")){
                if(map.get("qua")>=1){
                    map.put("qua",map.get("qua")-1);
                    map.put("quac",map.get("quac")+1);
                }
            }else if(s.equals("k")){
                if(map.get("quac")>=1){
                    map.put("quac",map.get("quac")-1);
                    map.put("quack",map.get("quack")+1);
                }
            }
        }

        System.out.println(map.get("quack"));

//        String[] array = Arrays.stream(input.split("")).

    }
    public static void main(String[] args) {
        calc("qququaauqccauqkkcauqqkcauuqkcaaukccakkck\n");
    }
}
