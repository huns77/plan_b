package com.choongang.univ.internship.seminar.student.service;

import java.sql.Timestamp;
import java.time.LocalDateTime;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.seminar.dto.CommonParamsDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarApplicationDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDetailDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarReviewDto;
import com.choongang.univ.internship.seminar.student.mapper.SeminarStudentSqlMapper;

@Service
public class SeminarListStudentService {

    @Autowired
    private SeminarStudentSqlMapper seminarStudentSqlMapper;

    public List<Map<String, Object>> getSeminarListWithCategory() {
        return seminarStudentSqlMapper.findAllSeminar();
    }

    @Scheduled(cron = "0 * * * * *") // 매 분 마다 실행
    public void updateSeminarStatusBatch() {
        List<Map<String, Object>> list = seminarStudentSqlMapper.findAllSeminar();
        LocalDateTime now = LocalDateTime.now();

        for (Map<String, Object> row : list) {
            Timestamp recruitStartTs = (Timestamp) row.get("recruit_start_date");
            Timestamp recruitEndTs = (Timestamp) row.get("recruit_end_date");
            Timestamp startTs = (Timestamp) row.get("start_date");
            Timestamp endTs = (Timestamp) row.get("end_date");

            if (startTs == null || endTs == null || recruitStartTs == null || recruitEndTs == null) continue;

            LocalDateTime recruitStart = recruitStartTs.toLocalDateTime();
            LocalDateTime recruitEnd = recruitEndTs.toLocalDateTime();
            LocalDateTime start = startTs.toLocalDateTime();
            LocalDateTime end = endTs.toLocalDateTime();

            String status;

            if (now.isBefore(recruitStart)) {
                status = "접수대기";
            } else if (now.isBefore(recruitEnd)) {
                status = "접수중";
            } else if (now.isBefore(start)) {
                status = "접수마감";
            } else if (now.isBefore(end) || now.isEqual(end)) {
                status = "진행중";
            } else {
                status = "종료됨";
            }

            row.put("status", status);
            int id = (int) row.get("id");
            seminarStudentSqlMapper.updateSeminarStatus(id, status);
        }

        seminarStudentSqlMapper.statusStudentChange();
    }


    public InternshipSeminarDetailDto findSeminarByid(int id){
        return seminarStudentSqlMapper.findSeminarByid(id);
    }

    public int getApplicationCountBySeminarId(int seminarId){
        return seminarStudentSqlMapper.getApplicationCountBySeminarId(seminarId);
    }

    public void addSeminarStudent(InternshipSeminarApplicationDto InternshipSeminarApplicationDto){
        seminarStudentSqlMapper.addSeminarStudent(InternshipSeminarApplicationDto);
    }

    public List<Map<String,Object>> findSeminarSutdentById(int id){
        return seminarStudentSqlMapper.findSeminarSutdentById(id);
    }

    public int findCountSeminarCheck(int studentId, int seminarId){
        return seminarStudentSqlMapper.findCountSeminarCheck(studentId, seminarId);
    }

    public List<Map<String,Object>> seminarHistoryStudent(CommonParamsDto params){
        return seminarStudentSqlMapper.seminarHistoryStudent(params);
    }
    public int countSeminarHistoryStudent(CommonParamsDto params) {
        return seminarStudentSqlMapper.countSeminarHistoryStudent(params);
    }

    public void addReivewStudent(InternshipSeminarReviewDto internshipSeminarReviewDto){
        seminarStudentSqlMapper.addReivewStudent(internshipSeminarReviewDto);
    }
    public List<Map<String,Object>> selectSeminarListWithFilter(int offset, int limit, String category, String keyword, String status){
        return seminarStudentSqlMapper.selectSeminarListWithFilter(offset, limit, category, keyword, status);
    }
    public int countSeminarListWithFilter(String category, String keyword, String status){
        return seminarStudentSqlMapper.countSeminarListWithFilter(category, keyword, status);
    }

    public List<Map<String,Object>> findSeminarHistory(int id){
        return seminarStudentSqlMapper.findSeminarHistory(id);
    }
    public int seminarTotalCount(){
        return seminarStudentSqlMapper.seminarTotalCount();
    }
    public List<InternshipSeminarDto> selectRecommendSeminarByKeywords(List<String> keyword){
        return seminarStudentSqlMapper.selectRecommendSeminarByKeywords(keyword);
    }
}
