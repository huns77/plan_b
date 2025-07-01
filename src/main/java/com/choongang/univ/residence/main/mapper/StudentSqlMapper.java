package com.choongang.univ.residence.main.mapper;

import java.util.List;
import java.util.Map;

import com.choongang.univ.residence.main.dto.*;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface StudentSqlMapper {

    public List<ResidenceBuildingDto> findAllBuildings();

    public List<ResidenceRoomTypeDto> findAllRooms();

    public List<ResidenceSpaceDto> findAllSpaces();

    public List<ResidenceRoomDto> findAllRoomsByBuildingId(int buildingId);

    public List<ResidenceRoomDto> findAllRoomsByBuildingIdStudent(int buildingId);
    
    public Map<String, Object> findStudentMyPageInfoByStudentId(int studentId);
}
