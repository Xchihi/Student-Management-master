package com.info.student.controller;

import com.info.student.model.Book;
import com.info.student.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService service;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody Map<String, Object> requestBody) {
        String bookName = (String) requestBody.get("bookName");

        Long bookId;
        try {
            bookId = ((Number) requestBody.get("id")).longValue();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid or missing 'id' for the book");
        }


        Long studentId;
        try {
            studentId = ((Number) requestBody.get("student_Id")).longValue();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid or missing 'studentId'");
        }

        if (bookName == null || bookName.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing or invalid 'bookName'");
        }

        return service.create(bookId, bookName, studentId);
    }


    @GetMapping("/{id}")
    public Book getById(@PathVariable Long id) {
        return service.getById(id);
    }


    @GetMapping
    public List<Book> listAll() {
        return service.listAll();
    }

    @GetMapping("/by-student/{studentId}")
    public List<Book> listByStudentId(@PathVariable Long studentId) {
        return service.listByStudentId(studentId);
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}