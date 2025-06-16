package com.choongang.univ.lifeedu.edu.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;

@Mapper
public interface LeEduInstructorSqlMapper {

    public List<LeLectureSectionDto> getAllLectureSectionList(int lecturerId);
    public List<LeLectureDto> getAllLectureList(int lecturerId);
    public LeLecturerDto getLecturerByExRelationId(@Param("exRelationId") int exRelationId);
}
