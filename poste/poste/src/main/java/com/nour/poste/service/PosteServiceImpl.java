package com.nour.poste.service;


import com.nour.poste.dto.APIResponseDto;
import com.nour.poste.dto.EmployeDto;
import com.nour.poste.dto.PosteDto;
import com.nour.poste.entities.Poste;
import com.nour.poste.repos.PosteRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class PosteServiceImpl  implements PosteService {

    private PosteRepository posteRepository;


    //private WebClient webClient;
    private APIClient apiclient;

    @Override
    public APIResponseDto getPosteById(Long id) {
        Poste poste = posteRepository.findById(id).get();


//        EmployeDto employeDto = webClient.get()
//                .uri("http://localhost:9090/api/employes/" +
//                        poste.getEmpCode())
//                .retrieve()
//                .bodyToMono(EmployeDto.class)
//                .block();

        EmployeDto employeDto = apiclient.getEmpByCode(poste.getEmpCode());

        PosteDto posteDto= new PosteDto(
                poste.getId(),
                poste.getName(),
                poste.getEmpCode(),
                employeDto.getEmpName()
        );

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setPosteDto(posteDto);
        apiResponseDto.setEmployeDto(employeDto);

        return apiResponseDto;
    }

}
