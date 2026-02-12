package com.example.msstudentapi.database;
import com.example.msstudentapi.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentDatabase {
    public static List<Student>students = new ArrayList<>();
    static {
        students.add(new Student(1L, "Fariz Abbasov", 20, "fariz@gmail.com"));
        students.add(new Student(2L, "Ali Mammadov", 22, "ali@gmail.com"));
    }


}
