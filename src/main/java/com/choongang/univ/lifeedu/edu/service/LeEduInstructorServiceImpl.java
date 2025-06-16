package com.choongang.univ.lifeedu.edu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.mapper.LeEduInstructorSqlMapper;

@Service
public class LeEduInstructorServiceImpl {

    @Autowired
    private LeEduInstructorSqlMapper leEduInstructorSqlMapper;

    public List<LeLectureSectionDto> getAllLectureSectionList (int lecturerId) {
        return leEduInstructorSqlMapper.getAllLectureSectionList(lecturerId);
    }

    public List<LeLectureDto> getAllLectureList(int lecturerId) {
        return leEduInstructorSqlMapper.getAllLectureList(lecturerId);
    }

    public LeLecturerDto getLecturerByExRelationId(int exRelationId) {
        return leEduInstructorSqlMapper.getLecturerByExRelationId(exRelationId);
    }
}
