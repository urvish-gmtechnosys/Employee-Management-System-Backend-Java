package com.project01.EmployeeManagement.dto;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeResponse {

    private Long id;

    private String firstName;
    private String lastName;

    private String email;

    private String department;
    private String designation;

    private String phone;

    private Long salary;

    private LocalDate joiningDate;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
