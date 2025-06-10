package com.choongang.univ.lifeedu.edu.mapper;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LeEduStudentSqlMapper {

    public void findStudentById(int id);
    
    
}
