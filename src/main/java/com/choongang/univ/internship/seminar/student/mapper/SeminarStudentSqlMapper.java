package com.choongang.univ.internship.seminar.student.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarReviewDto;
import com.choongang.univ.portal.dto.ExRelationDto;
import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.seminar.dto.CommonParamsDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarApplicationDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDetailDto;
@Mapper
public interface SeminarStudentSqlMapper {
    public List<Map<String, Object>> findAllSeminar();


    //세미나 상태 변경
    public void updateSeminarStatus(@Param("id")int id, @Param("status")String status);

    //모든 세미나 리스트
    public List<InternshipSeminarDto> findAll();

    //상세 세미나
    public InternshipSeminarDetailDto findSeminarByid(int id);

    //세미나 신청한 학생 수
    public int getApplicationCountBySeminarId(int seminarId);

    //세미나 학생 신청
    public void addSeminarStudent(InternshipSeminarApplicationDto InternshipSeminarApplicationDto);

    //신청한 세미나 목록 보기 (학생)
    public List<Map<String,Object>> findSeminarSutdentById(int id);
    
    public int findCountSeminarCheck(@Param("studentId")int studentId, @Param("seminarId")int seminarId);

    public void statusStudentChange();

    public List<Map<String,Object>> seminarHistoryStudent(CommonParamsDto params);

    public int countSeminarHistoryStudent(CommonParamsDto params);

    public void addReivewStudent(InternshipSeminarReviewDto internshipSeminarReviewDto);

    // 검색 필터
    public List<Map<String,Object>> selectSeminarListWithFilter(
        @Param("offset") int offset, @Param("limit")int limit, @Param("category")String category, @Param("keyword")String keyword, @Param("status")String status);

    public int countSeminarListWithFilter(@Param("category") String category, @Param("keyword") String keyword, @Param("status")String status);

    public List<Map<String,Object>> findSeminarHistory(int id);

    public int seminarTotalCount();

    public List<InternshipSeminarDto> selectRecommendSeminarByKeywords(List<String> keyword);


}
