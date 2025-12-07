package zuochengyun10;

import java.util.Arrays;

/**
 * 当你感觉你没有进步的时候，回忆一下在之前很远的年时候，你是不是编程什么的都不会。
 * 那现在不是在进步吗？你所经历的每一艰难的步伐都是算数的。
 */

//(B卷,100分)- 篮球比赛（Java & JS & Python & C）
public class Class029 {

    public static void calc(String str){

        int[] split = Arrays.stream(str.split(" ")).mapToInt(Integer::parseInt).toArray();
        Arrays.sort(split);
        boolean flag=false;
        StringBuffer left=new StringBuffer();
        int leftV=0;
        StringBuffer right=new StringBuffer();
        int rightV=0;
        int[] arr=new int[4];
        for(int i=0;i<4;i++){
            arr[i]=split[i]+split[9-i];
        }
        int cnt=0;
        while(true){
            cnt++;
            if(cnt==5){
                break;
            }
            int curMax=-1;
            int curIndex=0;
            for(int i=0;i<4;i++){
                if(arr[i]>curMax){
                    curMax=arr[i];
                    curIndex=i;
                    arr[i]=-1;
                }
            }
            if(!flag){
                left.append(split[curIndex]).append(" ").append(split[9-curIndex]).append(" ");
                leftV+=split[curIndex]+split[9-curIndex];
                flag=true;
                continue;
            }
            right.append(split[curIndex]).append(" ").append(split[9-curIndex]).append(" ");
            rightV+=split[curIndex]+split[9-curIndex];
            flag=false;
        }
        int tMax= Math.max(split[4], split[5]);
        int tMin= Math.min(split[5], split[4]);
        if(!flag){
            left.append(tMax).append(" ");
            leftV+=tMax;
            right.append(tMin).append(" ");
            rightV+=tMin;
        }else {
            left.append(tMin).append(" ");
            leftV+=tMin;
            right.append(tMax).append(" ");
            rightV+=tMax;
        }

        System.out.println(left.toString().trim());
        System.out.println(right.toString().trim());
        System.out.println(leftV);
        System.out.println(rightV);
    }

    public static void main(String[] args) {
        calc("10 9 8 7 6 5 4 3 2 1");
    }
}
