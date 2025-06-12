package com.choongang.univ.internship.seminar.exrelation.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomImgDto;
import com.choongang.univ.internship.seminar.exrelation.mapper.SeminarSqlMapper;

@Service
public class SeminarRoomImageServiceImpl {

    @Autowired
    private SeminarSqlMapper seminarSqlMapper;

    public void saveImage(int seminarRoomId, String imageUrl){
        InternshipSeminarRoomImgDto dto = new InternshipSeminarRoomImgDto();
        dto.setSeminarRoomId(seminarRoomId);
        dto.setImageUrl(imageUrl);
        seminarSqlMapper.insertSeminarRoomImage(dto);
    }

    public List<InternshipSeminarRoomDto> getAllSeminarRooms() {
        return seminarSqlMapper.selectAllSeminarRooms();
    }
}
