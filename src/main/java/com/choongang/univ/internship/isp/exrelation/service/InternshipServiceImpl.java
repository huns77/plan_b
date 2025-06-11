package com.choongang.univ.internship.isp.exrelation.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.dto.IspRecruitDto;
import com.choongang.univ.internship.isp.exrelation.mapper.InternshipSqlMapper;

@Service
public class InternshipServiceImpl {
    @Autowired
    private InternshipSqlMapper internshipSqlMapper;

    // 실습모집글 등록
    public void createRecruit(IspRecruitDto ispRecruitDto){
        internshipSqlMapper.createRecruitInfo(ispRecruitDto);
    }

}
