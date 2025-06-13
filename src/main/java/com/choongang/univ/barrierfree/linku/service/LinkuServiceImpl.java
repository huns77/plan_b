package com.choongang.univ.barrierfree.linku.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;
import com.choongang.univ.barrierfree.linku.mapper.LinkuSqlMapper;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityInfoDto;
import com.choongang.univ.barrierfree.register.mapper.BarrierfreeRegisterSqlMapper;

@Service
public class LinkuServiceImpl {

    @Autowired
    private LinkuSqlMapper linkuSqlMapper;

    @Autowired
    private BarrierfreeRegisterSqlMapper barrierfreeRegisterSqlMapper;

    public void disabilityInfoRegister(BfRegisterDisabilityInfoDto disabilityInfoDto){
        barrierfreeRegisterSqlMapper.createDisabilityInfo(disabilityInfoDto);
    }

    public int getDisabledStudentId(int findStdId) {

        return linkuSqlMapper.selectDisabledStudentIdByStudentId(findStdId);
    }

    public void linkuRegist(LinkuStudentDto linkuStudentDto) {
        linkuSqlMapper.insertLinkuNickname(linkuStudentDto);
    }

    

    





}
