package com.choongang.univ.internship.isp.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.dto.IspApplicationDto;
import com.choongang.univ.internship.isp.dto.IspCertificationDto;
import com.choongang.univ.internship.isp.dto.IspLanguageDto;
import com.choongang.univ.internship.isp.dto.IspStudentApplicationDto;
import com.choongang.univ.internship.isp.student.mapper.IspApplicationSqlMapper;

@Service
public class IspApplicationServiceImpl {
    @Autowired
    private IspApplicationSqlMapper ispApplicationSqlMapper;

    // 신청서 저장(통합)
    public void createApplicationAllData(
        IspStudentApplicationDto ispStudentApplicationDto,
        List<IspCertificationDto> ispCertificationDtos,
        List<IspLanguageDto> ispLanguageDtos
    ){

        // 기본 신청서
        ispApplicationSqlMapper.createStudentApplication(ispStudentApplicationDto);
        int studentApplicationId = ispStudentApplicationDto.getId();

        // 자격증 저장
        if(ispCertificationDtos != null){
            for(IspCertificationDto certi : ispCertificationDtos){
                certi.setStudentApplicationId(studentApplicationId);
                ispApplicationSqlMapper.createCertification(certi);
            }
        }


        // 어학 저장
        if(ispLanguageDtos != null){
            for(IspLanguageDto lang : ispLanguageDtos){
                lang.setStudentApplicationId(studentApplicationId);
                ispApplicationSqlMapper.createLanguage(lang);
            }
        }


    }

    // 학생 전공 가져오기
    public String getStudentMajor(int id){
        return ispApplicationSqlMapper.getStudentMajorById(id);
        
    }

    // 본인 신청서 리스트 가져오기
    public List<IspStudentApplicationDto> myApplicationList(int studentId){
        return ispApplicationSqlMapper.getMyApplicationList(studentId);
    }

    // 본인 신청서 개수세기
    public int myApplicationCount(int studentId){
        return ispApplicationSqlMapper.getMyApplicationCount(studentId);
    }

    // 해당 신청서로 몇군데 지원했는지 개수
    public int applicationSupportCount(int studentApplicationId){
        return ispApplicationSqlMapper.getApplicationSupportCount(studentApplicationId);
    }

    // 신청서로 실습신청
    public void applyToInternship(int recruitId, int studentApplicationId){
        ispApplicationSqlMapper.applyToInternship(recruitId, studentApplicationId);
    }


}
