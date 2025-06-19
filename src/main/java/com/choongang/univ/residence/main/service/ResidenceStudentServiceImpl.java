package com.choongang.univ.residence.main.service;

import java.util.List;
import java.util.Map;

import com.choongang.univ.residence.main.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.residence.main.mapper.StudentSqlMapper;

@Service
public class ResidenceStudentServiceImpl {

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
        studentSqlMapper.createApplication(residenceApplicationDto);
    }

    public List<Map<String, Object>> getRoomRecruits(int studentId) {
        return studentSqlMapper.findAllRoomRecruits(studentId);
    }

    public List<Map<String,Object>> getCancelableApplications(int studentId) {
        return studentSqlMapper.findAllCancelableApplicationsByStudentId(studentId);
    }

    public void doApplicationCancel(ResidenceApplicationCancelDto applicationCancel) {
        studentSqlMapper.createApplicationCancel(applicationCancel);
    }

    public Map<String, Object> getRoomAssignment(int studentId) {
        return studentSqlMapper.findRecentRoomAssignmentByStudentId(studentId);
    }

    public final Map<Integer, String> categoryMap = Map.of(
            1, "기숙사비",
            2, "입사포기",
            3, "선발 기준",
            4, "규정",
            5, "생활수칙",
            6, "시설 이용"
    );





    public Map<String, Object> getLatestRoomInfo(int studentId) {
        return studentSqlMapper.findLatestRoomInfoByStudentId(studentId);
    }
}
