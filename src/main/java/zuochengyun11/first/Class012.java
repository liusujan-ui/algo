package zuochengyun11.first;


//(B卷,100分)- 增强的strstr（Java & JS & Python）
public class Class012 {


    public static void calc(String str,String str1){
        boolean flag=false;
        int i = str1.indexOf("[");
        int j = str1.indexOf("]");
        if(i!=-1&&j!=-1){
            flag=true;
        }
        if(!flag){
            System.out.println(findIndex(str,str1));return;
        }
        StringBuffer sb=new StringBuffer();
        for (int k = i+1; k < j; k++) {
            sb.append(str1.substring(0,i));
            sb.append(str1.charAt(k)).append(str1.substring(j+1,str1.length()));
            int index = findIndex(str, sb.toString());
            if(index!=-1){
                System.out.println(index);return;
            }
            sb.setLength(0);
        }
        System.out.println(-1);
    }

    private static int findIndex(String str, String str1) {
        int left=0;
        int right=0;
//        双指针的方式查找字符串
        boolean flag=false;
        StringBuffer sb=new StringBuffer();
        for (int j = 0; j < str.length(); j++) {
            if (str.length()-j<str1.length()) {
                return -1;
            }
            char temp = str.charAt(j);
            if (temp == str1.charAt(0)&&!flag) {
                left=j;
                flag=true;
            }
            if (temp == str1.charAt(j-left)&&flag) {
                right=j;
            }else {
                flag=false;
            }
            if (right-left+1==str1.length()) {
                return left;
            }

        }
        return -1;
    }

    public static void main(String[] args) {
//        String str1 = "[1234567]89";
//        int i = str1.indexOf("[");
//        int j = str1.indexOf("]");
//        System.out.println(str1.substring(i,j));
        calc("abd","b[cd]");
    }
}
