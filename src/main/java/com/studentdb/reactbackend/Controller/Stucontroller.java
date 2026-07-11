package com.studentdb.reactbackend.Controller;

import com.studentdb.reactbackend.Entity.studentinfo;
import com.studentdb.reactbackend.Service.Stuservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*") // <-- Fixes cross origin request blocks
@RequestMapping("/students")
public class Stucontroller
{
    @Autowired
    Stuservice service;

    @GetMapping
    public List<studentinfo> getStudent() {
        return service.getAllStudent();
    }

    @PostMapping
    public studentinfo addStudent(@RequestBody studentinfo student) {
        return service.saveStudent(student);
    }

    @PutMapping("/{ID}")
    public studentinfo updateStudent(@PathVariable int ID, @RequestBody studentinfo student) {
        // Explicitly enforce that the ID passed in the path belongs to the body object
        student.setID(ID);
        return service.updateStudent(student);
    }

    @DeleteMapping("/{ID}")
    public void deleteStudent(@PathVariable int ID) {
        service.deleteStudent(ID);
    }
}