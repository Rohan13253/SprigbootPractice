package com.Library.Library.controller;

import com.Library.Library.dto.BookDto;
import com.Library.Library.entity.Book;
import com.Library.Library.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/books")
public class BookController {

    private  final BookService bookService;

    @PostMapping
    public ResponseEntity<Book> createBook (@RequestBody BookDto dto)
    {
        Book createdbook = bookService.createBook(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdbook);
    }

    @GetMapping
    public  ResponseEntity<List<Book>> getAllBooks()
    {
        List<Book> allBooks = bookService.getAllBooks();
        return ResponseEntity.ok(allBooks);
    }

    @PutMapping("/{id}/borrow")
    public ResponseEntity<Book> borrowBook(@PathVariable Long id)
    {
        Book book = this.bookService.borrowBook(id);
        return ResponseEntity.ok(book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id)
    {
        this.bookService.deleteBook(id);
        return ResponseEntity.noContent().build();

    }

}
