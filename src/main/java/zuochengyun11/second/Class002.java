package zuochengyun11.second;

import java.util.ArrayList;

//(B卷,100分)- 找终点（Java & JS & Python）  经典题
public class Class002 {

    /**
     * 主要计算函数，用于找出从数组不同起始位置出发到达终点的最小步数
     * @param arr   输入的整数数组，表示每个位置可以跳跃的步数
     * @return      返回能够到达终点的最小步数，若无法到达则返回-1
     */
    public static int getResult(Integer[] arr) {
        // 创建结果列表，用于存储所有可能路径的步数
        ArrayList<Integer> res = new ArrayList<>();

        // 从索引1开始遍历到数组长度的一半，作为起始点
        for (int i = 1; i < arr.length / 2; i++) {
            // 调用loop方法计算从位置i出发到达终点所需的步数
            res.add(loop(arr, i, 2));
        }

        // 筛选出所有大于0的步数（即能到达终点的路径），然后找出其中最小值
        // 如果没有找到有效路径，则返回-1
        return res.stream().filter(ele -> ele > 0).min((a, b) -> a - b).orElse(-1);
    }

    /**
     * 递归函数，用于计算从指定位置出发到达终点所需的步数
     * @param arr   输入的整数数组
     * @param i     当前所在的位置索引
     * @param count 当前已走的步数
     * @return      到达终点所需的总步数，若无法到达则返回-1
     */
    public static int loop(Integer[] arr, int i, int count) {
        // 计算下一步可以到达的位置
        int j = i + arr[i];

        // 如果下一步正好是终点（最后一个元素位置）
        if (j == arr.length - 1) {
            return count;
        }
        // 如果下一步还在数组范围内
        else if (j < arr.length - 1) {
            count++; // 步数加1
            // 递归调用，继续计算从新位置出发的步数
            return loop(arr, j, count);
        }
        // 如果下一步超出了数组范围
        else {
            return -1; // 表示无法到达终点
        }
    }

    public static void main(String[] args) {
        // 测试用例：输入数组{7, 5, 9, 4, 2, 6, 8, 3, 5, 4, 3, 9}
        // 输出计算结果
        System.out.println(getResult(new Integer[]{7, 5, 9, 4, 2, 6, 8, 3, 5, 4, 3, 9}));
    }
}
