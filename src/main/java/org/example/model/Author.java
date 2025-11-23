package org.example.model;

import java.util.List;

public class Author {

    private Long id;
    private String name;
    private String country;
    private List<Book> books;

    public Author() {
        this.id = id;
        this.name = name;
        this.country = country;
        this.books = books;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}



