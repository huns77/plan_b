package com.choongang.univ.internship.isp.student.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.isp.dto.IspApplicationDto;
import com.choongang.univ.internship.isp.dto.IspCertificationDto;
import com.choongang.univ.internship.isp.dto.IspLanguageDto;
import com.choongang.univ.internship.isp.dto.IspStudentApplicationDto;

@Mapper
public interface IspApplicationSqlMapper {

    // 신청서 저장(기본정보)
    public void createStudentApplication(IspStudentApplicationDto ispStudentApplicationDto);

    // 신청서 저장(자격증)
    public void createCertification(IspCertificationDto ispCertificationDto);

    // 신청서 저장(어학)
    public void createLanguage(IspLanguageDto ispLanguageDto);

    // 학생 전공 가져오기
    public String getStudentMajorById(@Param("id") int id);

    // 본인 신청서 리스트 가져오기
    public List<IspStudentApplicationDto> getMyApplicationList(@Param("studentId") int studentId);

    // 본인 신청서 개수
    public int getMyApplicationCount(@Param("studentId") int studentId);

    // 해당 신청서로 몇군데 지원했는지 개수
    public int getApplicationSupportCount(@Param("studentApplicationId") int studentApplicationId);

    // 신청서로 실습신청
    public void applyToInternship(@Param("recruitId") int recruitId, @Param("studentApplicationId") int studentApplicationId);

}
