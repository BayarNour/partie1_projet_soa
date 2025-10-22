package com.nour.employe.service;

import com.nour.employe.dto.EmployeDto;
import com.nour.employe.entities.Employe;
import com.nour.employe.repos.EmployeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeServiceImpl  implements EmployeService {
    @Autowired
    EmployeRepository employeRepository;

    @Override
    public EmployeDto getEmployeByCode(String code) {
        Employe emp = employeRepository.findByEmpCode(code);
        EmployeDto employeDto = new EmployeDto(
                emp.getId(),
                emp.getEmpName(),
                emp.getEmpCode()
        );
        return employeDto;
    }

}
