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
import com.choongang.univ.lifeedu.edu.mapper.LeEduSqlMapper;

@Service
public class LeEduServiceImpl {


    @Autowired
    private LeEduSqlMapper leEduSqlMapper;

    // 수강 중인 강의 목록
    public List<Map<String, Object>> getLectureInProgressList(int studentId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeEnrollmentDto> leEnrollmentDtoList = leEduSqlMapper.findEnrollmentInProgressListByStudent(studentId);

        for(LeEnrollmentDto leEnrollmentDto : leEnrollmentDtoList) {
            Map<String, Object> map = new HashMap<>();

            LeLectureSectionDto leLectureSectionDto = leEduSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
            LeLectureDto leLectureDto = leEduSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduSqlMapper.findLecturerById(leLectureDto.getLecturerId());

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

        List<LeEnrollmentDto> leEnrollmentDtoList = leEduSqlMapper.findEnrollmentWatingListByStudent(studentId);

        for(LeEnrollmentDto leEnrollmentDto : leEnrollmentDtoList) {
            Map<String, Object> map = new HashMap<>();

            LeLectureSectionDto leLectureSectionDto = leEduSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
            LeLectureDto leLectureDto = leEduSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduSqlMapper.findLecturerById(leLectureDto.getLecturerId());
            LePaymentDto lePaymentDto = leEduSqlMapper.findPaymentById(leEnrollmentDto.getId());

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

        List<LeEnrollmentDto> leEnrollmentDtoList = leEduSqlMapper.findEnrollmentcompletedListByStudent(studentId);

        for(LeEnrollmentDto leEnrollmentDto : leEnrollmentDtoList) {
            Map<String, Object> map = new HashMap<>();

            LeLectureSectionDto leLectureSectionDto = leEduSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
            LeLectureDto leLectureDto = leEduSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduSqlMapper.findLecturerById(leLectureDto.getLecturerId());

            map.put("leEnrollmentDto", leEnrollmentDto);
            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);

            dataList.add(map);
        }

        return dataList;
    }

    public Map<String, Object> getEnrollmentCountData(int id) {
        Map<String, Object> map = new HashMap<>();

        int enrollmentInProgressCount = leEduSqlMapper.findEnrollmentInProgressCountByStudent(id);
        int enrollmentWaitingCount = leEduSqlMapper.findEnrollmentWaitingCountByStudent(id);
        int enrollmentCompletedCount = leEduSqlMapper.findEnrollmentCompletedByStudent(id);

        map.put("enrollmentInProgressCount", enrollmentInProgressCount);
        map.put("enrollmentWaitingCount", enrollmentWaitingCount);
        map.put("enrollmentCompletedCount", enrollmentCompletedCount);

        return map;
    }
}
