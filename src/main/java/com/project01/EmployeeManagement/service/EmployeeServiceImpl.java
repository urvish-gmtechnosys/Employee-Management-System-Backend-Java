package com.project01.EmployeeManagement.service;

import com.project01.EmployeeManagement.dto.EmployeeRequest;
import com.project01.EmployeeManagement.dto.EmployeeResponse;
import com.project01.EmployeeManagement.dto.EmployeeUpdateRequest;
import com.project01.EmployeeManagement.entity.Employee;
import com.project01.EmployeeManagement.exception.EmailOrPhoneAlreadyExist;
import com.project01.EmployeeManagement.exception.EmployeeNotFound;
import com.project01.EmployeeManagement.mapper.EmployeeMapper;
import com.project01.EmployeeManagement.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public EmployeeResponse createNewEmployee(EmployeeRequest employeeRequest) {


        if(employeeRepository.existsByEmail(employeeRequest.getEmail()) || employeeRepository.existsByPhone(employeeRequest.getPhone()) ){

            throw new EmailOrPhoneAlreadyExist("Email or Phone already Exists");

        }else{

            Employee newEmployee = employeeMapper.toEntity(employeeRequest);

            employeeRepository.save(newEmployee);

            return employeeMapper.toResponse(newEmployee);

        }

    }

    @Override
    public Optional<EmployeeResponse> findEmployee(Long id) {

        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFound("Employee not Found"));


        return Optional.empty();
    }

    @Override
    public EmployeeResponse updateEmployee(EmployeeUpdateRequest employeeUpdateRequest , Long id) {
        return null;
    }

    @Override
    public Map<String, String> deleteEmployee(Long id) {
        return Map.of();
    }

    @Override
    public List<EmployeeResponse> listAllEmployees() {
        return List.of();
    }
}
