package zuochengyun10;

//(B卷,100分)- 数列描述（Java & JS & Python）
public class Class046 {


    public static  void calc(int num){
        String[] arr=new String[num+1];
        if(num==0){
            System.out.println(1);
            return;
        }
        arr[0]="1";
        StringBuffer sb=new StringBuffer();
        int k=1;
        while (k<num+1){
            String temp=arr[k-1];
            char key='a';int value=0;
            boolean flag=true;
//            这些逻辑只是 一个 arr[i] 中数值的value
            for (int i = 0; i < temp.length(); i++) {
                if(i==0){
                    key=temp.charAt(i);
                    value++;
                    continue;
                }
                char a=temp.charAt(i);
                if (key==a){
                    value++;
                }else {
                    flag=false;
                    sb.append(value).append(key);
                    key=a;
                    value=1;
                }
            }

            sb.append(value).append(key);
            arr[k]=sb.toString();
            sb.setLength(0);
            k++;
        }
        System.out.println(arr[num]);

    }

    public static void main(String[] args) {
        calc(4);
    }
}
