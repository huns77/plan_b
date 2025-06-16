package com.choongang.univ.internship.group.recruit.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.portal.dto.StudentDto;

@Mapper
public interface GroupStudentSqlMapper {

    public StudentDto getStudentInfoById(@Param ("id") int id); 

    public String findNameById(int id);

}
