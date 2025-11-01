package com.info.student.service;

import com.info.student.model.StudentIdCard;
import java.util.List;
import java.util.Optional;

public interface StudentIdCardService {
    StudentIdCard create(String cardNumber, Long studentId);
    StudentIdCard getById(Long id);
    Optional<StudentIdCard> getByCardNumber(String cardNumber);
    List<StudentIdCard> list();
    void delete(Long id);
}