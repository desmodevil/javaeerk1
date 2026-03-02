package com.example.paneduardjavaeerk1.Repository;

import com.example.paneduardjavaeerk1.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByEmail(String email);
}