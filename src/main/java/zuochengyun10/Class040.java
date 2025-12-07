package zuochengyun10;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Class040 {









    public static void main(String[] args) {
        // 创建一个HashMap来存储键值对
        HashMap<String, Integer> cache = new HashMap<>();

        // 向HashMap中添加数据
        cache.put("a", 1);
        cache.put("b", 2);
        cache.put("c", 2);
        cache.put("d", 4);
        cache.put("e", 7);
        cache.put("f", 7);
        cache.put("g", 6);

        // 对HashMap中的entry进行流式处理：
        // 1. 按照值降序排列（如果值相同，则按键的字典序降序排列）
        // 2. 限制结果为前3个元素
        // 3. 提取每个元素的键
        // 4. 输出这些键

        cache.entrySet().stream().sorted((
                x,y)->
                        Objects.equals(x.getValue(), y.getValue()) ?x.getKey().compareTo(y.getKey()):y.getValue()-x.getValue())
                .limit(3)
                .map(x->x.getKey())
                .forEach(System.out::println);

    }
}


