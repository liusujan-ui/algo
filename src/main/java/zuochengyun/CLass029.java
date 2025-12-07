package zuochengyun;

//(B卷,100分)- 阿里巴巴找黄金宝箱(I)（Java & JS & Python & C）
public class CLass029 {

    public static int findTreasure(String cases) {
        String[] caseList = cases.split(",");
        int[] caseArr = new int[caseList.length];
        for (int i = 0; i < caseList.length; i++) {
            caseArr[i] = Integer.parseInt(caseList[i]);
        }
        if (caseArr.length == 1){
            return 0;
        }if (caseArr.length == 2){
            return -1;
        }
        for (int i = 0; i < caseArr.length; i++) {
            if (judge(caseArr,i)){
                return i;
            }
        }
        return -1;

    }

    private static boolean judge(int[] caseArr, int i) {
        int sum=0;
        if (i == 0){
            for (int j = 1; j < caseArr.length; j++) {
                sum+=caseArr[j];
            }
            return sum == 0;
        }
        if (i == caseArr.length-1){
            for (int j = 0; j < caseArr.length-1; j++) {
                sum+=caseArr[j];
            }
            return sum == 0;
        }
        int s1=0,s2=0;
        for (int j = 0; j <= i-1; j++) {
            s1+=caseArr[j];
        }
        for (int j = i+1; j < caseArr.length; j++) {
            s2+=caseArr[j];
        }
        return s1==s2;
    }

    public static int findTreasure2(String cases) {
        String[] caseList = cases.split(",");
        int[] caseArr = new int[caseList.length];
        for (int i = 0; i < caseList.length; i++) {
            caseArr[i] = Integer.parseInt(caseList[i]);
        }
        int sumLeft=0;
        int sumRight=0;
        for (int i = 0; i < caseArr.length; i++) {
            sumRight+=caseArr[i];
        }
        for (int i = 0; i < caseArr.length; i++) {
            if(i==0&&sumRight==0){
                return i;
            }
            if (i == 0) {
                sumRight=sumRight-caseArr[0];
            }
            if(i!=0){
                sumLeft+=caseArr[i-1];
                sumRight-=caseArr[i];
                if(sumLeft==sumRight){
                    return i;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
//        System.out.println(Integer.parseInt("-1")+1);
        System.out.println(findTreasure2("2,5,-1,8,6"));
    }
}
