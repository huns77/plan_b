package com.choongang.univ.lifeedu.edu.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.lifeedu.edu.dto.LeExRelationDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;

@Mapper
public interface LeEduAdminSqlMapper {
    public List<LeStudentDto> getAllStudentList();
    public List<LeLecturerDto> getAllLecturerList();
    public void registerStudent(LeStudentDto leStudentDto);
    public void registerExRelation(LeExRelationDto leExRelationDto);
    public void setExRelationAccountName(@Param("id") int id, @Param("accountName") String accountName);
    public void registerLecturer(LeLecturerDto leLecturerDto);

    public List<LeLectureDto> getAllLectureList();
    public void registerLecture(LeLectureDto leLectureDto);

    public List<LeLectureSectionDto> getAllLectureSectionListByLectureId(int lectureId);
    public void registerLectureSection(LeLectureSectionDto leLectureSectionDto);

    public List<LeLectureTimeDto> getLeLectureTimeListBySectionId(int sectionId);
    public void registerLectureTime(LeLectureTimeDto leLectureTimeDto);
}
