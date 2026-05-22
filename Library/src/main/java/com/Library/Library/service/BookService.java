package com.Library.Library.service;

import com.Library.Library.dto.BookDto;
import com.Library.Library.entity.Book;
import java.util.List;

public interface BookService {

    Book createBook(BookDto dto);
    List<Book> getAllBooks();
    Book borrowBook(Long id);
    void deleteBook(Long id);
}
