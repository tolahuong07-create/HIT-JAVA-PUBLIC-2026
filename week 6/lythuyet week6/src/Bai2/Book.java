package Bai2;

public class Book extends Product{
    private String author;
    private String pages;

    public Book(String name, double price, String author, String pages) {
        super(name, price);
        this.author = author;
        this.pages = pages;
    }
    @Override

}
