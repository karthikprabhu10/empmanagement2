package com.jsp.empmanagement.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO,generator = "emp_seq")
    @SequenceGenerator(name = "emp_seq",initialValue = 100,allocationSize = 1)
    private  int id;
    private String name;
    private int age;
    private String email;
    private String pass;
    private String designation;
    private double sal;
}
