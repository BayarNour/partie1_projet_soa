package com.nour.poste.service;

import com.nour.poste.dto.APIResponseDto;
import com.nour.poste.dto.PosteDto;

public interface PosteService {
    APIResponseDto getPosteById(Long id);
}
