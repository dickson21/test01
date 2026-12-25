package com.example.hello;

//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.junit.jupiter.api.Test;
import org.junit.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;




//@RunWith(SpringRunner.class)
//@RunWith(JUnit4.class)
//@SpringBootTest(classes=Hello1Application.class)
public class AppTest01 {
    @Test
	public void contextLoads() {System.out.println("AppTest01:contextLoads()");}
    @Test
	public void test01() {System.out.println("AppTest01:test01(): ...");}

}
