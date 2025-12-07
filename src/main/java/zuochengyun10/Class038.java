package zuochengyun10;


import java.util.HashMap;

//(B卷,100分)- 全量和已占用字符集（Java & JS & Python）
public class Class038 {



    public static void calc(String originStr){
        String[] split = originStr.split("@");
        if(split[1].isEmpty()){
            System.out.println(split[0]);
            return;
        }
        HashMap<String,Integer> map = new HashMap<>();

        String[] origin = split[0].split(",");
        String[] occupy = split[1].split(",");

        StringBuffer sb = new StringBuffer();
        for(int i=0;i<origin.length;i++){
            String[] ort=origin[i].split(":");
            String or1 = ort[0];
            int or2 = Integer.parseInt(ort[1]);
            boolean flag=true;
            for (int j = 0; j < occupy.length; j++) {
                String[] oct=occupy[j].split(":");
                String oc1 = oct[0];
                int oc2 = Integer.parseInt(oct[1]);
                if(oc1.equals(or1)){
                    or2-=oc2;
                    if(oc2!=0){
                        sb.append(or1).append(":").append(or2).append(",");
                        flag=false;
                    }
                    break;
                }
            }
            if(flag){
                sb.append(or1).append(":").append(or2).append(",");
            }
        }

        System.out.println(sb.toString().replaceAll(",$",""));
    }
    public static void main(String[] args) {
        calc("a:3,b:5,c:2@a:1,b:2");
    }
}
