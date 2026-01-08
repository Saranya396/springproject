package com.course;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {

        ApplicationContext ctx =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        StudentCourses s1 = (StudentCourses)ctx.getBean("sc1", StudentCourses.class);
        System.out.println(s1);
        StudentCourses s2 = (StudentCourses)ctx.getBean("sc2", StudentCourses.class);
        System.out.println(s2);
    }
}
