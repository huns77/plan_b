package com.choongang.univ.internship.isp.professor.mapper;

import java.util.List;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.dto.IspInternshipStudentDto;
import com.choongang.univ.internship.isp.dto.IspInternshipStudentScoreDto;
import com.choongang.univ.internship.isp.dto.IspProfessorStudentScoreDto;
import com.choongang.univ.internship.isp.dto.IspRecruitDto;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.StudentDto;
import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.portal.dto.ProfessorDto;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface IspProfessorSqlMapper {

    // 교수목록 최신순으로 다 가져오기
    public List<ProfessorDto> getProfList();

    // 본인에게 지정된 실습모집정보 확인(리스트)
    public List<IspRecruitDto> getMyRecruitListByProfId(@Param("professorId") int professorId);

    // 본인에게 배정된 실습글 dto 하나하나
    public IspRecruitDto getRecruitDtoByRecruitId(@Param("recruitId") int recruitId);

    // 본인에게 배정된 실습글의 기관정보 dto 하나하나
    public InternshipExRelationDto getExRelationDtoByRecruitId(@Param("recruitId") int recruitId);

    // 각 모집글에 신청한 학생확인(리스트)
    public List<StudentDto> getStudentListByRecruitId(@Param("recruitId") int recruitId);

    // 각 모집글에 신청한 학생 정보 하나하나
    public StudentDto getStudentDtoByStudentId(@Param("studentId") int studentId);

    // 신청한 학생의 전공확인(전공dto)
    public DepartmentDto getDepartmentDtoByStudentId(@Param("studentId") int studentId);

    // /////////////////////////////////////////// 학점 입력 /////////////////////////////////////////////

    // 실습종료리스트
    public List<IspRecruitDto> getMyRecruitListToFinishByProfId(@Param("professorId") int professorId);

    // 해당 실습에 실습생 리스트
    public List<IspInternshipStudentDto> getInternListByRecruitId(@Param("recruitId") int recruitId);

    // 실습생 번호로 학생 정보 찾기(Dto)
    public StudentDto getStudentDtoByInternId(@Param("internshipStudentId") int internshipStudentId);

    // 실습생 번호로 전공 찾기(String)
    public String getDepartmentByInternId(@Param("internshipStudentId") int internshipStudentId);

    // 실습생 번호로 실습기업점수(Dto)
    public IspInternshipStudentScoreDto getInternStudentScoreByInternId(@Param("internshipStudentId") int internshipStudentId);

    // 실습생 번호로 실습생정보(Dto)
    public IspInternshipStudentDto getInternDtoByInternId(@Param("internshipStudentId") int internshipStudentId);

    // 점수입력하기
    public void insertGrade(IspProfessorStudentScoreDto ispProfessorStudentScoreDto);

    // 학생 점수 가져오기
    public IspProfessorStudentScoreDto getStudentGradeByInternshipStudentIdAndRecruitId(
        @Param("internshipStudentId") int internshipStudentId,
        @Param("recruitId") int recruitId
    );

    
}
