package com.dailycodebuffer.spring.data.jpa.repo;

import com.dailycodebuffer.spring.data.jpa.enity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {

    public List<Student> findByFirstName(String firstName);

    public List<Student> findByFirstNameContaining(String name);
    }
