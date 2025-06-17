package com.choongang.univ.job.consult.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.job.consult.dto.AdminConsultListDto;
import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;

@Mapper
public interface AdminConsultMapper {
    public List<AdminConsultListDto> selectAllAdminConsultList();
    public CounselRequestSaveDto findById(int id);
}
