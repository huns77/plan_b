package com.choongang.univ.internship.seminar.student.service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.exrelation.service.SeminarExRelationServiceImpl;
import com.choongang.univ.internship.seminar.student.mapper.SeminarStudentSqlMapper;

@Service
public class SeminarListStudentService {

    @Autowired
    private SeminarStudentSqlMapper seminarStudentSqlMapper;

public List<Map<String, Object>> getSeminarListWithCategory() {
    return seminarStudentSqlMapper.findAllSeminar();
}
@Scheduled(cron = "0 0 * * * *") // 매 시 정각
public void updateSeminarStatusBatch() {
    List<Map<String, Object>> list = seminarStudentSqlMapper.findAllSeminar();
    LocalDateTime now = LocalDateTime.now();

    for (Map<String, Object> row : list) {
        Timestamp recruitEndTs = (Timestamp) row.get("recruit_end_date");
        Timestamp startTs = (Timestamp) row.get("start_date");
        Timestamp endTs = (Timestamp) row.get("end_date");

        if (startTs == null || endTs == null || recruitEndTs == null) continue;

        LocalDateTime recruitEnd = recruitEndTs.toLocalDateTime();
        LocalDateTime start = startTs.toLocalDateTime();
        LocalDateTime end = endTs.toLocalDateTime();

        String status;
        if (now.isBefore(start)) {
            status = now.isBefore(recruitEnd) ? "접수중" : "접수마감";
        } else if (now.isBefore(end)) {
            status = "세미나 진행중";
        } else {
            status = "종료된 세미나";
        }

        row.put("status", status);
        int id = (int) row.get("id");
        seminarStudentSqlMapper.updateSeminarStatus(id, status);
    }
}



}
