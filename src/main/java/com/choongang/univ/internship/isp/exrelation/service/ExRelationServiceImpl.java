package com.choongang.univ.internship.isp.exrelation.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.exrelation.mapper.ExRelationSqlMapper;

@Service
public class ExRelationServiceImpl {
    @Autowired
    private ExRelationSqlMapper exRelationSqlMapper;

    // 외부업체 정보입력
    public void registerExRelationInfo(InternshipExRelationDto internshipExRelationDto){
        exRelationSqlMapper.registerExRelationInfo(internshipExRelationDto);
    }

    // 외부업체 정보 불러오기
    public InternshipExRelationDto getMyExRelationInfo(int id){
        return exRelationSqlMapper.getMyExRelationInfoByExRelationId(id);
    }

    // 외부업체 정보 수정
    public void updateMyExRelationInfo(InternshipExRelationDto internshipExRelationDto){
        exRelationSqlMapper.updateMyExRelationInfoByExRelationId(internshipExRelationDto);
    }

    // 정보입력했는지 확인
    public int confirmMyInfo(int exRelationId){
        return exRelationSqlMapper.confirmMyInfoByExRelationId(exRelationId);
    }

    


}
