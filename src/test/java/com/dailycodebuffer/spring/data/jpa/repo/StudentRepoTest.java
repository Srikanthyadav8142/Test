package com.dailycodebuffer.spring.data.jpa.repo;

import com.dailycodebuffer.spring.data.jpa.enity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class StudentRepoTest {
    @Autowired
    StudentRepo studentRepo;

    @Test
    public void saveStudent() {

        Student student = Student.builder()
                .firstName("surendar")
                .lastName("vilasagram")
                .mobileNumber(8181876542l)
                .build();
        studentRepo.save(student);
    }

    @Test
    public void getAll() {
        List<Student> students = studentRepo.findAll();
        System.out.println(students);
    }

    @Test
    public void printStudentByFirstName() {
        List<Student> students = studentRepo.findByFirstName("srikanth");
        System.out.println("students=" + students);
    }

    @Test
    public void printStudentByFirstNameContaining() {
        List<Student> students = studentRepo.findByFirstNameContaining("s");
        System.out.println("students=" + students);
    }
}