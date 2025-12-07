package zuochengyun10;


//(B卷,100分)- 分班（Java & JS & Python）
public class Class011 {


    public static void seperator(String str) {
        String[] split = str.split(" ");
        StringBuffer sb1 = new StringBuffer(); //1班
        StringBuffer sb2 = new StringBuffer(); //2班
        boolean flag=false;//如果是true就是在 1 班
        for (int i = 0; i < split.length; i++) {
            String[] split1 = split[i].split("/");
            int sNo = Integer.parseInt(split1[0]);//学生的编号
            String change = split1[1]; //是不是同班
            if (i == 0) {
                sb1.append(sNo).append(" ");
                flag=true;
                continue;
            }
            if ("N".equals(change)) {
                flag= !flag;
            }
            if (flag) {
                sb1.append(sNo).append(" ");
                continue;
            }
            sb2.append(sNo).append(" ");
        }
        System.out.println(sb1.toString().trim());
        System.out.println(sb2.toString().trim());
    }
    public static void main(String[] args) {
        seperator("1/N 2/Y 3/N 4/Y 5/Y");
    }
}
