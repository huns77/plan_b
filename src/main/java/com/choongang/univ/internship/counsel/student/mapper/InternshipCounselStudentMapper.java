package com.choongang.univ.internship.counsel.student.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.counsel.dto.InternshipCounselDto;

@Mapper
public interface InternshipCounselStudentMapper {
 public void registerCounsel(InternshipCounselDto internshipCounselDto);
}
