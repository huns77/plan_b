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
    
    public Map<String, Object> getStudentMyPageInfo(int studentId) {
        return studentSqlMapper.findStudentMyPageInfoByStudentId(studentId);
    }
}
