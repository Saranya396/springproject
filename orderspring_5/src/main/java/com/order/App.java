package com.order;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;// got through p0m.xml



public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext ctx =new ClassPathXmlApplicationContext("applicationContext.xml");
		
		Order o1=(Order)ctx.getBean("order1");
		System.out.println(o1);


	}

}
