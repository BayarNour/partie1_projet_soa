package com.nour.poste.service;


import com.nour.poste.dto.EmployeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "http://localhost:9090", value = "Employe-MICROSERVICE")
@FeignClient( name = "Employe-MICROSERVICE")
    public interface APIClient {
        @GetMapping("api/employes/{employe-code}")
        EmployeDto getEmpByCode(@PathVariable("employe-code")
                                   String employeCode
        );
    }



