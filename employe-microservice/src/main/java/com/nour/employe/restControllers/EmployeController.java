package com.nour.employe.restControllers;


import com.nour.employe.config.Configuration;
import com.nour.employe.dto.EmployeDto;
import com.nour.employe.service.EmployeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employes")

public class EmployeController {
    private EmployeService employeService;

    @Value("${build.version}")
    private String buildVersion;

    @Autowired
    Configuration configuration;

    public EmployeController(EmployeService employeService){
    this.employeService=employeService;
}


    @GetMapping("{code}")
    public ResponseEntity<EmployeDto> getEmpByCode(@PathVariable("code")
                                                      String code )
    {
        return  new ResponseEntity<EmployeDto>(
                employeService.getEmployeByCode(code), HttpStatus.OK);
    }

    @GetMapping("/version")
    public ResponseEntity<String> version()
    {
        return
                ResponseEntity.status(HttpStatus.OK).body(buildVersion);
    }

    @GetMapping("/author")
    public  ResponseEntity<String> retrieveAuthorInfo() {
        return
                ResponseEntity.status(HttpStatus.OK)
                        .body(configuration.getName()+" "+configuration.getEmail() );
    }
}