package com.info.student.service.Impl;

import com.info.student.model.Book;
import com.info.student.model.Student;
import com.info.student.repository.BookRepository;
import com.info.student.service.BookService;
import com.info.student.service.StudentService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepo;
    private final StudentService studentService;

    @Override
    @Transactional
    public Book create(Long bookId, String bookName, Long studentId) {
        if (bookRepo.existsById(bookId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Book ID already exists: " + bookId);
        }

        Student student = studentService.getById(studentId);

        Book book = new Book();
        book.setId(bookId);

        book.setBookName(bookName);
        book.setBookDate(LocalDateTime.now());
        book.setStudent(student);

        return bookRepo.save(book);
    }

    @Override
    public Book getById(Long id) {
        return bookRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));
    }

    @Override
    public List<Book> listAll() {
        return bookRepo.findAll();
    }

    @Override
    public List<Book> listByStudentId(Long studentId) {

        Student student = studentService.getById(studentId);

        return bookRepo.findByStudentId(student.getId());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Book book = getById(id);
        bookRepo.delete(book);
    }
}