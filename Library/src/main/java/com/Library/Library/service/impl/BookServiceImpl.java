package com.Library.Library.service.impl;

import com.Library.Library.dto.BookDto;
import com.Library.Library.entity.Book;
import com.Library.Library.repository.BookRepository;
import com.Library.Library.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class BookServiceImpl implements BookService {

    private  final BookRepository bookRepository;

    @Override
    public Book createBook(BookDto dto) {
        Book book = new Book();
        book.setName(dto.getName());
        book.setAuthor(dto.getAuthor());
        return this.bookRepository.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return this.bookRepository.findAll();
    }

    @Override
    public Book borrowBook(Long id) {
      Book book = this.bookRepository.findById(id)
              .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
      book.setBorrowed(true);
      return this.bookRepository.save(book);
    }

    @Override
    public void deleteBook(Long id) {
        this.bookRepository.deleteById(id);
    }
}
