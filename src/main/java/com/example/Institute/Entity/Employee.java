package com.example.Institute.Entity;


import jakarta.persistence.*;

@Entity
@Table(name="employee")
public class Employee {

    @Id
    //@GeneratedValue(strategy = GenerationType.AUTO)
    Long id;

    String name;
    String department;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
