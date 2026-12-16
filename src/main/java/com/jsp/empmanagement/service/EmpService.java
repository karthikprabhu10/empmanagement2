package com.jsp.empmanagement.service;

import com.jsp.empmanagement.dto.EmployeeResponseDto;
import com.jsp.empmanagement.dto.SignupRequestDto;
import com.jsp.empmanagement.entity.Employee;
import com.jsp.empmanagement.exception.EmployeeNotFound;
import com.jsp.empmanagement.exception.InvalidPasswordException;
import com.jsp.empmanagement.exception.NoRecordFoundException;
import com.jsp.empmanagement.repository.EmplooyeRepository;
import com.jsp.empmanagement.util.ResponseStructure;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.function.EntityResponse;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmpService {
    @Autowired
   private final EmplooyeRepository er;
    @Autowired
    private ObjectMapper objectMapper;

    public EmployeeResponseDto Signup(SignupRequestDto signupRequestDto) {

//        Employee employee = objectMapper.convertValue(signupRequestDto, Employee.class);
//        Employee employeedb = er.save(employee);
//        EmployeeResponseDto employeeResponseDto = objectMapper.convertValue(employeedb, EmployeeResponseDto.class);
        return objectMapper.convertValue(er.save(objectMapper.convertValue( signupRequestDto, Employee.class)),EmployeeResponseDto.class);
    }

    public ResponseEntity<ResponseStructure<EmployeeResponseDto>> updateEmp(Employee e) {
        // 1. Verify the employee exists (throws if not found)
        Employee existing = FetchUser(e.getId());

        // 2. Overwrite the fields, then save
        existing.setName(e.getName());
        existing.setAge(e.getAge());
        existing.setEmail(e.getEmail());
        existing.setDesignation(e.getDesignation());
        Employee saved = er.save(existing);

        // 3. Entity -> Response DTO
        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setId(saved.getId());
        dto.setName(saved.getName());
        dto.setAge(saved.getAge());
        dto.setEmail(saved.getEmail());
        dto.setDesignation(saved.getDesignation());

        // 4. Wrap in ResponseStructure
        ResponseStructure<EmployeeResponseDto> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Employee updated successfully");
        structure.setData(dto);

        // 5. Wrap in ResponseEntity
        return new ResponseEntity<>(structure, HttpStatus.OK);
    }
    public Employee UpdateEmpEmail(Long id, String email) {
        Employee emp = er.findById(id).orElseThrow(
                () -> new EmployeeNotFound(
                        "Employee With id: " + id + " Not Found")
        );
        emp.setEmail(email);
        return er.save(emp);
    }

public Employee DeleteEmp(long id){
    Employee employee =  er.findById(id).orElseThrow(
            () -> new EmployeeNotFound(
                    "Employee With id: " + id + " Not Found")
    );
    er.delete(employee);
    return employee;
}
public Employee FetchUser(long id){
    return er.findById(id).orElseThrow(
            () -> new EmployeeNotFound( "Employee With id: " + id + " Not Found")
    );
}

    public ResponseEntity<ResponseStructure<List<EmployeeResponseDto>>> FetchAll() {

        List<EmployeeResponseDto> employeeResponseDtos = new ArrayList<>();

        er.findAll().stream()
                .forEach(a -> employeeResponseDtos.add(
                        objectMapper.convertValue(a, EmployeeResponseDto.class)
                ));

        if (employeeResponseDtos.isEmpty()) {
            throw new NoRecordFoundException("No Records Found in Database");
        }
        ResponseStructure<List<EmployeeResponseDto>> responseStructure =
                new ResponseStructure<>();

        responseStructure.setStatusCode(HttpStatus.OK.value());
        responseStructure.setMessage("Employees Fetched Successfully");
        responseStructure.setData(employeeResponseDtos);

        return ResponseEntity.status(HttpStatus.OK).body(responseStructure);
    }

public Employee  Sigin(String email,String pass){
     Employee emp = er.findByEmail(email).orElseThrow(
             () -> new EmployeeNotFound("⚠ No User Found With Email: "+email)
     );

     if(emp.getPass().equals(pass)){
         return emp;
     }
     throw new InvalidPasswordException("⚠️ Invalid Password");
}
}
