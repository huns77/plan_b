package com.choongang.univ.internship.isp.dto;

import java.util.List;

import lombok.Data;

@Data
public class IspApplicationFormWrapper {
    private IspStudentApplicationDto ispStudentApplicationDto;
    private List<IspCertificationDto> ispCertificationDtos;
    private List<IspLanguageDto> ispLanguageDtos;
}
