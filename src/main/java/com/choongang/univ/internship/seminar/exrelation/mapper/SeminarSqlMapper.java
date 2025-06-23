package com.choongang.univ.internship.seminar.exrelation.mapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.seminar.dto.InternshipCategoryDto;
import com.choongang.univ.internship.seminar.dto.InternshipDeleteDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDeleteDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarTempDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarUpdateDto;
import com.choongang.univ.internship.seminar.dto.SeminarReivewWithSeminarDto;

@Mapper
public interface SeminarSqlMapper {

    // 세미나 등록 
    public void createSeminar(InternshipSeminarDto internshipSeminarDto);

    // 기관별 세미나 목록 리스트
    public List<InternshipSeminarDto> findSeminarByagencyId(int agencyId);

    // 카테고리 리스트
    public List<InternshipCategoryDto> findCategory();

    public int seminarRoomCapacity(int id);
    
    public List<Map<String, Object>> getReservedTimeWithOwner(String date);
    
    public int findCountSeminarStudent(Integer id);

    public InternshipSeminarDto getSeminarById(int id);
    
    public void updateSeminar(InternshipSeminarTempDto internshipSeminarTempDto);

    public void insertSeminarUpdate(InternshipSeminarUpdateDto internshipSeminarUpdateDto);

    public int getUpdateTemp(int seminarTempId);

    public InternshipSeminarDto selectById(int id);

    public InternshipExRelationDto selectByAgencyId(int agencyId);

    public void updateStatusToDelete(int seminarId);

    public void addDeleteTable(InternshipSeminarDeleteDto InternshipSeminarDeleteDto);

    public void cancelDelete(String seminarId);

    public List<SeminarReivewWithSeminarDto> findReviewListByAgencyId(int agencyId);

    public List<Map<String,Object>> getAllRequestList(int agencyId);

}
