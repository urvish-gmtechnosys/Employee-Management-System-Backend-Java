package com.project01.EmployeeManagement.service;

import com.project01.EmployeeManagement.dto.EmployeeRequest;
import com.project01.EmployeeManagement.dto.EmployeeResponse;
import com.project01.EmployeeManagement.dto.EmployeeUpdateRequest;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface EmployeeService {

    EmployeeResponse createNewEmployee(EmployeeRequest employeeRequest);
    Optional<EmployeeResponse> findEmployee(Long id);
    EmployeeResponse updateEmployee(EmployeeUpdateRequest employeeUpdateRequest, Long id);
    Map<String,String> deleteEmployee(Long id);
    List<EmployeeResponse> listAllEmployees();

}
