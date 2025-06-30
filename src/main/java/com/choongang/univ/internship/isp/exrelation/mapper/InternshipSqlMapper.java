package com.choongang.univ.internship.isp.exrelation.mapper;

import java.util.List;

import com.choongang.univ.internship.isp.dto.*;
import com.choongang.univ.portal.dto.DepartmentDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.portal.dto.ProfessorDto;
import com.choongang.univ.portal.dto.StudentDto;

@Mapper
public interface InternshipSqlMapper {

    // 실습모집글 등록
    public void createRecruitInfo(IspRecruitDto ispRecruitDto);

    // 실습등록 시 전공 드롭다운
    public List<String> getDepartmentNameList();

    // 실습모집글 수정
    public void updateRecruitInfo(IspRecruitDto ispRecruitDto);

    // 실습모집글 리스트 가져오기
    public List<IspRecruitDto> getMyRecruitByExRelationId(@Param("exRelationId") int exRelationId);

    // 아이디로 실습글 가져오기
    public IspRecruitDto getRecruitInfoById(@Param("id") int id);

    // 아이디로 기관 정보 가져오기
    public InternshipExRelationDto getExRelationInfoById (@Param("exRelationId") int exRelationId);

    // 실습모집글번호로 지도교수 정보Dto
    public ProfessorDto getProfessorDtoByRecruitId(@Param("recruitId") int recruitId);

    // 실습번호로 교수학과(String으로 학과명만)
    public String getProfessorDepartmentByRecruitId(@Param("recruitId") int recruitId);

    // 실습 progress 바꿔주기(승인대기)
    public void changeRecruitProgressToWaiting(@Param("recruitId") long recruitId);

    // 실습 progress 바꿔주기(실습예정)
    public void changeRecruitProgressToUpcoming(@Param("recruitId") long recruitId);

    // 실습 progress 바꿔주기(진행중)
    public void changeRecruitProgressToOngoing(@Param("recruitId") long recruitId);

    // 실습 progress 바꿔주기(실습종료)
    public void changeRecruitProgressToCompleted(@Param("recruitId") long recruitId);

    // 각 실습모집글 선발학생 보기
    public List<StudentDto> getInternshipStudentListByRecruitId(@Param("recruitId") int recruitId);

    // 학생정보확인(studentDto)
    public StudentDto getStudentDtoByStudentId(@Param("studentId") int studentId);

    // 학생 전공 확인(department(dto))
    public String getStudentDepartmentByStudentId(@Param("studentId") int studentId, @Param("recruitId") int recruitId);

    // 학생점수입력
    public void inputInternshipStudentScoreByInternshipStudentIdAndScore(@Param("internshipStudentId") int internshipStudentId, @Param("score") int score);

    // 어떤 실습의 어떤 실습생에게 점수줬는지 확인(점수dto)
    public IspInternshipStudentScoreDto getIspInternshipStudentScoreByRecruitIdAndStudentId(@Param("recruitId") int recruitId, @Param("studentId") int studentId);

    // 학생번호과 실습번호로 실습생dto
    public IspInternshipStudentDto getInternByStudentIdAndRecruitId(@Param("studentId") int studentId, @Param("recruitId") int recruitId);

    // 점수줬는지 확인.
    public int IsInputScoreByRecruitIdAndStudentId(@Param("recruitId") int recruitId, @Param("studentId") int studentId);

    // ///////////////////////////////////////////////////// 만족도 평가 /////////////////////////////////////////////////////////
    // 해당 기업 실습리스트 불러오기 (리스트)
    public List<IspRecruitDto> getMyRecruitListByExRelationId (@Param("exRelationId") int exRelationId);

    // 실습리스트의 총 인원 수 (int)
    public int getRecruitPeopleByRecruitId(@Param("recruitId") int recruitId);

    // 업체번호와 실습번호로 실습의 만족도 평가 평균(int)
    public Integer getRecruitAvgScoreByExRelationIdAndRecruitId(@Param("exRelationId")int exRelationId, @Param("recruitId") int recruitId);

    // 평가했는지 여부 확인
    public Boolean checkedHasEvaluationByExRelationIdAndRecruitId(@Param("exRelationId")int exRelationId, @Param("recruitId") int recruitId);
    



    // ///////////////////////////////////// 신청서 정보 가져오기 /////////////////////////////////////////
    public IspStudentApplicationDto getStudentApplicationInfoByRecruitIdAndStudentId(
            @Param("recruitId") int recruitId,
            @Param("studentId") int studentId);





    // ///////////////////////////////////// 실습 진행상태 변경 /////////////////////////////////////////
    public void updateProgressByRecruitId(@Param("recruitId") int recruitId);

    // 학생도 진행중으로
    public void updateApplicationStateOnGoingByRecruitId(@Param("recruitId") int recruitId);

    // 미선발로 변경
    public void updateApplicationStateRetiredByRecruitId(@Param("recruitId") int recruitId);



    // 실습점수 매기면서 실습종료
    public void updateProgressFinishByRecruitId(@Param("recruitId") int recruitId);
    // 학생도 실습 종료로
    public void updateApplicationStateFinishByRecruitId(@Param("recruitId") int recruitId);



}
