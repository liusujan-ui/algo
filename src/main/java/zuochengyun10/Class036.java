package zuochengyun10;


import java.util.Arrays;

//(B卷,100分)- 判断一组不等式是否满足约束并输出最大差（Java & JS & Python）
public class Class036 {

    public static void calc(String str){
        String[] split = str.split(";");
        String[] symbols=split[split.length-1].split(",");// >=
        double[] aimV= Arrays.stream(split[split.length-2].split(",")).mapToDouble(Double::parseDouble).toArray();// b1 b2
        int[] variable= Arrays.stream(split[split.length-3].split(",")).mapToInt(Integer::parseInt).toArray(); //x1 x2


        double[] ans=answer(split,variable);

        boolean flag=judge(ans,symbols,aimV); //判断不等式能不能满足需求
        
        double maxGap=calculate(ans,aimV);

        System.out.println(flag+" "+(int)maxGap);
    }

    private static double calculate(double[] ans, double[] aimV) {
        double res=0;
        for(int i=0;i<ans.length;i++){
            res=Math.max(res,ans[i]-aimV[i]);
        }
        return res;
    }

    private static boolean judge(double[] ans, String[] symbols, double[] aimV) {
//        “>”,“>=”,“<”,“<=”,“=”
        boolean flag=true;
        for (int i = 0; i < ans.length; i++) {
            double ans1=ans[i];
            double aim1=aimV[i];
            String symbol1=symbols[i];
            if(ans1==aim1){
                boolean temp=symbol1.contains("=");
                flag=flag&&temp;
            }
            if(ans1>aim1){
                boolean temp=symbol1.contains(">");
                flag=flag&&temp;
            }
            if(ans1<aim1){
                boolean temp=symbol1.contains("<");
                flag=flag&&temp;
            }
            if(!flag){
                return false;
            }
        }
        return flag;
    }

    private static double[] answer(String[] split, int[] variable) {
        double[] answers=new double[split.length-3];
        for(int i=0;i<split.length-3;i++){
            String line=split[i];
            double aim=0;
            double[] lineArr = Arrays.stream(line.split(",")).mapToDouble(Double::parseDouble).toArray();
            for(int j=0;j<lineArr.length;j++){
                aim+=lineArr[j]*variable[j];
            }
            answers[i]=aim;
        }
        return answers;
    }

    public static void main(String[] args) {
        calc("2.3,3,5.6,7,6;11,3,8.6,25,1;0.3,9,5.3,66,7.8;1,3,2,7,5;340,670,80.6;<=,<=,<=");
        calc("2.36,3,6,7.1,6;1,30,8.6,2.5,21;0.3,69,5.3,6.6,7.8;1,13,2,17,5;340,67,300.6;<=,>=,<=");
    }
}
