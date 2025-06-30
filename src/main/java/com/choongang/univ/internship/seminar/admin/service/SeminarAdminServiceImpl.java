package com.choongang.univ.internship.seminar.admin.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.choongang.univ.internship.seminar.admin.mapper.SeminarAdminSqlMapper;
import com.choongang.univ.internship.seminar.dto.InternshipDashboardDto;
import com.choongang.univ.internship.seminar.dto.InternshipDashboardResponseDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarTempDto;

@Service
public class SeminarAdminServiceImpl {
    @Autowired
    private SeminarAdminSqlMapper seminarAdminSqlMapper;
    public List<InternshipSeminarDto> findSeminarByStatus(String status){
        
        List<InternshipSeminarDto> seminarList = seminarAdminSqlMapper.findSeminarByStatus(status);
        return seminarList;
    }
    public void updateSeminarStatus(String status, int id){
        seminarAdminSqlMapper.updateSeminarStatus(status, id);
        seminarAdminSqlMapper.seminarUpdatedAt(id);
    }
    public List<InternshipSeminarDto> findSeminarByStatusList(List<String> statusList){
        return seminarAdminSqlMapper.findSeminarByStatusList(statusList);
    }
    
    public List<Map<String,Object>> attendedManagerList(Integer seminarId){
        return seminarAdminSqlMapper.attendedManagerList(seminarId);
    }

    public void updateStudentStatus(int seminarId, List<Map<String,Object>> list){
        for (Map<String, Object> attendance : list) {
        int studentId = (int) attendance.get("studentId");
        String status = (String) attendance.get("status");
        seminarAdminSqlMapper.updateStudentStatus(seminarId, studentId, status);
        }
    }

    public List<InternshipSeminarDto> findSeminarLists(){
        return seminarAdminSqlMapper.findSeminarLists();
    }

    public List<InternshipSeminarDto> searchoffSetSeminar(String keyWord){
        return seminarAdminSqlMapper.searchoffSetSeminar(keyWord);
    }

    public List<Map<String,Object>> updateApprovalList(){
        return seminarAdminSqlMapper.updateApprovalList();
    }
    public List<Map<String,Object>> deleteApprovalList(){
        return seminarAdminSqlMapper.deleteApprovalList();
    }
    public Map<String,Object> selectSeminarComparison(int tempId){
        return seminarAdminSqlMapper.selectSeminarComparison(tempId);
    }


    @Transactional
    public void approveUpdate(int tempId) {
        InternshipSeminarTempDto tempDto = seminarAdminSqlMapper.selectTempSeminarById(tempId);
        seminarAdminSqlMapper.updateSeminarFromTemp(tempDto);
        seminarAdminSqlMapper.updateTempStatus(tempId);

        int seminarId = tempDto.getSeminarId();
        String currentStatus = seminarAdminSqlMapper.selectSeminarStatusById(seminarId);

        String newStatus = "반려";
        if ("반려".equals(currentStatus)) {
            newStatus = "접수중";
        }

        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("seminarId", seminarId);
        paramMap.put("status", newStatus);

        seminarAdminSqlMapper.updateSeminars(paramMap);
    }


    public void updateStatusChange(int tempId, String rejectReason){
        seminarAdminSqlMapper.updateStatusChange(tempId, rejectReason);
    }

    @Transactional
    public void approveDeleteSeminar(int seminarId){
        seminarAdminSqlMapper.updateDeleteStatus(seminarId); //삭제요청 승인처리
        seminarAdminSqlMapper.updateSeminarStatusToDelete(seminarId); //세미나 상태 삭제로 변경
    }
    //삭제 요청 반려
    public void updateSeminarStatusCancel(int seminarId, String rejectReason){
        seminarAdminSqlMapper.updateSeminarStatusCancel(seminarId, rejectReason);
    }

    public List<InternshipSeminarDto> findSeminarByStatusPaged(String status, int offset, int size) {
        return seminarAdminSqlMapper.selectSeminarsByStatusPaged(status, offset, size);
    }

    public int countSeminarByStatus(String status) {
        return seminarAdminSqlMapper.countSeminarsByStatus(status);
    }
    public List<InternshipSeminarDto> findSeminarByStatusListPaged(List<String> statusList,String field, String keyword, int offset, int size) {
        return seminarAdminSqlMapper.selectSeminarsByStatusListPaged(statusList, field, keyword, offset, size);
    }
    public int countSeminarByStatusList(List<String> statuses, String field, String keyword) {
        return seminarAdminSqlMapper.countSeminarsByStatusList(statuses, field, keyword);
    }
    public List<Map<String,Object>> getTotalSeminarCount(InternshipDashboardDto dto) {
        return seminarAdminSqlMapper.getTotalSeminarCount(dto);
    }

    public List<Map<String, Object>> getMonthly(InternshipDashboardDto internshipDashboardDto) {
        return seminarAdminSqlMapper.getTotalApplicants(internshipDashboardDto);
    }
    public List<Map<String,Object>> getApplicationStatusCounts(InternshipDashboardDto internshipDashboardDto){
        return seminarAdminSqlMapper.getApplicationStatusCounts(internshipDashboardDto);
    }
    public List<Map<String,Object>> getCategoryAgencyCount(InternshipDashboardDto internshipDashboardDto){
        return seminarAdminSqlMapper.getCategoryAgencyCount(internshipDashboardDto);
    }
}
  