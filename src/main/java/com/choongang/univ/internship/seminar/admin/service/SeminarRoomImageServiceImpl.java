package com.choongang.univ.internship.seminar.admin.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.seminar.admin.mapper.SeminarAdminSqlMapper;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomImgDto;
import com.choongang.univ.internship.seminar.exrelation.mapper.SeminarSqlMapper;
@Service
public class SeminarRoomImageServiceImpl {

    @Autowired
    private SeminarAdminSqlMapper seminarAdminSqlMapper;

    @Autowired
    private SeminarSqlMapper seminarSqlMapper;
    // 이미지 저장
    public void saveImage(int seminarRoomId, String imageUrl){
        InternshipSeminarRoomImgDto dto = new InternshipSeminarRoomImgDto();
        dto.setSeminarRoomId(seminarRoomId);
        dto.setImageUrl(imageUrl);
        seminarAdminSqlMapper.insertSeminarRoomImage(dto);
    }
    //세미나실 등록
    public int saveRoom(InternshipSeminarRoomDto dto){
        seminarAdminSqlMapper.insertSeminarRoom(dto);
        return dto.getId();
    }
    public List<InternshipSeminarRoomImgDto> getImagesBySeminarRoomId(int seminarRoomId){
        return seminarAdminSqlMapper.getImagesBySeminarRoomId(seminarRoomId);

    }
    // 세미나실 목록 리스트 
    public List<InternshipSeminarRoomDto> getAllSeminarRooms() {
        return seminarAdminSqlMapper.selectAllSeminarRooms();
    }
    public void updateRoomImage(int seminarRoomId, String roomImg) {
        seminarAdminSqlMapper.updateRoomImage(seminarRoomId, roomImg);
    }

    public List<InternshipSeminarRoomDto> getSeminarRoomById(int id){
        return seminarAdminSqlMapper.selectSeminarRoomById(id);
    }

    public int seminarRoomCapacity(int id){
        return seminarSqlMapper.seminarRoomCapacity(id);
    }




}
