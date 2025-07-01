package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceBuildingImageDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomTypeDto;
import com.choongang.univ.residence.main.dto.ResidenceSpaceDto;
import com.choongang.univ.residence.main.mapper.ResidenceFacilityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@Service
public class ResidenceFacilityServiceImpl {
    @Autowired
    private ResidenceFacilityMapper facilityMapper;

    @Autowired
    private ResidenceFileServiceImpl fileService;

    public static final int PAGE_COUNT = 5;

    @Transactional
    public void addBuilding(ResidenceBuildingDto building, List<MultipartFile> uploadFiles) {
        facilityMapper.createBuilding(building);
        createRoomsForBuilding(building);
        createImagesForBuilding(building, uploadFiles);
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

    private void createImagesForBuilding(ResidenceBuildingDto building, List<MultipartFile> uploadFiles) {
        List<String> imagePaths = fileService.saveImages(uploadFiles);

        for (String path : imagePaths) {
            if (path == null) {
                continue;
            }

            ResidenceBuildingImageDto image = ResidenceBuildingImageDto.builder()
                    .buildingId(building.getId())
                    .imageLoc(path)
                    .build();

            facilityMapper.createBuildingImage(image);
        }
    }

    public int countBuildings() {
        return facilityMapper.countBuildings();
    }

    public List<ResidenceBuildingDto> getBuildings() {
        return facilityMapper.findAllBuilding(0, Integer.MAX_VALUE);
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

    public void createSpace(ResidenceSpaceDto residenceSpaceDto) {
        facilityMapper.createSpace(residenceSpaceDto);
    }

    public List<ResidenceSpaceDto> findAllSpaces() {
        return facilityMapper.findAllSpaces();
    }

    public ResidenceSpaceDto findSpaceById(int id) {
        return facilityMapper.findSpaceById(id);
    }
}
