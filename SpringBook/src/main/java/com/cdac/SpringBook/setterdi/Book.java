package com.cdac.SpringBook.setterdi;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component("a1")
public class Book {

    private String bookId;
    private String bookName;
    private String authorName;

    @Value("B102")
    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    @Value("Harry Potter")
    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    @Value("J.K Rowling")
    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    @PostConstruct
    public void init() {
        System.out.println("Initialization Time: " + LocalDateTime.now());
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Destruction Time: " + LocalDateTime.now());
    }

    @Override
    public String toString() {
        return "Book Details:\n"
                + "Book ID: " + bookId + "\n"
                + "Book Name: " + bookName + "\n"
                + "Author Name: " + authorName;
    }
}