package com.choongang.univ.internship.seminar.student.service;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.exrelation.service.SeminarExRelationServiceImpl;
import com.choongang.univ.internship.seminar.student.mapper.SeminarStudentSqlMapper;

@Service
public class SeminarListStudentService {

    @Autowired
    private SeminarStudentSqlMapper seminarStudentSqlMapper;


     public List<Map<String, Object>> getSeminarListWithCategory() {
        List<Map<String, Object>> list = seminarStudentSqlMapper.findAllSeminar();

        Timestamp now = new Timestamp(System.currentTimeMillis());

        for (Map<String, Object> row : list) {
            Timestamp recruitEnd = (Timestamp) row.get("recruit_end_date");
            Timestamp start = (Timestamp) row.get("start_date");
            Timestamp end = (Timestamp) row.get("end_date");

            String status;
            if (now.before(recruitEnd)) {
                status = "접수시작";
            } else if (now.before(start)) {
                status = "접수마감";
            } else if (now.before(end)) {
                status = "세미나 진행중";
            } else {
                status = "세미나 끝남";
            }

            row.put("status", status);
        }

        return list;
    }


}
