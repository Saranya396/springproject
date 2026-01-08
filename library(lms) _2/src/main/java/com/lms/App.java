package com.lms;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;// got through p0m.xml



public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext ctx =new ClassPathXmlApplicationContext("applicationContext.xml");
		
		Member m1=(Member)ctx.getBean("member1");
		System.out.println(m1);
		Member m2=(Member)ctx.getBean("member2");
		System.out.println(m2);

	}

}
