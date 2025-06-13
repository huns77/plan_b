package com.choongang.univ.job.consult.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.job.consult.dto.CounselProcessDto;
import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;
import com.choongang.univ.job.consult.dto.CounselTypeDto;
import com.choongang.univ.job.consult.dto.JobCounselorDto;

@Mapper
public interface JobConsultSqlMapper {
    public void interestConsultSqlMapper(CounselRequestSaveDto counselRequestSaveDto);
    public List<CounselRequestSaveDto> findByStudentId(int studentId); //아이디 찾기용..
    public CounselProcessDto findProcessByRequestId(int requestId);
    public JobCounselorDto findCounselorById(int jobCounselorId);
    public CounselTypeDto findTypeById(int counselTypeId);
    public List<Map<String, Object>> selectStudentConsultList(int studentId);
}
