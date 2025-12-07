package zuochengyun10;

//(B卷,100分)- 分糖果（Java & JS & Python & C）

/**
 * 用int 接收数据和 arr[0] 接收数据有什么区别
 *
 * 1. 方法 引用int 只会拷贝 int的值。内部修改，而不会影响外部的int值（值传递）
 * 2. 方法 引用arr 传递的是引用，修改的是同一个arr （引用传递）
 */
public class Class016 {


    public static long getResult(long num) {
        int[] ans = {Integer.MAX_VALUE};
        recursive(num, 0, ans);
        return ans[0];
    }

    public static void recursive(long num, int count, int[] ans) {
        if (num == 1) {
            ans[0] = Math.min(ans[0], count);
            return;
        }

        if (num % 2 == 0) {
            recursive(num / 2, count + 1, ans);
        } else {
            recursive(num + 1, count + 1, ans);
            recursive(num - 1, count + 1, ans);
        }
    }


    public static void main(String[] args) {
        System.out.println(getResult(15));
    }
}
