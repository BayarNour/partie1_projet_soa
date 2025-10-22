package com.nour.poste.restControllers;


import com.nour.poste.dto.APIResponseDto;
import com.nour.poste.dto.PosteDto;
import com.nour.poste.service.PosteService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/postes")
@AllArgsConstructor
public class PosteController {
    private PosteService postesService;

    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getPosteById(@PathVariable("id")
                                                     Long id )
    {
        return  new ResponseEntity<APIResponseDto>(
                postesService.getPosteById(id), HttpStatus.OK);
    }
}
