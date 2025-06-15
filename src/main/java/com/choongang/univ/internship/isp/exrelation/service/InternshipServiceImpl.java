package com.choongang.univ.internship.isp.exrelation.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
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

    // 실습모집글 리스트 불러오기
    public List<IspRecruitDto> getMyRecruit(int exRelationId){
        return internshipSqlMapper.getMyRecruitByExRelationId(exRelationId);
    }

    // 아이디로 실습글 정보 가져오기
    public IspRecruitDto getRecruitInfo(int id){
        return internshipSqlMapper.getRecruitInfoById(id);
    }

    // 아이디로 기관정보 가져오기
    public InternshipExRelationDto getExRelationInfo(int exRelationId){
        return internshipSqlMapper. getExRelationInfoById(exRelationId);
    }


}
