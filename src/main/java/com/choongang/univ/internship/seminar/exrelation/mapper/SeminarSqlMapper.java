package com.choongang.univ.internship.seminar.exrelation.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.seminar.dto.InternshipCategoryDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomImgDto;

@Mapper
public interface SeminarSqlMapper {

    // 세미나 등록 
    public void createSeminar(InternshipSeminarDto internshipSeminarDto);

    // 기관별 세미나 목록 리스트
    public List<InternshipSeminarDto> findSeminarByagencyId(int agencyId);



    // 카테고리 리스트
    public List<InternshipCategoryDto> findCategory();

    //세미나실 등록
    public void insertSeminarRoom(InternshipSeminarRoomDto internshipSeminarRoomDto);
    
    //모든 세미나실 조회
    public List<InternshipSeminarRoomDto> selectAllSeminarRooms();
    
    // 세미나실의 이미지 추가 
    public void insertSeminarRoomImage(InternshipSeminarRoomImgDto internshipSeminarRoomImgDto);

    // 해당 세미나실 이미지 목록
    public List<InternshipSeminarRoomImgDto> selectImagesBySeminarRoomId(int seminarRoomId);
    
}
