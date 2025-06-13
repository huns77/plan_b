package com.choongang.univ.internship.seminar.student.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
@Mapper
public interface SeminarStudentSqlMapper {
    public List<Map<String, Object>> findAllSeminar();
}
