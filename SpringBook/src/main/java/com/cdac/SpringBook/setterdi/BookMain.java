package com.cdac.SpringBook.setterdi;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BookMain {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(
                        "com.cdac.SpringBook.setterdi"
                );

        Book b = (Book) context.getBean("a1");

        System.out.println(b);

        context.close();
    }
}