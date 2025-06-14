package com.choongang.univ.residence.main.mapper;

import com.choongang.univ.residence.main.dto.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ManageSqlMapper {
    public void createBuilding(ResidenceBuildingDto building);

    public void createBuildingImage();

    public void createRoom(ResidenceRoomDto room);

    public void updateRoomType(ResidenceRoomDto room);

    public List<ResidenceBuildingDto> findAllBuilding(
            @Param("index") int index,
            @Param("limit") int limit
    );

    public List<Map<String, Object>> findAllRoomByBuildingId(int buildingId);

    public List<ResidenceRoomTypeDto> findAllRoomType();

    public void createApplicationSchedule(ResidenceApplicationScheduleDto applicationSchedule);

    public List<ResidenceApplicationScheduleDto> findAllApplicationSchedule(
            @Param("index") int index,
            @Param("limit") int limit);

    public int deleteApplicationScheduleById(int id);

    public void createApplicationRoom(ResidenceApplicationRoomDto applicationRoom);

    public List<Map<String, Object>> findAllApplicationRooms();

    public int deleteApplicationRoomById(int id);

    public void createApplication(ResidenceApplicationDto application);

    public List<Map<String, Object>> findAllApplications(
            @Param("year") int year,
            @Param("term") String term,
            @Param("roomTypeId") int roomTypeId,
            @Param("index") int index,
            @Param("limit") int limit);

    public Map<String, Object> findApplicationById(int id);

    public int updateApplication(ResidenceApplicationDto application);

    public int deleteApplicationById(int id);
}
