package com.choongang.univ.job.consult.servcie;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.consult.dto.AdminConsultListDto;
import com.choongang.univ.job.consult.dto.CounselProcessDto;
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

    //승인처리
    public void insertProcess(int requestId, String isApproved, String counselorComment){
        CounselProcessDto dto = new CounselProcessDto();
        dto.setCounselRequestId(requestId);
        dto.setIsApproved(isApproved);
        dto.setCounselorComment(counselorComment);
        dto.setCreatedAt(LocalDateTime.now());

        adminConsultMapper.insertProcess(dto);
    }

    public void updateState(int requestId, String newState){
        adminConsultMapper.updateState(requestId, newState);
    }

    public void insertRejectProcess(int requestId, String newState, String comment){
        CounselProcessDto dto = new CounselProcessDto();
        dto.setCounselRequestId(requestId);
        dto.setIsApproved(newState);
        dto.setCounselorComment(comment);
        dto.setCreatedAt(LocalDateTime.now());
        adminConsultMapper.insertProcess(dto);
        adminConsultMapper.updateCounselState(requestId, newState);
    }

    public List<Map<String, Object>> getConsultLogs(){
        return adminConsultMapper.findAllconsultLogs();
    }

    public List<Map<String, Object>> getStudentLogsDetail(int requestId){
        return adminConsultMapper.findAllStudentConsultLogs(requestId);
    }

    public String getStudentFeedback(int requestId){
        return adminConsultMapper.findFeedbackByRequestId(requestId);
    }
}
