package com.jsp.empmanagement.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NonNull;

@Data
public class SignupRequestDto {
    @NonNull
    private String name;
    @NonNull
    @Min(value = 18, message = "Minimum age: 18")
    @Max(value = 99, message = "Maximum age: 99")
    private int age;
    @Email
    private String email;
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$")
    private String pass;
    @NonNull
    private String designation;

    private double sal;
}
