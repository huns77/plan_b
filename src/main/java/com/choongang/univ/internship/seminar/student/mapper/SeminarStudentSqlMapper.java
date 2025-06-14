package com.choongang.univ.internship.seminar.student.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;

@Mapper
public interface SeminarStudentSqlMapper {
    public List<Map<String, Object>> findAllSeminar();

    public void updateSeminarStatus(@Param("id")int id, @Param("status")String status);

    public List<InternshipSeminarDto> findAll();
}
