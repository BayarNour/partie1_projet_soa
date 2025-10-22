package com.nour.employe.service;

import com.nour.employe.dto.EmployeDto;

public interface EmployeService {
    EmployeDto getEmployeByCode(String code);
}
