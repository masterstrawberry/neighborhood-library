package com.pluralsight;

public class Book {
    int id;
    String isbn;
    String title;
    Boolean isCheckout;
    String checkedOutTo;

    public Book(int id, String isbn, String title, Boolean isCheckout, String checkedOutTo) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.isCheckout = isCheckout;
        this.checkedOutTo = checkedOutTo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Boolean getCheckout() {
        return isCheckout;
    }

    public String getCheckedOutTo() {
        return checkedOutTo;
    }

    public void checkOut(String name){
        this.isCheckout = true;
        this.checkedOutTo = name;
    }

    public void checkIn(){
        this.isCheckout = false;
        this.checkedOutTo = "";
    }

    @Override
    public String toString() {
        return String.format(
                "Book [ID: %d | ISBN: %s | Title: %-25s | Checked Out: %-5b | To: %s]",
                id, isbn, title, isCheckout, checkedOutTo
        );
    }

}
