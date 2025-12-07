package zuochengyun;



//(B卷,100分)- AI面板识别（Java & JS & Python & C）
public class Class025 {

    public static String[] AIBoardRecognize(String oStr){
        String[] split = oStr.split("\n");
        int lineNum = Integer.parseInt(split[0]);

//        先比较y1
        for (int i = 1; i <= lineNum; i++) {
            int curIndex=i;
            String maxStr = split[i];
            int maxY1=Integer.parseInt(String.valueOf(maxStr.charAt(2)));
            int maxX1=Integer.parseInt(String.valueOf(maxStr.charAt(1)));
            for (int j = i; j <= lineNum; j++) {
                String curStr = split[j];
                int curY1=Integer.parseInt(String.valueOf(curStr.charAt(2)));
                int curX1=Integer.parseInt(String.valueOf(curStr.charAt(1)));
                if (curY1<maxY1) {
                    curIndex=j;
                }else if (curY1==maxY1&&curX1>maxX1) {
                    curIndex=j;
                }
            }
            if (i!=curIndex) {
                swap(split, i, curIndex);
            }
        }
        return split;
    }

    private static void swap(String[] split, int i, int curIndex) {
        String temp=split[i];
        split[i]=split[curIndex];
        split[curIndex]=temp;
    }


    public static String result(String[] dStr){
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 1; i < dStr.length; i++) {
            stringBuffer.append(dStr[i].charAt(0)).append(" ");
        }
        return stringBuffer.toString();
    }

    public static void main(String[] args) {
        String oStr="5\n10022\n26183\n33254\n55476\n40426";
        String[] strings = AIBoardRecognize(oStr);
        String result = result(strings);
        System.out.println(result);
    }

}


