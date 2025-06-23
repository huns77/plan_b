package com.choongang.univ.job.consult.servcie;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.consult.dto.CounselProcessDto;
import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;
import com.choongang.univ.job.consult.dto.CounselTypeDto;
import com.choongang.univ.job.consult.dto.JobCounselorDto;
import com.choongang.univ.job.consult.dto.StudentFeedbackDto;
import com.choongang.univ.job.consult.mapper.AdminConsultMapper;
import com.choongang.univ.job.consult.mapper.JobConsultSqlMapper;


@Service
public class ConsultRequestService {

    @Autowired
    private JobConsultSqlMapper jobConsultSqlMapper;

    @Autowired
    private AdminConsultMapper adminConsultMapper;

    public void saveRequestConsult(CounselRequestSaveDto counselRequestSaveDto){
        jobConsultSqlMapper.interestConsultSqlMapper(counselRequestSaveDto);
    }

    public List<Map<String, Object>> getReservationsByStudentId(int studentId){
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<CounselRequestSaveDto> requests = jobConsultSqlMapper.findByStudentId(studentId);
        for (CounselRequestSaveDto request : requests){
            if("대기".equals(request.getCounselState())
            && request.getCounselDate().isBefore(java.time.LocalDate.now())){
                request.setCounselState("완료");
                jobConsultSqlMapper.updateCounselStateToComplete(request.getId());
            }
            Map<String, Object> map = new HashMap<>();

            CounselProcessDto process = adminConsultMapper.findLatestProcessByRequestId(request.getId());
            JobCounselorDto counselor = jobConsultSqlMapper.findCounselorById(request.getJobCounselorId());
            CounselTypeDto type = jobConsultSqlMapper.findTypeById(request.getCounselTypeId());
            
            Integer feedbackCount = jobConsultSqlMapper.countFeedbackByRequestId(request.getId());
            boolean hasFeedback = (feedbackCount > 0);

            map.put("request", request);
            map.put("process", process);
            map.put("counselor", counselor);
            map.put("type", type);
            map.put("hasFeedback", hasFeedback);
            System.out.println("map: " + map);
            resultList.add(map);
        }
        System.out.println("조회된 상담: " + resultList.size());
        return resultList;
    }

    //학생상세조회.. 고도화하다가 혈압올라 쓰러지겟다ㅋㅋ
    public List<Map<String, Object>> getReservationsByStudentId(int studentId, Integer counselTypeId){
        List<Map<String, Object>> fullList = getReservationsByStudentId(studentId);
        
        if (counselTypeId == null) {
            return fullList;
        }
        
        List<Map<String, Object>> filteredList = fullList.stream()
            .filter(map -> {
                CounselRequestSaveDto request = (CounselRequestSaveDto) map.get("request");
                return request.getCounselTypeId() == counselTypeId;
            })
            .toList();
            
        return filteredList;
    }

    public void insertStudentFeedback(StudentFeedbackDto studentFeedbackDto){
        jobConsultSqlMapper.studentFeedbackSubmit(studentFeedbackDto);
    }

    public List<JobCounselorDto> gettAllCounselors(){
        return jobConsultSqlMapper.selectAllCounselors();
    }
}
