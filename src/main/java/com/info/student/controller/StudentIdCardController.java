package com.info.student.controller;

import com.info.student.model.StudentIdCard;
import com.info.student.service.StudentIdCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/student-id-cards")
@RequiredArgsConstructor
public class StudentIdCardController {

    private final StudentIdCardService service;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentIdCard create(@RequestBody Map<String, Object> requestBody) {
        String cardNumber = (String) requestBody.get("cardNumber");

        Long studentId;
        try {
            studentId = ((Number) requestBody.get("student_Id")).longValue();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid or missing 'studentId'");
        }

        if (cardNumber == null || cardNumber.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing or invalid 'cardNumber'");
        }

        return service.create(cardNumber, studentId);
    }


    @GetMapping("/{id}")
    public StudentIdCard getById(@PathVariable Long id) {
        return service.getById(id);
    }


    @GetMapping
    public List<StudentIdCard> list() {
        return service.list();
    }


    @GetMapping("/by-card-number")
    public Optional<StudentIdCard> getByCardNumber(@RequestParam String cardNumber) {
        return service.getByCardNumber(cardNumber);
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}