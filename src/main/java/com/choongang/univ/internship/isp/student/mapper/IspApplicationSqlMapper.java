package com.choongang.univ.internship.isp.student.mapper;

import java.util.List;

import com.choongang.univ.internship.isp.dto.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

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

    //  /////한번에
    // 학생아이디로 신청 정보만(리스트)
    public List<IspApplicationDto> getMyApplyListStateByStudentId(@Param("studentId") int studentId);
    // 신청한 아이디로 어느 모집공고에 신청했는지(Dto)
    public IspRecruitDto getRecruitInfoByApplicationId(@Param("applicationId") int applicationId);
    // 학생 신청서번호로 신청서 정보 가져오기(Dto)
    public IspStudentApplicationDto getStudentApplicationInfoByStudentApplicationId(@Param("studentApplicationId") int studentApplicationId);
    // 신청 아이디로 신청정보(Dto)
    public IspApplicationDto getApplicationInfoByApplicationId(@Param("id") int id);
    //  /////한번에 끝

    // studentApplicationId로 자격증 정보 보여주기(리스트)
    public List<IspCertificationDto> getCertificationListByStudentApplicationId(@Param("studentApplicationId") int studentApplicationId);
    // studentApplicationId로 어학 보여주기(리스트)
    public List<IspLanguageDto> getLanguageListByStudentApplicationId(@Param("studentApplicationId") int studentApplicationId);


    // 중복신청 방지용
    public int countApplicationsByStudentIdAndRecruitId(@Param("studentId") int studentId, @Param("recruitId") int recruitId);

    // 신청서 삭제
    public void deleteStudentApplicationByStudentApplicationId(@Param("studentApplicationId") int studentApplicationId);


    // 자격증 삭제(수정 시 날리기)
    public void deleteCertiByStudentApplicationId(@Param("studentApplicationId") int studentApplicationId);

    // 어학 삭제(수정 시 날리기)
    public void deleteLangByStudentApplicationId(@Param("studentApplicationId") int studentApplicationId);

    // 신청서 수정(기본정보)
    public void updateStudentApplicationByStudentApplicationId(IspStudentApplicationDto ispStudentApplicationDto);





    // 실습신청 취소
    public void deleteApplicationByApplicationId(@Param("applicationId") int applicationId);

    // 실습신청 여부
    public int isItApplyRecruitByRecruitIdAndStudentId(@Param("recruitId") int recruitId, @Param("studentId") int studentId);

    // 만족도 평가 여부
    public int isItEvaluationByRecruitIdAndStudentId(@Param("recruitId") int recruitId, @Param("studentId") int studentId);








    // 모집요강 요약
    public String getDescriptionByRecruitId(@Param("recruitId") int recruitId);


}
