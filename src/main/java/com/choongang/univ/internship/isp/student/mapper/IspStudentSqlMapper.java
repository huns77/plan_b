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


    // //////////////////////////////////// 검색을 위해 ... /////////////////////////////////////////////

    // 승인된 목록
    public List<IspRecruitDto> getAllRecruitListForSearch(
        @Param("searchOption") String searchOption, 
        @Param("searchWord") String searchWord,
        @Param("index") int index);


    //  페이징
    public int countArticle(
        @Param("searchOption") String searchOption,
        @Param("searchWord") String searchWord
    );




    // ///////////////////////////////////// 학점 ///////////////////////////////////////////////

    // 내가 선발된 실습모집정보(리스트)
    public List<IspRecruitDto> getMyInternshipList(@Param("studentId") int studentId);

    // 실습정보(dto)
    public IspRecruitDto getRecruitDtoByRecruitId(@Param("recruitId") int recruitId);

    // 기관정보(dto)
    public InternshipExRelationDto getExRelationDtoByRecruitId(@Param("recruitId") int recruitId);

    // 지도교수정보(dto)
    public ProfessorDto getProfDtoByRecruitId(@Param("recruitId") int recruitId);

    // 지도교수전공(String)
    public String getProfMajorByRecruitId(@Param("recruitId") int recruitId);

    // 학점(dto)
    public IspProfessorStudentScoreDto getGradeByRecruitId(
            @Param("recruitId") int recruitId,
            @Param("internshipStudentId") int internshipStudentId);


    // 년도필터를 위한 년도추출
    public List<Integer> getAllRecruitEndYear(@Param("studentId") int studentId);

    // 실습글마다 종료년도
    public List<IspRecruitDto> getRecruitEndYearByYearAndStudentId(@Param("studentId") int studentId, @Param("year") int year);




}
