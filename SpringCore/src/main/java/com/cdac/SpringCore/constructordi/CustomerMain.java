package com.cdac.SpringCore.constructordi;
import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CustomerMain {
	public static void main(String args[])
	{
		ApplicationContext context=new ClassPathXmlApplicationContext("com/cdac/SpringCore/constructordi/ConstConfig.xml");
//		Customer c=context.getBean(Customer.class);
//		System.out.println(c);
		Customer c1=(Customer)context.getBean("c3");
		System.out.println(c1);
		
	}

}
