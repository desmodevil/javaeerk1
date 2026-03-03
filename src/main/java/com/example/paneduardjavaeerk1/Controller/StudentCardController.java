package com.example.paneduardjavaeerk1.Controller;

import com.example.paneduardjavaeerk1.Entity.StudentCard;
import com.example.paneduardjavaeerk1.Service.StudentCardService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students/{studentId}/card")
public class StudentCardController {

    private final StudentCardService cardService;

    public StudentCardController(StudentCardService cardService) {
        this.cardService = cardService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentCard create(@PathVariable Long studentId, @Valid @RequestBody StudentCard card) {
        return cardService.createForStudent(studentId, card);
    }

    @GetMapping
    public StudentCard get(@PathVariable Long studentId) {
        return cardService.getByStudent(studentId);
    }

    @PutMapping
    public StudentCard update(@PathVariable Long studentId, @Valid @RequestBody StudentCard patch) {
        return cardService.updateByStudent(studentId, patch);
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long studentId) {
        cardService.deleteByStudent(studentId);
    }
}