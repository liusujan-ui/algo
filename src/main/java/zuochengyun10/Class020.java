package zuochengyun10;

//(B卷,100分)- 构成正方形的数量（Java & JS & Python）
public class Class020 {

    public static boolean getResult(int[][] arr){
        int a= (int) Math.pow(arr[0][0]-arr[1][0],2)+(int) Math.pow(arr[0][1]-arr[1][1],2);
        int b= (int) Math.pow(arr[0][0]-arr[2][0],2)+(int) Math.pow(arr[0][1]-arr[2][1],2);
        int c= (int) Math.pow(arr[1][0]-arr[2][0],2)+(int) Math.pow(arr[1][1]-arr[2][1],2);
        int max=Math.max(Math.max(a,b),c);
        if(a==max){
                return a==b+c;
        }
        if(b==max){
                return b==c+a;
        }
        return c == a + b;
    }
    public static boolean square(int[][] arr){  // 4 个点
        int[] a=arr[0];
        int[] b=arr[1];
        int[] c=arr[2];
        int[] d=arr[3];
        int[] vector1={a[0]-d[0],a[1]-d[1]};
        int[] vector2={b[2]-c[2],b[3]-c[3]};
        int v1v2=vector1[0]*vector2[0]+vector1[1]*vector2[1];
        if (v1v2==0){
            if (a[0]+d[0]==b[0]+c[0]&&a[1]+d[1]==b[1]+c[1]){
                return true;
            }
        }
        if (vector1[0]==vector2[0]&&vector1[1]==vector2[1]){
            if (a[0]+c[0]==b[0]+d[0]&&a[1]+c[1]==b[1]+d[1]){
                return true;
            }
        }
        if (vector1[0]==-vector2[0]&&vector1[1]==-vector2[1]){
            return a[0] + b[0] == c[0] + d[0] && a[1] + b[1] == c[1] + d[1];
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] arr={{0,0},{1,2},{3,1},{2,-1}};
        int cnt=0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                for (int k = j+1; k < arr.length; k++) {
                    for (int l = k+1; l < arr.length; l++) {
                        boolean flag=getResult(new int[][]{arr[i], arr[j], arr[k],arr[l]});
                        if(flag){
                            cnt++;
                        }
                    }
                }
            }

        }
        System.out.println(cnt);
    }
}
