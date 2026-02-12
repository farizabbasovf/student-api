package com.example.msstudentapi.controller;

import com.example.msstudentapi.Student;
import com.example.msstudentapi.database.StudentDatabase;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @GetMapping
    public List<Student> getAllStudents() {
        return StudentDatabase.students;

    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        for (Student student : StudentDatabase.students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }

        return null;
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {
        StudentDatabase.students.add(student);
        return "Student added";
    }

    @PutMapping("/{id}")
    public String updateStudent(@PathVariable Long id,
                                @RequestBody Student updatedStudent) {

        for (Student student : StudentDatabase.students) {
            if (student.getId().equals(id)) {

                student.setName(updatedStudent.getName());
                student.setAge(updatedStudent.getAge());
                student.setEmail(updatedStudent.getEmail());

                return "Student updated successfully!";
            }
        }

        return "Student not found!";
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {

        for (Student student : StudentDatabase.students) {
            if (student.getId().equals(id)) {
                StudentDatabase.students.remove(student);
                return "Student deleted successfully!";
            }
        }

        return "Student not found!";
    }
}


