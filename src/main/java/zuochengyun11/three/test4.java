package zuochengyun11.three;

import lombok.Builder;
import lombok.Data;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;

/**
 * @author 观自在
 * @date 2025-11-23 12:06
 */


public class test4<T extends Animal,A> {


    public static void main(String[] args) throws Exception {
        Animal mao = Animal.builder().name("毛").build();
//        System.out.println(mao);

        Animal dog=Dog.builder().name("狗").build();
//        System.out.println(dog);

        test4<Animal, Object> test4 = new test4<>();
        Animal data2 = test4.getData2(dog, mao);
//        System.out.println(data2.getName());


//        使用？通配符，主要是对于集合中想加入变量的情况
        ArrayList<? super Animal> animals = new ArrayList<>();
        animals.add(dog);
//        System.out.println(animals);

//        compare();

//        timeTest();
        reflectTest();
    }

    public static void reflectTest() throws ClassNotFoundException {
        Class<?> aspectTest = Class.forName("org.example.algo.AspectTest");
        Method[] methods = aspectTest.getMethods();
        for (Method method : methods) {
            method.setAccessible(true);
            if (method.getName().equals("before")) {
                Annotation[] annotations = method.getAnnotations();
                for (Annotation annotation : annotations) {
                    System.out.println(annotation);
                }
            }
        }

        Annotation[] annotations = aspectTest.getAnnotations();

    }

    public static void timeTest() throws ParseException {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date data = simpleDateFormat.parse("2025-01-01");
        LocalDate parse = LocalDate.parse("2025-01-01");
        LocalDate localDate = parse.plusDays(1);
        System.out.println(localDate);
        System.out.println(data.getTime());

        System.out.println(LocalTime.of(12,12));
    }

    public static void compare(){
        String i = new String("1");
        String j = new String("1");

        System.out.println(i == j);
        System.out.println(i.equals(j));
    }


    public T getData2(T arg, A arg2) {
        T data = arg;
        A fata = arg2;
        return data;
    }

}



@Data
@Builder
class Animal{
    private String name;

}

class Dog extends Animal{
    private String name;

    Dog(String name) {
        super(name);
    }
}

