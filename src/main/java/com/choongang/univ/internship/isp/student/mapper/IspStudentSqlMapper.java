package com.choongang.univ.internship.isp.student.mapper;

import com.choongang.univ.internship.isp.dto.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.portal.dto.ProfessorDto;

import java.util.List;

@Mapper
public interface IspStudentSqlMapper {

    // 학생이 보는 승인된 실습모집글

    // 교수정보가져오기
    public ProfessorDto getProfInfoById(@Param("id") int id);

    // 아이디로 실습글 가져오기
    public IspRecruitDto getRecruitInfoById(@Param("id") int id);

    // 아이디로 기관정보 가져오기
    public InternshipExRelationDto getExRelationInfoById(@Param("id") int id);

    // 아이디로 학생 신청서 리스트 가져오기
    public List<IspStudentApplicationDto> getMyApplicationListById(@Param("id") int id);

    // 실습생Dto 가져오기
    public IspInternshipStudentDto getInternshipStudentDtoByStudentIdAndRecruitId(@Param("studentId") int studentId, @Param("recruitId") int recruitId);

    // 만족도 평가 입력하기
    public void createInternshipEvaluationByInternshipStudentIdAndScore(@Param("internshipStudentId") int internshipStudentId, @Param("score") int score);

    // 만족도 평가완료 시 정보확인(재전송 방지)
    public int getInternshipEvaluationByStudentIdAndRecruitId(@Param("studentId") int studentId, @Param("recruitId") int recruitId);

}
