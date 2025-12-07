package zuochengyun11.first;


import java.util.HashSet;

//(B卷,100分)- 需要打开多少监控器（Java & JS & Python & C）
public class Class009 {

    static HashSet<String> set=new HashSet<>();

    public static void calc(int[][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                int temp=arr[i][j];
                if(temp==1){
                    solve(i,j);
                }
            }
        }
    }
    public static void solve(int i,int j){
        if(i-1>=0){
            set.add(i-1+" : "+j);
        }
        set.add(i+" : "+j);
        set.add(i+" : "+(j+1));
        set.add((i+1)+" : "+j);
        if(j-1>=0){
            set.add(i+" : "+(j-1));
        }
    }


    public static void main(String[] args) {
        calc(new int[][]{{0,0,0},{0,1,0},{0,0,0}});
        System.out.println(set.size());
        set.stream().forEach(System.out::println);
    }
}
