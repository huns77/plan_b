package com.choongang.univ.residence.main.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.residence.main.dto.ResidenceApplicationDto;
import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomTypeDto;
import com.choongang.univ.residence.main.dto.ResidenceSpaceDto;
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

    public List<Map<String, Object>> getRoomsByBuildingIt(int buildingId) {
        return studentSqlMapper.findAllRoomsByBuildingId(buildingId);
    }

    public void createApplication(ResidenceApplicationDto residenceApplicationDto){
        studentSqlMapper.createApplication(residenceApplicationDto);
    }

}
