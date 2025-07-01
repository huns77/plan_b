package com.choongang.univ.residence.main.service;

import java.util.List;
import java.util.Map;

import com.choongang.univ.residence.main.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.residence.main.mapper.StudentSqlMapper;

@Service
public class ResidenceStudentLegacyServiceImpl {

    @Autowired
    private StudentSqlMapper studentSqlMapper;

    public List<ResidenceBuildingDto> getBuildings() {
        return studentSqlMapper.findAllBuildings();
    }

    public List<ResidenceSpaceDto> getSpaces() {
        return studentSqlMapper.findAllSpaces();
    }

    public List<ResidenceRoomTypeDto> getAllRooms() {
        return studentSqlMapper.findAllRooms();
    }

    public List<ResidenceRoomDto> getAllRoomsByBuildingId(int buildingId) {
        return studentSqlMapper.findAllRoomsByBuildingId(buildingId);
    }

    public List<ResidenceRoomDto> getAllRoomsByBuildingIdStudent(int buildingId) {
        return studentSqlMapper.findAllRoomsByBuildingIdStudent(buildingId);
    }

    public void createApplication(ResidenceApplicationDto residenceApplicationDto) {
        Double gpa = studentSqlMapper.findLatestGpaByStudentId(residenceApplicationDto.getStudentId());

        residenceApplicationDto.setGpa(gpa != null ? gpa : 0.0);
        residenceApplicationDto.setGpaScore(convertGpaToScore(gpa != null ? gpa : 0.0));

        studentSqlMapper.createApplication(residenceApplicationDto);
    }

    private int convertGpaToScore(double gpa) {
        if (gpa >= 4.0 && gpa <= 4.5) {
            return 100;
        } else if (gpa >= 3.5) {
            return 90;
        } else if (gpa >= 3.0) {
            return 80;
        } else if (gpa >= 2.5) {
            return 70;
        } else if (gpa >= 2.0) {
            return 60;
        } else if (gpa >= 1.5) {
            return 50;
        } else {
            return 40;
        }
    }

    public List<Map<String, Object>> getRoomRecruits(int studentId) {
        return studentSqlMapper.findAllRoomRecruits(studentId);
    }

    public List<Map<String, Object>> getCancelableApplications(int studentId) {
        return studentSqlMapper.findAllCancelableApplicationsByStudentId(studentId);
    }

    public Map<String, Object> getRecentPayableApplication(int studentId) {
        return studentSqlMapper.findRecentPayableApplicationByStudentId(studentId);
    }

    public void doApplicationCancel(ResidenceApplicationCancelDto applicationCancel) {
        studentSqlMapper.createApplicationCancel(applicationCancel);
    }

    public Map<String, Object> getStudentMyPageInfo(int studentId) {
        return studentSqlMapper.findStudentMyPageInfoByStudentId(studentId);
    }
}
