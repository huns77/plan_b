package com.choongang.univ.internship.isp.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.dto.IspApplicationDto;
import com.choongang.univ.internship.isp.dto.IspCertificationDto;
import com.choongang.univ.internship.isp.dto.IspLanguageDto;
import com.choongang.univ.internship.isp.student.mapper.IspApplicationSqlMapper;

@Service
public class IspApplicationServiceImpl {
    @Autowired
    private IspApplicationSqlMapper ispApplicationSqlMapper;

    // 신청서 저장(통합)
    public void createApplicationAllData(
        IspApplicationDto ispApplicationDto,
        List<IspCertificationDto> ispCertificationDtos,
        List<IspLanguageDto> ispLanguageDtos
    ){

        // 기본 신청서
        ispApplicationSqlMapper.createApplication(ispApplicationDto);
        int studentApplicationId = ispApplicationDto.getId();

        // 자격증 저장
        for(IspCertificationDto certi : ispCertificationDtos){
            certi.setStudentApplicationId(studentApplicationId);
            ispApplicationSqlMapper.createCertification(certi);
        }

        // 어학 저장
        for(IspLanguageDto lang : ispLanguageDtos){
            lang.setStudentApplicationId(studentApplicationId);
            ispApplicationSqlMapper.createLanguage(lang);
        }

    }

    // 학생 전공 가져오기
    public String getStudentMajor(int id){
        return ispApplicationSqlMapper.getStudentMajorById(id);
        
    }


}
