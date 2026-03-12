package com.bookzone.bookzone_api.model;

public class Book {
  // The variables of the class book
  private int id;
  private String title;
  private String author;
  private double price;
  private String Currency;

  //The constructor of the class book

  public Book(int id, String title, String author, double price, String Currency){
    this.id = id;
    this.title = title;
    this.author = author;
    this.price = price;
    this.Currency = Currency;
  }

  //Creating getter and setters for my book variables

  //getter and setter for id
  public int getId(){return id;}
  public void setId(int id){this.id = id;}

  //getter and setter for title
  //this standard of writing the getter and Setter like getTitle is important because it is used by spring to convert the book object to JSON when we return it in our controller
  //And also when we receive a JSON object from the client and want to convert it to a book object, spring will look for the setter method with the name setTitle to set the title variable of the book object
  //FINALLY this is the camolCase standard for writing getter and setter in Java, the first letter of the variable is capitalized and prefixed with get for getter and set for setter
  public String getTitle(){return title;}
  public void setTitle(String title){this.title = title;}

  //getter and setter for author
  public String getAuthor(){
    return author;
  }
  public void setAuthor(String author){this.author = author;}


  //getter and setter for price
  public double getPrice(){return price;}
  public void setPrice(double price)
  {
    this.price = price;
  }

  //getter and setter for currency
  public String getCurrency(){return Currency;}
  public void setCurrency(String Currency){this.Currency = Currency;}

}

