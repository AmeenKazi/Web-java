package com.sunbeam.dmc;

public class Book {
    private int id;
    private String name, author, subject;
    private double price;

    public Book() {}
    public Book(int id, String name, String author, String subject, double price) {
        this.id = id; this.name = name; this.author = author; this.subject = subject; this.price = price;
    }
    
    public int getId() { return id; }
    public String getName() { return name; }
    public String getAuthor() { return author; }
    public String getSubject() { return subject; }
    public double getPrice() { return price; }
    
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAuthor(String author) { this.author = author; }
    public void setSubject(String subject) { this.subject = subject; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return "Book [id=" + id + ", name=" + name + ", author=" + author + ", price=" + price + "]";
    }
}
