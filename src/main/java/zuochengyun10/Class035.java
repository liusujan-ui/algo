package zuochengyun10;


import java.util.Arrays;
import java.util.HashMap;

//(B卷,100分)- 内存资源分配（Java & JS & Python & C）
public class Class035 {


    public static void calc(String str,String str1){
        String[] split = str.split(",");
        StringBuffer sb = new StringBuffer(); // 存储返回值的结果
        HashMap<Integer,Integer> map = new HashMap<>();
        int[] arr = new int[split.length];
        for(int i=0;i<split.length;i++){
            String[] split1 = split[i].split(":");
            int key = Integer.parseInt(split1[0]);
            int value = Integer.parseInt(split1[1]);
            arr[i] = key;
            map.put(key,value);
        }
        Arrays.sort(arr);

        int[] array = Arrays.stream(str1.split(",")).mapToInt(Integer::parseInt).toArray();

        for(int i=0;i<array.length;i++){
            int oKey=-1;
            int need=array[i]; //需要的内存大小
            for(int j=0;j<arr.length;j++){
                oKey=arr[j];
                if(oKey>=need){
                    map.put(oKey,map.get(oKey)-1);
                    if(map.get(arr[j])==0){
                        arr[j]=-1;
                        break;
                    }
                    break;
                }
            }
            if(oKey==-1){
                sb.append(false).append(",");
            }else{
                sb.append(true).append(",");
            }
        }

        System.out.println(sb.toString().replaceAll(",$",""));
    }
    public static void main(String[] args) {
        calc("64:2,128:1,32:4,1:128","50,36,64,128,127");
    }
}
