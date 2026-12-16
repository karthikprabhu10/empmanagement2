package com.jsp.empmanagement.dto;

import lombok.Data;

@Data
public class EmployeeResponseDto {
    private int id;
    private String name;
    private int age;
    private String email;
    private String designation;

}
