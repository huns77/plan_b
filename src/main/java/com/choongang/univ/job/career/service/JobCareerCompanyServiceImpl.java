package com.choongang.univ.job.career.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.career.mapper.JobCareerCompanyMapper;
import com.choongang.univ.portal.dto.ExRelationDto;

@Service
public class JobCareerCompanyServiceImpl {
    @Autowired
    JobCareerCompanyMapper jobCareerCompanyMapper;

    public ExRelationDto findCompanyByAccountNameAndPassword(String accountName, String password) {
        return jobCareerCompanyMapper.findCompanyByAccountNameAndPassword(accountName, password);
    }

}
