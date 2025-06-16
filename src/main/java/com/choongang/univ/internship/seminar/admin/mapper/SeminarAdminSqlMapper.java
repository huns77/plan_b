package com.choongang.univ.internship.seminar.admin.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomImgDto;

@Mapper
public interface SeminarAdminSqlMapper {
    
   //세미나실 등록
    public void insertSeminarRoom(InternshipSeminarRoomDto internshipSeminarRoomDto);
    
    //모든 세미나실 조회
    public List<InternshipSeminarRoomDto> selectAllSeminarRooms();
    
    // 세미나실의 이미지 추가 
    public void insertSeminarRoomImage(InternshipSeminarRoomImgDto internshipSeminarRoomImgDto);

    // 해당 세미나실 이미지 목록
    public List<InternshipSeminarRoomImgDto> selectImagesBySeminarRoomId(int seminarRoomId);

    // 승인대기 세미나 목록
    public List<InternshipSeminarDto> findSeminarByStatus(String status);

    // 상태 나머지값 세미나 목록
    public List<InternshipSeminarDto> findSeminarByStatusList(@Param("statusList")List<String> statusList);

    // 상태 변경 
    public void updateSeminarStatus(@Param("status") String status, @Param("id")int id);

    // 세미나 수정일 변경
    public void seminarUpdatedAt(@Param("id")int id);

    public int saveRoom(InternshipSeminarRoomDto internshipSeminarRoomDto);

    public void updateRoomImage(@Param("seminarRoomId") int seminarRoomId, @Param("roomImg") String roomImg);
}


