package zuochengyun11.three;



/**
 * @author 观自在
 * @date 2025-11-09 22:00
 */
public class test3 {

    static StringBuffer sb = new StringBuffer();

    public static void main(String[] args) {
        solve();
        System.out.println(calc4());

    }
    public static void solve(){
        String s="1+30-2+5+7*0";
        int left=0,right=0,res=0;
        String[] split = s.split("[\\-+*]");
        String[] split1 = s.split("[0-9]+");

        for(int i=0;i<split.length;i++){

        }

    }
    public static String calc4(){

        String s="ab1+3+5*7c1+30-2+5+7*0-d";
        String res="";
        for(int i=0;i<s.length();i++){
            int c=s.charAt(i);
            if(isLegal(c)==1&&(sb.length()==0)){ //数字且是第一个数字
                sb.append(s.charAt(i));
                continue;
            }
            if(sb.length()!=0){
                char c1 = sb.charAt(sb.length() - 1); //上一个字符
                if(isLegal(c1)==1){ // 上一个是数字
                    if(isLegal(c)==0){ //结束
                        res=res.length()>sb.length()?res:sb.toString();
                        sb.setLength(0);
                        continue;
                    }
                    sb.append((char) c);
                }
                if(isLegal(c1)==2){
                    if(isLegal(c)==0){//结束
                        res=res.length()>sb.substring(0,sb.length()-1).length()?res: sb.substring(0,sb.length()-1);
                        sb.setLength(0);
                        continue;
                    }
                    if(isLegal(c)==1){
                        sb.append((char) c);
                    }
                }

            }

        }
        return res;

    }
    public static int isLegal(int n){
        if(n>=48&&n<=57){
            return 1;
        }
        if(n==43||n==42||n==45){
            return 2;
        }
        return 0;
    }

//    public static void main(String[] args) {

//        StringBuffer sb=new StringBuffer();
//        sb.append(1);
//        sb.append(2);
//        sb.append(3);
//        System.out.println(sb.substring(0, sb.length() - 1));
//        System.out.println(sb.charAt(sb.length() - 1));
//        calc4();
//        int c='+';
//        System.out.println(c);
//        int c1='-';
//        System.out.println(c1);
//        int c2='*';
//        System.out.println(c2);
//    }
}
