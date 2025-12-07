package zuochengyun;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

//(B卷,100分)- VLAN资源池（Java & JS & Python）
public class Class028 {

    public static String vlanRemove(String oVlan,String target){
        ArrayList<String> strings = new ArrayList<>();

        int tgt=Integer.parseInt(target);
        String s="";
        StringJoiner stringJoiner = new StringJoiner(",");
        String[] split = oVlan.split(",");
        for (String string : split) {
            if (string.contains("-")) {
                String[] split1 = string.split("-");
                int temp1=Integer.parseInt(split1[0]);
                int temp2=Integer.parseInt(split1[1]);
                if (temp1<=tgt&&temp2>=tgt) {
                    if (temp1==(temp2-1)){
                        if (temp1==tgt){
                            string=temp2+"";
                        }else {
                            string=temp1+"";
                        }
                    }else if (temp1==tgt){
                        string=(temp1+1)+"-"+temp2;
                    }else if (temp2==tgt){
                        string=temp1+"-"+(temp2-1);
                    }else{
                        if (temp1+2==temp2){string=temp1+","+temp2;}
                        else{string=temp1+"-"+(tgt-1)+","+(tgt+1)+temp2;}
                    }
                }
            }else if (tgt==Integer.parseInt(string)) {
                string="";
            }
            if (!string.isEmpty()) {
//                String dVlan=insertOrder(strings,string);
            }

        }
        return oVlan;
    }

    private static List<String> insertOrder(List<String> strings,String string) {
        
        if (strings.isEmpty()){
            strings.add(string);
        }else {
            for (int i = 0; i < strings.size(); i++) {

            }
        }
        return strings;
    }

    public static void main(String[] args) {
        System.out.println(Integer.parseInt("21"));
    }
}
