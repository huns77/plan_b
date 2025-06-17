package com.choongang.univ.lifeedu.edu.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.lifeedu.edu.dto.LeAttendenceDto;
import com.choongang.univ.lifeedu.edu.dto.LeEnrollmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;

@Mapper
public interface LeEduInstructorSqlMapper {

    public List<LeLectureSectionDto> getAllLectureSectionList(int lecturerId);
    public List<LeLectureDto> getAllLectureList(int lecturerId);
    public LeLecturerDto getLecturerByExRelationId(@Param("exRelationId") int exRelationId);

    public LeLectureDto getLectureById(int id);
    public LeLectureSectionDto getLectureSectionById(int sectionId);
    public List<LeLectureTimeDto> getLectureTimeListBySectionId(int sectionId);

    public List<LeStudentDto> getStudentListBySectionId(int sectionId);
    public int getStudentCountBySectionId(int sectionId);
    
    public void createAttendence(LeAttendenceDto leAttendenceDto);
    public LeAttendenceDto findAttendence(LeAttendenceDto leAttendenceDto);
    public void updateAttendence(LeAttendenceDto leAttendenceDto);

    public LeEnrollmentDto getEnrollmentBySectionIdAndStudentId(@Param("sectionId") int sectionId, @Param("studentId") int studentId);
}
