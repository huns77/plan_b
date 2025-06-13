package com.choongang.univ.residence.convenience.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceDto;
import com.choongang.univ.residence.convenience.mapper.ResidenceConvenienceSqlMapper;

@Service
public class ResidenceConvenienceAdminService {
    @Autowired
    ResidenceConvenienceSqlMapper repo;

    public void uploadConvenience(AdministrationDto administrationDto,ResidenceConvenienceDto params){
        int adminId = administrationDto.getId();
        repo.uploadConvenience(adminId,params);
    }
}
