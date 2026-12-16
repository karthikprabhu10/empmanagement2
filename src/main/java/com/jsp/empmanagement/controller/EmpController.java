package com.jsp.empmanagement.controller;

import com.jsp.empmanagement.dto.EmployeeResponseDto;
import com.jsp.empmanagement.dto.SignupRequestDto;
import com.jsp.empmanagement.entity.Employee;
import com.jsp.empmanagement.service.EmpService;
import com.jsp.empmanagement.util.ResponseStructure;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.extern.slf4j.XSlf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/emp")
public class EmpController {

    private final EmpService empService;

    @PostMapping("/signup")
    public ResponseEntity<EmployeeResponseDto> Signup(@RequestBody @Valid SignupRequestDto signupRequestDto){
        EmployeeResponseDto employee = empService.Signup(signupRequestDto);
        log.info("User Created With id: "+employee.getId()+"\n-Controller");
        return ResponseEntity.status(HttpStatus.CREATED).body(employee);
    }
    @PutMapping("/update")
    public ResponseEntity<ResponseStructure<EmployeeResponseDto>> updateEmp(@RequestBody Employee e) {
        return empService.updateEmp(e);
    }
    @PatchMapping("/update/email/{id}")
    public Employee UpdateEmpEmail(@PathVariable Long id,@RequestHeader String email){
        log.info("User Email Updated With id: "+id+"\n-Controller");
       return empService.UpdateEmpEmail(id,email);}

    @DeleteMapping("/delete/{id}")
    public Employee DeleteEmp(@PathVariable long id){
        return empService.DeleteEmp(id);
    }

//    @GetMapping("/fetch")
//    public ResponseEntity<Employee> FetchUser(@RequestParam long id){
//    Employee emp = empService.FetchUser(id);
//        return new ResponseEntity<>(emp, HttpStatus.FOUND) ;}

    @GetMapping("/fetch")
    public ResponseEntity<ResponseStructure<Employee>> FetchUser(@RequestParam long id) {
//        log.info("Action: fetch user with id: "+id+": FetchUser From controller");
//        Employee emp = empService.FetchUser(id);
        ResponseStructure<Employee> responseStructure = new ResponseStructure<>();
        responseStructure.setStatusCode(HttpStatus.FOUND.value());
        responseStructure.setMessage("Employee Fetched Successfully");
        responseStructure.setData( empService.FetchUser(id));
        return ResponseEntity.status(HttpStatus.FOUND).body(responseStructure);
    }


    @GetMapping("/fetch-all")
    public ResponseEntity<ResponseStructure<List<EmployeeResponseDto>>> FetchAll(){
        return empService.FetchAll();
    }

    @GetMapping("/login")
    public  Employee Sigin(@RequestHeader String email,@RequestHeader String pass){
        return  empService.Sigin(email,pass);
    }
}
