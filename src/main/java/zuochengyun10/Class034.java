package zuochengyun10;


import java.util.Arrays;
import java.util.HashMap;

//(B卷,100分)- 模拟消息队列（Java & JS & Python）
public class Class034 {

    public static void calc(String str,String str1){
        // 发布者 发送时间-消息内容
        int[] publisher = Arrays.stream(str.split(" ")).mapToInt(Integer::parseInt).toArray();
//         消费者 订阅时间-取消订阅时间
        int[] consumer = Arrays.stream(str1.split(" ")).mapToInt(Integer::parseInt).toArray();
//        消费的结果
        HashMap<Integer,StringBuffer> consumerRes = new HashMap<>();
        for (int i = 0; i < consumer.length/2; i++) {
            consumerRes.put(i,new StringBuffer());
        }

        for (int i = 0; i < publisher.length/2; i++) {
            int pTime = publisher[i*2];
            int pContent=publisher[i*2+1];
            int consumerIndex=0;  //被哪个消费者消费了
            boolean flag=true;
            for (int j = 0; j < consumer.length/2; j++) {
                int startTime=consumer[2*j];
                int endTime=consumer[2*j+1];
                if(startTime<pTime&&endTime>pTime&&flag){
                    consumerIndex=j;
                    consumerRes.put(consumerIndex,consumerRes.get(consumerIndex).append(pContent).append(" "));
                    flag=false;
                }
                if (startTime==pTime){
                    if(!flag){
                        consumerRes.get(consumerIndex).delete(consumerRes.get(consumerIndex).length()- String.valueOf(pContent).length()-1,consumerRes.get(consumerIndex).length());
                        consumerRes.get(j).append(pContent).append(" ");
                    }else{
                        consumerRes.get(j).append(pContent).append(" ");
                    }
                }
            }
        }
        for (int i = 0; i < consumer.length/2; i++) {
            StringBuffer stringBuffer = consumerRes.get(i);
            if(stringBuffer==null){
                System.out.println(-1);
            }else {
                System.out.println(stringBuffer.toString().trim());
            }
        }

    }

    public static void main(String[] args) {
        calc("5 64 11 64 9 97","9 11 4 9");
    }
}
