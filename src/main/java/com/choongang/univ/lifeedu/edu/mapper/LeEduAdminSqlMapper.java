package com.choongang.univ.lifeedu.edu.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.lifeedu.edu.dto.LeExRelationDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;

@Mapper
public interface LeEduAdminSqlMapper {
    public List<LeStudentDto> getAllStudentList();
    public void registerStudent(LeStudentDto leStudentDto);
    public void registerExRelation(LeExRelationDto leExRelationDto);
    public void setExRelationAccountName(@Param("id") int id, @Param("accountName") String accountName);
}
