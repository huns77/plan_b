package com.choongang.univ.job.consult.servcie;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.consult.dto.AdminConsultListDto;
import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;
import com.choongang.univ.job.consult.mapper.AdminConsultMapper;

@Service
public class AdminConsultService {

    @Autowired
    AdminConsultMapper adminConsultMapper;

    public List<AdminConsultListDto> getAllconsultListForAdmin() {
        return adminConsultMapper.selectAllAdminConsultList();
    }

    public CounselRequestSaveDto findById(int id){
        CounselRequestSaveDto dto = adminConsultMapper.findById(id);
        return dto;
    };
}
