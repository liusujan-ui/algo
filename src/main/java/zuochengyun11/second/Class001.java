package zuochengyun11.second;


import java.util.Arrays;

//(B卷,100分)- 找车位（Java & JS & Python & C）
//做到，做一题懂一题的地步
public class Class001 {


    public static void calc(String input) {
        int[] array = Arrays.stream(input.split(",")).mapToInt(Integer::parseInt).toArray();
        int maxLength = 0;//最大的那个right-left的长度【保留】
        int maxLeft=0;//最大长度下的left【保留】

        int left=-1;
        for (int i = 0; i < array.length; i++) { //默认停车位大于1
            int temp = array[i];
            if(left==-1&&temp==1){
                left=i;
                maxLeft=i;
            }
            if(left!=-1&&temp==1){
                int temp2 = i-left;
                if(temp2>maxLength){
                    maxLength=temp2;
                    maxLeft=left;
                }
                left=i;
            }

        }
        System.out.println(maxLength/2);
        System.out.println(maxLeft);
    }
    public static void main(String[] args) {
        calc("1,0,0,0,0,1,0,0,1,0,1");
    }

}
