package org.example.algo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;

@SpringBootTest
class AlgoApplicationTests {
    @Autowired
    private loopExer loopExer;

    private int i=0;

    public void incr() {
        i++;
    }

    @Test
    public void test3(){
        incr();
        System.out.println(i);
    }

    @Test
    void test12(){
        loopExer.loop1();
    }

    @Test
    void contextLoads() {
        ArrayList<Integer> objects = new ArrayList<>();
        objects.add(1);
        objects.add(2);
        objects.add(3);
        objects.add(4);
        objects.add(5);

        objects.stream().filter(x->x>3).forEach(System.out::println);
    }

    @Test
    public void test() throws InterruptedException {
        do{
            System.out.println("Hello World");
            Thread.sleep(1000);
        }while(true);
    }


    @Test
    public void test2(int... a) throws InterruptedException {

        for (int i : a) {
            System.out.println(i);
        }
    }



}
