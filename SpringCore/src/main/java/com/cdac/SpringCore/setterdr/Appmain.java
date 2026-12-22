package com.cdac.SpringCore.setterdr;

import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Appmain {

	public static void main(String[] args) {
		ApplicationContext context=new ClassPathXmlApplicationContext("com/cdac/SpringCore/setterdr/config.xml");
		User u=(User)context.getBean("u1");
		System.out.println(u);
		User u1=(User)context.getBean("u2");
		System.out.println(u1);

	}

}
