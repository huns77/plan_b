package com.choongang.univ.internship.seminar.exrelation.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.seminar.dto.InternshipCategoryDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;

@Mapper
public interface SeminarSqlMapper {

    // 세미나 등록 
    public void createSeminar(InternshipSeminarDto internshipSeminarDto);

    // 카테고리 리스트
    public List<InternshipCategoryDto> findCategory();
}
