package zuochengyun10;



//(B卷,100分)- 非严格递增连续数字序列（Java & JS & Python & C）
public class Class010 {

    public static void strMaxLength(String str) {
        char[] chars = str.toCharArray();
        int max = 0;
        boolean flag = false; //当更新为 true时，表示一次的结束，需要更新max
        int postIndex=-1;
        int curLength = 0;
        for (int i = 0; i < chars.length; i++) {
            int cur = chars[i]-48;
            if (cur>=0 && cur<=9) {
                if (postIndex == -1) {
                    postIndex = i;
                    curLength++;
                    continue;
                }
                if ((chars[postIndex]-48 == cur-1||chars[postIndex]-48==cur)&&postIndex==i-1) {
                    postIndex = i;
                    curLength++;
                    continue;
                }
                flag = true;
                postIndex = i;
            }else {
                postIndex = -1;
                flag = true;
            }
            if (flag) {
                max = Math.max(max, curLength);
                if (postIndex!=-1) {
                    curLength = 1;
                }else {
                    curLength = 0;
                }
            }
        }
        System.out.println(max);
    }

    public static void main(String[] args) {
        strMaxLength("abc223445A0123456789A334bc"); //48-57
    }
}
