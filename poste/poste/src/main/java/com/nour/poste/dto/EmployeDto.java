package com.nour.poste.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDto {
    private Long id;
    private String EmpName;
    private String EmpCode;
}
