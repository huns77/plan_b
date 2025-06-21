package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomTypeDto;
import com.choongang.univ.residence.main.mapper.ResidenceFacilityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ResidenceFacilityServiceImpl {
    @Autowired
    private ResidenceFacilityMapper facilityMapper;

    public static final int PAGE_COUNT = 10;

    public void addBuilding(ResidenceBuildingDto building) {
        facilityMapper.createBuilding(building);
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

                facilityMapper.createRoom(room);
            }
        }
    }

    public int countBuildings() {
        return facilityMapper.countBuildings();
    }

    public List<ResidenceBuildingDto> getBuildings(int page) {
        return facilityMapper.findAllBuilding((page - 1) * PAGE_COUNT, PAGE_COUNT);
    }

    public List<ResidenceRoomTypeDto> getRoomTypes() {
        return facilityMapper.findAllRoomType(null);
    }

    public List<ResidenceRoomTypeDto> getRoomTypes(String gender) {
        return facilityMapper.findAllRoomType(gender);
    }

    public List<Map<String, Object>> getRooms(int buildingId) {
        return facilityMapper.findAllRoomByBuildingId(buildingId);
    }

    public void setRoomsType(int roomTypeId, List<Integer> roomIdList) {
        roomIdList.forEach(id -> {
            ResidenceRoomDto room = ResidenceRoomDto.builder()
                    .id(id)
                    .roomTypeId(roomTypeId)
                    .build();

            facilityMapper.updateRoomType(room);
        });
    }
}
