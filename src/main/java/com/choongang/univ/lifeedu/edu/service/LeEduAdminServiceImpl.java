package com.choongang.univ.lifeedu.edu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeExRelationDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.mapper.LeEduAdminSqlMapper;

@Service
public class LeEduAdminServiceImpl {

    @Autowired
    private LeEduAdminSqlMapper leEduAdminSqlMapper;

    public List<LeStudentDto> getAllStudentList() {
        return leEduAdminSqlMapper.getAllStudentList();
    }

    public String registerStudent(LeStudentDto leStudentDto) {

        LeExRelationDto leExRelationDto = new LeExRelationDto();
        
        leExRelationDto.setAccountName("temp");
        leExRelationDto.setPassword("1111");
        leExRelationDto.setCenter("lifeEduStudent");
        leEduAdminSqlMapper.registerExRelation(leExRelationDto);

        int relationId = leExRelationDto.getId();
        String newAccountName = "le_s" + relationId;

        leEduAdminSqlMapper.setExRelationAccountName(relationId, newAccountName);

        leStudentDto.setRelationId(relationId);
        leEduAdminSqlMapper.registerStudent(leStudentDto);

        return newAccountName;
    }
}
