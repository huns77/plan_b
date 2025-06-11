package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomTypeDto;
import com.choongang.univ.residence.main.mapper.ManageSqlMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ResidenceManageServiceImpl {
    @Autowired
    private ManageSqlMapper manageSqlMapper;

    private final int PAGE_COUNT = 10000;

    public void assignBuilding(ResidenceBuildingDto building) {
        manageSqlMapper.createBuilding(building);

        // [1, 2, 4] = 1층에는 방이 1개, 2층에는 방이 2개, 3층에는 방이 4개
        List<Integer> floorRoomCounts = building.getFloorRoomCounts();
        for (int floors = 0; floors < floorRoomCounts.size(); floors++) {

            for (int number = 0; number < floorRoomCounts.get(floors); number++) {
                ResidenceRoomDto room = ResidenceRoomDto.builder()
                        .buildingId(building.getId())
                        .number(100 * (floors + 1) + number + 1)
                        .floors(floors + 1)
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
}
