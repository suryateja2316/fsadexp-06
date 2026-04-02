package com.example.librarymvc.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.librarymvc.model.Book;

@RestController
public class LibraryController {

    List<Book> books = new ArrayList<>();

    // 1 Welcome
    @GetMapping("/welcome")
    public String welcome(){
        return "Welcome to KLU Library System";
    }

    // 2 Count
    @GetMapping("/count")
    public int count(){
        return 1;
    }

    // 3 Price
    @GetMapping("/price")
    public double price(){
        return 500.00;
    }

    // 4 Books list
    @GetMapping("/books")
    public List<String> books(){
        return Arrays.asList("KLU FSAD BOOK");
    }

    // 5 Book by id
    @GetMapping("/books/{id}")
    public String bookById(@PathVariable int id){
        return "Book ID: " + id + " Title: KLU FSAD BOOK Author: surya";
    }

    // 6 Search
    @GetMapping("/search")
    public String search(@RequestParam String title){
        return "Searching book: " + title;
    }

    // 7 Author
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name){
        return "Author name: " + name;
    }

    // 8 Add book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book){
        books.add(book);
        return "Book added successfully";
    }

    // 9 View books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks(){
        return books;
    }
}