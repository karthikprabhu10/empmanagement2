package com.jsp.empmanagement.repository;

import com.jsp.empmanagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmplooyeRepository extends JpaRepository<Employee,Long> {

    Optional<Employee> findByEmailAndPass(String email, String pass);
    Optional<Employee> findByEmail(String email);

}

