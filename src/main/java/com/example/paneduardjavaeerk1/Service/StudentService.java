package com.example.paneduardjavaeerk1.Service;

import com.example.paneduardjavaeerk1.Entity.Student;
import com.example.paneduardjavaeerk1.Exception.BusinessValidationException;
import com.example.paneduardjavaeerk1.Exception.ConflictException;
import com.example.paneduardjavaeerk1.Exception.NotFoundException;
import com.example.paneduardjavaeerk1.Repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional
    public Student create(Student s) {
        if (studentRepository.existsByEmail(s.getEmail())) {
            throw new ConflictException("Email already exists: " + s.getEmail());
        }
        validateAge16Plus(s.getBirthDate()); // business validation (2-й вид)
        return studentRepository.save(s);
    }

    @Transactional(readOnly = true)
    public Student get(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<Student> list() {
        return studentRepository.findAll();
    }

    @Transactional
    public Student update(Long id, Student patch) {
        Student s = get(id);

        if (!s.getEmail().equals(patch.getEmail()) && studentRepository.existsByEmail(patch.getEmail())) {
            throw new ConflictException("Email already exists: " + patch.getEmail());
        }
        validateAge16Plus(patch.getBirthDate());

        s.setFirstName(patch.getFirstName());
        s.setLastName(patch.getLastName());
        s.setEmail(patch.getEmail());
        s.setBirthDate(patch.getBirthDate());

        return s;
    }

    @Transactional
    public void delete(Long id) {
        if (!studentRepository.existsById(id)) throw new NotFoundException("Student not found: " + id);
        studentRepository.deleteById(id);
    }

    private void validateAge16Plus(LocalDate birthDate) {
        if (birthDate == null) throw new BusinessValidationException("birthDate is required");
        int age = Period.between(birthDate, LocalDate.now()).getYears();
        if (age < 16) throw new BusinessValidationException("Student must be at least 16 years old");
    }
}