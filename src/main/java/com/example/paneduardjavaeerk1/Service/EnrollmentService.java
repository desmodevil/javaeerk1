package com.example.paneduardjavaeerk1.Service;

import com.example.paneduardjavaeerk1.Entity.Enrollment;
import com.example.paneduardjavaeerk1.Exception.BusinessValidationException;
import com.example.paneduardjavaeerk1.Exception.NotFoundException;
import com.example.paneduardjavaeerk1.Repository.EnrollmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EnrollmentService {

    private final StudentService studentService;
    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(StudentService studentService, EnrollmentRepository enrollmentRepository) {
        this.studentService = studentService;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Transactional
    public Enrollment addToStudent(Long studentId, Enrollment enrollment) {
        var student = studentService.get(studentId);

        // business validation (2-й вид)
        if (enrollment.getGrade() != null) {
            throw new BusinessValidationException("grade must be null on create; set it via PUT /enrollments/{id}");
        }

        enrollment.setId(null);
        enrollment.setStudent(student);
        return enrollmentRepository.save(enrollment);
    }

    @Transactional(readOnly = true)
    public List<Enrollment> listByStudent(Long studentId) {
        // проверка что студент существует
        studentService.get(studentId);
        return enrollmentRepository.findByStudentId(studentId);
    }

    @Transactional
    public Enrollment updateGrade(Long enrollmentId, Integer grade) {
        Enrollment e = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new NotFoundException("Enrollment not found: " + enrollmentId));

        if (grade == null) throw new BusinessValidationException("grade is required");
        if (grade < 0 || grade > 100) throw new BusinessValidationException("grade must be between 0 and 100");

        e.setGrade(grade);
        return e;
    }

    @Transactional
    public void delete(Long enrollmentId) {
        if (!enrollmentRepository.existsById(enrollmentId)) {
            throw new NotFoundException("Enrollment not found: " + enrollmentId);
        }
        enrollmentRepository.deleteById(enrollmentId);
    }
}