package zuochengyun11.four;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

/**
 * @author 观自在
 * @description (B卷,100分)- 字符串加密（Java & JS & Python & C）
 * @date 2025-11-29 16:19
 */
public class Test3<T> {

    static List<?> a=new ArrayList<>();

    public static void test(String[] args) throws ParseException {
//        a.add(null);
        Date day=new Date();
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        System.out.println(format);
        String s = "2025-01-01 12:00:00";
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date parse = df.parse(s);

        day.setTime(100);

        System.out.println(day.getYear());

        LocalDate localDate = LocalDate.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDate1 = localDate.plusWeeks(1);
//        System.out.println(localDate.format(dateTimeFormatter));
//        System.out.println(localDate1.format(dateTimeFormatter));

    }

    public static void main(String[] args) {
        final int a=3;
        int i = test2(a);
        System.out.println(i);

    }

    public static int test2(int i){
        i++;
        return i;
    }
}

class MyException extends RuntimeException {

}
