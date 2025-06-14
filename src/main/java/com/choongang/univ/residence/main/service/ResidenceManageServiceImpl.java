package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.*;
import com.choongang.univ.residence.main.mapper.ManageSqlMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ResidenceManageServiceImpl {
    @Autowired
    private ManageSqlMapper manageSqlMapper;

    // TODO: 페이징
    private final int PAGE_COUNT = Integer.MAX_VALUE;

    public void addBuilding(ResidenceBuildingDto building) {
        manageSqlMapper.createBuilding(building);
        createRoomsForBuilding(building);
    }

    private void createRoomsForBuilding(ResidenceBuildingDto building) {
        List<Integer> floorRoomCounts = building.getFloorRoomCounts();

        for (int floorIndex = 0; floorIndex < floorRoomCounts.size(); floorIndex++) {
            int floorNumber = floorIndex + 1;
            int numberOfRooms = floorRoomCounts.get(floorIndex);

            for (int roomOffset = 0; roomOffset < numberOfRooms; roomOffset++) {
                ResidenceRoomDto room = ResidenceRoomDto.builder()
                        .buildingId(building.getId())
                        .number(floorNumber * 100 + roomOffset + 1)
                        .floors(floorNumber)
                        .build();

                manageSqlMapper.createRoom(room);
            }
        }
    }

    public List<ResidenceBuildingDto> getBuildings(int page) {
        return manageSqlMapper.findAllBuilding((page - 1) * PAGE_COUNT, PAGE_COUNT);
    }

    public List<ResidenceRoomTypeDto> getRoomTypes() {
        return manageSqlMapper.findAllRoomType();
    }

    public List<Map<String, Object>> getRooms(int buildingId) {
        return manageSqlMapper.findAllRoomByBuildingId(buildingId);
    }

    public void setRoomsType(int roomTypeId, List<Integer> roomIdList) {
        roomIdList.forEach(id -> {
            ResidenceRoomDto room = ResidenceRoomDto.builder()
                    .id(id)
                    .roomTypeId(roomTypeId)
                    .build();

            manageSqlMapper.updateRoomType(room);
        });
    }

    public void addApplicationSchedule(ResidenceApplicationScheduleDto applicationSchedule) {
        manageSqlMapper.createApplicationSchedule(applicationSchedule);
    }

    public List<ResidenceApplicationScheduleDto> getApplicationSchedules(int page) {
        return manageSqlMapper.findAllApplicationSchedule((page - 1) * PAGE_COUNT, PAGE_COUNT);
    }

    public int deleteApplicationSchedule(int id) {
        return manageSqlMapper.deleteApplicationScheduleById(id);
    }

    public void addApplicationRoom(ResidenceApplicationRoomDto applicationRoom) {
        manageSqlMapper.createApplicationRoom(applicationRoom);
    }

    public List<Map<String, Object>> getApplicationRooms() {
        return manageSqlMapper.findAllApplicationRooms();
    }

    public int deleteApplicationRoom(int id) {
        return manageSqlMapper.deleteApplicationRoomById(id);
    }

    public void addApplication(ResidenceApplicationDto application) {
        manageSqlMapper.createApplication(application);
    }

    public List<Map<String, Object>> getApplications(int year, String term, int roomTypeId, int page) {
        return manageSqlMapper.findAllApplications(year, term, roomTypeId, (page - 1) * PAGE_COUNT, PAGE_COUNT);
    }

    public Map<String, Object> getApplication(int id) {
        return manageSqlMapper.findApplicationById(id);
    }

    public int editApplication(ResidenceApplicationDto application) {
        return manageSqlMapper.updateApplication(application);
    }

    public int deleteApplication(int id) {
        return manageSqlMapper.deleteApplicationById(id);
    }
}
