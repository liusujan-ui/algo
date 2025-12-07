package zuochengyun11.three;

import java.util.*;

/**
 * @author 观自在
 * @date 2025-11-09 20:58
 */
public class test2 {

//    33445677
    /*
    (2+2)*2
    (3+3+3)*2
    (3+4+5+6+7)*2
    (4+4+4+4)*3
     */
    static HashMap<Integer,Integer> map=new HashMap<>();
    public static void calc(String s){
        Arrays.stream(s.split("")).map(x -> {
            if (x.equals("0")) {
                return 10;
            }
            if (x.equals("J")) {
                return 11;
            }
            if (x.equals("Q")) {
                return 12;
            }
            if (x.equals("K")) {
                return 13;
            } else {
                return Integer.parseInt(x);
            }
        }).sorted().forEach(x->map.put(x,map.getOrDefault(x,0)+1));
    }

    public static int calc1(){
        int sum=0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if(entry.getValue()==1){
                sum+=entry.getKey();
            }
            if(entry.getValue()==2||entry.getValue()==3){
                sum+=entry.getKey()*entry.getValue()*2;
            }
            if(entry.getValue()==4){
                sum+=entry.getKey()*entry.getKey();
            }
        }
        return sum;
    }

    public static void solve(){

        //没有顺子的出牌方法
        int sum=calc1();

//      有顺子的出牌方法

        Object[] array = map.keySet().toArray();
        ArrayList<String> list=new ArrayList<>();
        int length=0;
        int temp=0;
        boolean flag=false;
        StringBuffer sb=new StringBuffer();
        for(int i=0;i<array.length;i++){
            int temp1=Integer.parseInt(array[temp]+"");
            int temp2=Integer.parseInt(array[i]+"");
            if(temp1+1==temp2){
                temp=i;

                if(!flag){
                    sb.append(temp1).append(" ").append(temp2);
                    length+=2;
                    flag=true;
                }
                else{
                    sb.append(temp2).append(" ");
                    length++;
                }

            }else {
                flag=false;
                if(length>=5){
                    list.add(sb.toString().trim());
                }
                length=0;
            }
        }
        int sum1=0;
        for (int i = 0; i < list.size(); i++) {
            int[] split = Arrays.stream(list.get(i).split(" ")).mapToInt(Integer::parseInt).toArray();
            for (int i1 : split) {
                sum1+=i1;
                map.put(i1,map.getOrDefault(i1,0)-1);
            }
            sum1*=2;
        }
        sum1+=calc1();

        System.out.println(Math.max(sum,sum1));
    }



    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s = sc.nextLine();
        calc("33445677");
        solve();
//        System.out.println(map);
        /*
    (2+2)*2
    (3+3+3)*2
    (3+4+5+6+7)*2
    (4+4+4+4)*3
     */
    }
}
