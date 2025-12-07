package zuochengyun10;


import org.aspectj.weaver.ast.Var;

import java.util.StringJoiner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//(B卷,100分)- 磁盘容量排序（Java & JS & Python）
public class Class008 {


    public static void reSort(String str){
        String[] split = str.split("，");
//        M G T
        Pattern M = Pattern.compile("(\\d+)M");
        Pattern G = Pattern.compile("(\\d+)G");
        Pattern T = Pattern.compile("(\\d+)T");

        Node head=null;
        for (int i = 0; i < split.length; i++) {
            int sum = 0;
            Matcher mmatcher = M.matcher(split[i]);
            while (mmatcher.find()) {
                sum += Integer.parseInt(mmatcher.group(1));
            }
            Matcher gmatcher = G.matcher(split[i]);
            while (gmatcher.find()) {
                sum += Integer.parseInt(gmatcher.group(1))*1024;
            }
            Matcher tmatcher = T.matcher(split[i]);
            while (tmatcher.find()) {
                sum += Integer.parseInt(tmatcher.group(1))*1024*1024;
            }
//           其实插入比较多
            Node temp=new Node(sum,i);
            if(head==null){
                head=temp;
            } else if (temp.value>head.value){
                temp.next=head;
                head=temp;
            } else{
                Node cur=head;
                while (cur.next!=null) {
                    if(cur.value>=temp.value&&temp.value>=cur.next.value){
                        temp.next=cur.next;
                        cur.next=temp;
                        break;
                    }
                    cur=cur.next;
                }
                if(temp.value<cur.value){
                    cur.next=temp;
                }
            }
        }
        Node temp1=head;
        StringJoiner stringJoiner = new StringJoiner(",");
        while (temp1!=null) {
            stringJoiner.add(split[temp1.index]);
            temp1 = temp1.next;
        }
        System.out.println(stringJoiner.toString());
    }
    public static void main(String[] args) {

//        reSort("1T，20M，3G，10G6T，3M12G9M");
        String s="1T，20M，3G，10G6T，3M12G9M";
        Pattern compile = Pattern.compile("\\d+M");
        Matcher matcher = compile.matcher(s);
        while(matcher.find()){
            System.out.println(matcher.group());
        }

    }
}

class Node {
    public int value;
    public int index;
    public Node next;

    public Node(int value, int index) {
        this.value = value;
        this.index = index;
    }
}


