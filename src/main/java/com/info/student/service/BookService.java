package com.info.student.service;

import com.info.student.model.Book;
import java.util.List;

public interface BookService {
    Book create(Long bookId, String bookName, Long studentId);
    Book getById(Long id);
    List<Book> listAll();
    List<Book> listByStudentId(Long studentId);
    void delete(Long id);
}