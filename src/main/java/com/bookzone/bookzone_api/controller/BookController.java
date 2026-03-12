package com.bookzone.bookzone_api.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookzone.bookzone_api.model.Book;

// @RestController = This class is a "Catalog Desk"
// It receives HTTP requests and returns data (JSON)
@RestController

// @RequestMapping = ALL methods in this class start with /api/books
// Like saying: "Everything in this desk is about BOOKS"
@RequestMapping("/api/books")

public class BookController {

    // ─────────────────────────────────────────────
    // METHOD 1: GET ALL BOOKS
    // URL: GET http://localhost:8080/api/books
    // Like asking: "Show me ALL books in the store"

    // ─────────────────────────────────────────────
    List<Book> books = new ArrayList<>();
    @GetMapping
    public List<Book> getAllBooks() {

        // ArrayList = a flexible list that grows automatically
        // List<Book> = "a list that contains Book objects ONLY"
        // .add() = add one book to the list
        // new Book(id, title, author, price, currency)
        books.add(new Book(1, "Clean Code", "Robert C. Martin", 4500, "XAF"));
        books.add(new Book(2, "Spring Boot in Action", "Craig Walls", 5200, "XAF"));
        books.add(new Book(3, "The Pragmatic Programmer", "Andrew Hunt", 4800, "XAF"));

        // Spring Boot converts List<Book> → JSON array automatically!
        return books;
    }

    // ─────────────────────────────────────────────
    // METHOD 2: GET ONE BOOK BY ID  (Day 2)
    // URL: GET http://localhost:8080/api/books/1
    // ─────────────────────────────────────────────
    // @GetMapping("/{id}")
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id)
    {
        for(Book book : books){
          if(book.getId() == id)
          {
            return book;
          }
        }
        return null;
      //return new Book(1,"Clean code", "Robert C.Martin", 4500, " XAF");
    }
    // public Book getBookById(@PathVariable int id) { }






    // ─────────────────────────────────────────────
    // METHOD 3: ADD A NEW BOOK  (Day 2)
    // URL: POST http://localhost:8080/api/books
    // ─────────────────────────────────────────────
    // @PostMapping
    // public Book addBook(@RequestBody Book book) { }

    // ─────────────────────────────────────────────
    // METHOD 4: UPDATE A BOOK  (Day 2)
    // URL: PUT http://localhost:8080/api/books/1
    // ─────────────────────────────────────────────
    // @PutMapping("/{id}")
    // public Book updateBook(@PathVariable int id, @RequestBody Book book) { }

    // ─────────────────────────────────────────────
    // METHOD 5: DELETE A BOOK  (Day 2)
    // URL: DELETE http://localhost:8080/api/books/1
    // ─────────────────────────────────────────────
    // @DeleteMapping("/{id}")
    // public void deleteBook(@PathVariable int id) { }
}