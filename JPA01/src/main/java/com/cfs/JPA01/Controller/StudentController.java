package com.cfs.JPA01.Controller;

import com.cfs.JPA01.Entity.Students;
import com.cfs.JPA01.Repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentRepo studentRepo;

    @GetMapping
    public ResponseEntity<List<Students>> getAllStudents() {
        return new ResponseEntity<>(studentRepo.findAll(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Students> addStudent(@RequestBody Students students) {
        return new ResponseEntity<>(studentRepo.save(students), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Students> updateStudent(@PathVariable Integer id, @RequestBody Students students) {
        Students s = studentRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
        s.setFirstName(students.getFirstName());
        s.setLastName(students.getLastName());
        return new ResponseEntity<>(studentRepo.save(s), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Students> updateStudents(
            @PathVariable Integer id,
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName) {
        Students students1 = studentRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

        if (firstName != null) {
            students1.setFirstName(firstName);
        }
        if (lastName != null) {
            students1.setLastName(lastName);
        }
        return new ResponseEntity<>(studentRepo.save(students1), HttpStatus.OK);
    }

}
