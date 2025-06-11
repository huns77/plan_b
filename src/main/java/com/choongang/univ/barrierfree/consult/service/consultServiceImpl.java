package com.choongang.univ.barrierfree.consult.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.barrierfree.consult.dto.CounselorTypeDto;
import com.choongang.univ.barrierfree.consult.mapper.consultSqlMapper;

@Service
public class consultServiceImpl {

    @Autowired
    private consultSqlMapper consultSqlMapper;

    //상담사 전문분야관련
    public List<CounselorTypeDto> getTypeList(){
        return consultSqlMapper.selectType();
    }
}
