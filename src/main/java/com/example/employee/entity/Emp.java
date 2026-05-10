package com.example.employee.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "emp")
public class Emp {

    @Id
    private int empno;

    private String name;

    private String address;

    // ---------- Getters ----------

    public int getEmpno() {
        return empno;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    // ---------- Setters ----------

    public void setEmpno(int empno) {
        this.empno = empno;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
