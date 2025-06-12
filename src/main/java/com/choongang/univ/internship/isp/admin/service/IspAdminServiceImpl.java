package com.choongang.univ.internship.isp.admin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.admin.mapper.IspAdminSqlMapper;
import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.dto.IspRecruitDto;

@Service
public class IspAdminServiceImpl {
    @Autowired
    private IspAdminSqlMapper ispAdminSqlMapper;

    public List<InternshipExRelationDto> getExRelationInfoList(){
        return ispAdminSqlMapper.getExRelationInfoList();
    }

    // 실습대기중인 리스트
    public List<IspRecruitDto> getWaitingRequestsList(){
        return ispAdminSqlMapper.getWaitingRequestsList();
    }

    // 승인된 리스트
    public List<IspRecruitDto> getAgreeRequestsList(){
        return ispAdminSqlMapper.getAgreeRequestsList();
    }

    // 반려된 리스트
    public List<IspRecruitDto> getExceptRequestsList(){
        return ispAdminSqlMapper.getExceptRequestsList();
    }


    // 지도교수 선택 및 승인
    public void updateStateAndProf(int professorId, int recruitId){
        ispAdminSqlMapper.updateStateAndProfByRecruitId(professorId, recruitId);
    }

}
