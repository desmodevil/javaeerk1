package com.example.paneduardjavaeerk1.Service;

import com.example.paneduardjavaeerk1.Entity.Student;
import com.example.paneduardjavaeerk1.Entity.StudentCard;
import com.example.paneduardjavaeerk1.Exception.BusinessValidationException;
import com.example.paneduardjavaeerk1.Exception.ConflictException;
import com.example.paneduardjavaeerk1.Exception.NotFoundException;
import com.example.paneduardjavaeerk1.Repository.StudentCardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentCardService {

    private final StudentService studentService;
    private final StudentCardRepository cardRepository;

    public StudentCardService(StudentService studentService, StudentCardRepository cardRepository) {
        this.studentService = studentService;
        this.cardRepository = cardRepository;
    }

    @Transactional
    public StudentCard createForStudent(Long studentId, StudentCard card) {
        Student s = studentService.get(studentId);

        if (s.getStudentCard() != null) {
            throw new ConflictException("Student already has a card");
        }
        if (cardRepository.existsByCardNumber(card.getCardNumber())) {
            throw new ConflictException("Card number already exists: " + card.getCardNumber());
        }

        validateCardDates(card); // business validation (2-й вид)

        s.attachCard(card); // cascade persist через Student
        return card;
    }

    @Transactional(readOnly = true)
    public StudentCard getByStudent(Long studentId) {
        Student s = studentService.get(studentId);
        if (s.getStudentCard() == null) {
            throw new NotFoundException("Student card not found for student: " + studentId);
        }
        return s.getStudentCard();
    }

    @Transactional
    public StudentCard updateByStudent(Long studentId, StudentCard patch) {
        Student s = studentService.get(studentId);
        StudentCard card = s.getStudentCard();
        if (card == null) {
            throw new NotFoundException("Student card not found for student: " + studentId);
        }

        if (!card.getCardNumber().equals(patch.getCardNumber())
                && cardRepository.existsByCardNumber(patch.getCardNumber())) {
            throw new ConflictException("Card number already exists: " + patch.getCardNumber());
        }

        validateCardDates(patch);

        card.setCardNumber(patch.getCardNumber());
        card.setIssueDate(patch.getIssueDate());
        card.setExpiryDate(patch.getExpiryDate());
        return card;
    }

    @Transactional
    public void deleteByStudent(Long studentId) {
        Student s = studentService.get(studentId);
        if (s.getStudentCard() == null) {
            throw new NotFoundException("Student card not found for student: " + studentId);
        }
        s.setStudentCard(null); // orphanRemoval=true
    }

    private void validateCardDates(StudentCard card) {
        if (card.getIssueDate() == null || card.getExpiryDate() == null) {
            throw new BusinessValidationException("issueDate and expiryDate are required");
        }
        if (!card.getExpiryDate().isAfter(card.getIssueDate())) {
            throw new BusinessValidationException("expiryDate must be after issueDate");
        }
    }
}