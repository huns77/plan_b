package com.choongang.univ.internship.isp.student.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.isp.dto.IspApplicationDto;
import com.choongang.univ.internship.isp.dto.IspCertificationDto;
import com.choongang.univ.internship.isp.dto.IspLanguageDto;

@Mapper
public interface IspApplicationSqlMapper {

    // 신청서 저장(기본정보)
    public void createApplication(IspApplicationDto ispApplicationDto);

    // 신청서 저장(자격증)
    public void createCertification(IspCertificationDto ispCertificationDto);

    // 신청서 저장(어학)
    public void createLanguage(IspLanguageDto ispLanguageDto);

    // 학생 전공 가져오기
    public String getStudentMajorById(@Param("id") int id);

}
