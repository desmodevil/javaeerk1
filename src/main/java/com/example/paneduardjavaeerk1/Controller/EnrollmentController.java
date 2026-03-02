package com.example.paneduardjavaeerk1.Controller;

import com.example.paneduardjavaeerk1.Entity.Enrollment;
import com.example.paneduardjavaeerk1.Service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping("/students/{studentId}/enrollments")
    @ResponseStatus(HttpStatus.CREATED)
    public Enrollment add(@PathVariable Long studentId, @Valid @RequestBody Enrollment enrollment) {
        return enrollmentService.addToStudent(studentId, enrollment);
    }

    @GetMapping("/students/{studentId}/enrollments")
    public List<Enrollment> list(@PathVariable Long studentId) {
        return enrollmentService.listByStudent(studentId);
    }

    @PutMapping("/enrollments/{enrollmentId}")
    public Enrollment updateGrade(@PathVariable Long enrollmentId, @RequestBody Map<String, Integer> body) {
        return enrollmentService.updateGrade(enrollmentId, body.get("grade"));
    }

    @DeleteMapping("/enrollments/{enrollmentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long enrollmentId) {
        enrollmentService.delete(enrollmentId);
    }
}