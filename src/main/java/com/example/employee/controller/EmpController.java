package com.example.employee.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee.entity.Emp;
import com.example.employee.repository.EmpRepository;

@RestController
public class EmpController {

    @Autowired
    private EmpRepository empRepository;

    @GetMapping("/add")
    public String addEmployee(
            @RequestParam int empno,
            @RequestParam String name,
            @RequestParam String address) {

        // Step 1: Create Emp object
        Emp emp = new Emp();
        emp.setEmpno(empno);
        emp.setName(name);
        emp.setAddress(address);

        // Step 2: Save to MySQL using JPA
        empRepository.save(emp);

        // Step 3: Return success message
        return "Record Inserted Successfully";
    }
}
