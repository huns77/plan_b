package com.choongang.univ.job.consult.servcie;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.consult.dto.CounselProcessDto;
import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;
import com.choongang.univ.job.counsult.mapper.JobConsultSqlMapper;

@Service
public class ConsultRequestService {

    @Autowired
    private JobConsultSqlMapper jobConsultSqlMapper;

    public void saveRequestConsult(CounselRequestSaveDto counselRequestSaveDto){
        jobConsultSqlMapper.interestConsultSqlMapper(counselRequestSaveDto);
    }

    public List<CounselProcessDto> getReservationsByStudentId(int studentId){
        List<CounselProcessDto> studentReservation = jobConsultSqlMapper.selectStudentConsultList(studentId);
        return studentReservation;
    }
}
