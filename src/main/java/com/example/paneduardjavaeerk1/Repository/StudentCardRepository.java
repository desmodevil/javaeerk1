package com.example.paneduardjavaeerk1.Repository;

import com.example.paneduardjavaeerk1.Entity.StudentCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentCardRepository extends JpaRepository<StudentCard, Long> {
    boolean existsByCardNumber(String cardNumber);
}