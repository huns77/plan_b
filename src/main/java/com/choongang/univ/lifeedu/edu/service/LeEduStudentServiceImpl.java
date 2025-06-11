package com.choongang.univ.lifeedu.edu.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeEnrollmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LePaymentDto;
import com.choongang.univ.lifeedu.edu.mapper.LeEduStudentSqlMapper;

@Service
public class LeEduStudentServiceImpl {


    @Autowired
    private LeEduStudentSqlMapper leEduStudentSqlMapper;

    // 수강 중인 강의 목록
    public List<Map<String, Object>> getLectureInProgressList(int studentId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeEnrollmentDto> leEnrollmentDtoList = leEduStudentSqlMapper.findEnrollmentInProgressListByStudent(studentId);

        for(LeEnrollmentDto leEnrollmentDto : leEnrollmentDtoList) {
            Map<String, Object> map = new HashMap<>();

            LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
            LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

            map.put("leEnrollmentDto", leEnrollmentDto);
            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);

            dataList.add(map);
        }

        return dataList;
    }

    // 수강 대기 목록
    public List<Map<String, Object>> getLectureWaitingList(int studentId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeEnrollmentDto> leEnrollmentDtoList = leEduStudentSqlMapper.findEnrollmentWatingListByStudent(studentId);

        for(LeEnrollmentDto leEnrollmentDto : leEnrollmentDtoList) {
            Map<String, Object> map = new HashMap<>();

            LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
            LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());
            LePaymentDto lePaymentDto = leEduStudentSqlMapper.findPaymentById(leEnrollmentDto.getId());

            map.put("leEnrollmentDto", leEnrollmentDto);
            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);
            map.put("lePaymentDto", lePaymentDto);

            dataList.add(map);
        }

        return dataList;
    }

    // 수강 완료 목록
    public List<Map<String, Object>> getLectureCompletedList(int studentId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeEnrollmentDto> leEnrollmentDtoList = leEduStudentSqlMapper.findEnrollmentcompletedListByStudent(studentId);

        for(LeEnrollmentDto leEnrollmentDto : leEnrollmentDtoList) {
            Map<String, Object> map = new HashMap<>();

            LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
            LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

            map.put("leEnrollmentDto", leEnrollmentDto);
            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);

            dataList.add(map);
        }

        return dataList;
    }

    // 수강 관련 수 데이터
    public Map<String, Object> getEnrollmentCountData(int id) {
        Map<String, Object> map = new HashMap<>();

        int enrollmentInProgressCount = leEduStudentSqlMapper.findEnrollmentInProgressCountByStudent(id);
        int enrollmentWaitingCount = leEduStudentSqlMapper.findEnrollmentWaitingCountByStudent(id);
        int enrollmentCompletedCount = leEduStudentSqlMapper.findEnrollmentCompletedByStudent(id);

        map.put("enrollmentInProgressCount", enrollmentInProgressCount);
        map.put("enrollmentWaitingCount", enrollmentWaitingCount);
        map.put("enrollmentCompletedCount", enrollmentCompletedCount);

        return map;
    }

    // 수강 신청 강의 목록 불러오기
    public List<Map<String, Object>> getLectureApplyList() {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeLectureSectionDto> leLectureSectionDtoList = leEduStudentSqlMapper.findLectureApplyList();

        for(LeLectureSectionDto leLectureSectionDto : leLectureSectionDtoList) {
            Map<String, Object> map = new HashMap<>();

            LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);

            dataList.add(map);
        }

        return dataList;
    }

    public LePaymentDto getPaymentData(int id) {
        return leEduStudentSqlMapper.findPaymentById(id);
    }
}
