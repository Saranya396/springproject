package com.bank;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext ctx =new ClassPathXmlApplicationContext("applicationContext.xml");

		Customer c1=(Customer)ctx.getBean("cust1");
		System.out.println(c1);
		Customer c2=(Customer)ctx.getBean("cust2");
		System.out.println(c2);
	}

}
