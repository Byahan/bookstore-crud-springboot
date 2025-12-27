package com.example.bookstore.service;

import com.example.bookstore.dto.*;

import java.util.List;

public interface BookService {
    BookResponse create(BookCreateRequest request);
    List<BookResponse> getAll();
    BookResponse getById(Long id);
    BookResponse update(Long id, BookUpdateRequest request);
    void delete(Long id);
}
