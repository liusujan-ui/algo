package zuochengyun10;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

//(B卷,100分)- 金字塔，BOSS的收入（Java & JS & Python）
public class Class026 {

    public static void calc(int[][] arr){
        HashMap<Integer, Double> map=new HashMap<>();
        HashMap<Integer, HashSet<Integer>> relations=new HashMap<>(); //{dn,up set}
        for (int i = 0; i < arr.length; i++) {
            int dn=arr[i][0];
            int up=arr[i][1];
            if (relations.containsKey(dn)) {
                relations.get(dn).add(up);
                continue;
            }
            HashSet<Integer> set=new HashSet<>();
            set.add(up);
            relations.put(dn, set);
        }

        for(int i=0;i<arr.length;i++){
            int dn=arr[i][0];
            int salary=arr[i][2];
            map.put(dn,map.getOrDefault(dn,0.0)+salary);
        }

        for (Integer dn : relations.keySet()) {

        }


    }
    public static void main(String[] args) {

    }
}

