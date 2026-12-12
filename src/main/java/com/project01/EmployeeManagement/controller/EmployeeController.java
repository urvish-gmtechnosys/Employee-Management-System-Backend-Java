package com.project01.EmployeeManagement.controller;

import com.project01.EmployeeManagement.dto.EmployeeRequest;
import com.project01.EmployeeManagement.dto.EmployeeResponse;
import com.project01.EmployeeManagement.dto.EmployeeUpdateRequest;
import com.project01.EmployeeManagement.service.EmployeeService;
import com.project01.EmployeeManagement.service.EmployeeServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("${api.base.path}${api.employee.endpoint}")
// http://localhost:8080/api/v1/employee
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeServiceImpl employeeService;

    @PostMapping
    public EmployeeResponse createNewEmployee(@Valid @RequestBody EmployeeRequest employeeRequest){

        return employeeService.createNewEmployee(employeeRequest);

    }

    @GetMapping("/{id}")
    public Optional<EmployeeResponse> findEmployee(@PathVariable Long id){

        return employeeService.findEmployee(id);

    }

    @PutMapping("/{id}")
    public EmployeeResponse updateEmployee(@Valid @RequestBody EmployeeUpdateRequest employeeUpdateRequest , @PathVariable Long id){

        return employeeService.updateEmployee(employeeUpdateRequest,id);

    }

    @GetMapping
    public List<EmployeeResponse> getAllEmployees(){

        return employeeService.listAllEmployees();

    }


    @DeleteMapping("/{id}")
    public Map<String,String> deleteEmployee(@PathVariable Long id){

        return employeeService.deleteEmployee(id);

    }



}
