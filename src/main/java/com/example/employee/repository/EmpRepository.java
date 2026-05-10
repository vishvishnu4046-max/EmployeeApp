package com.example.employee.repository;

import com.example.employee.entity.Emp;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpRepository extends JpaRepository<Emp, Integer> {
    // JpaRepository provides:
    // save()       - Insert or Update
    // findAll()    - Get all records
    // findById()   - Get by ID
    // deleteById() - Delete by ID
    // No extra code needed here
}
