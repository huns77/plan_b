package com.choongang.univ.residence.main.mapper;

import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceBuildingImageDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomTypeDto;
import com.choongang.univ.residence.main.dto.ResidenceSpaceDto;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ResidenceFacilityMapper {
    public void createBuilding(ResidenceBuildingDto building);

    public void createBuildingImage(ResidenceBuildingImageDto buildingImage);

    public List<ResidenceBuildingImageDto> findBuildingImagesByBuildingId();

    public int countBuildings();

    public List<ResidenceBuildingDto> findAllBuilding(
            @Param("index") int index,
            @Param("limit") int limit
    );

    public void createRoom(ResidenceRoomDto room);

    public void updateRoomType(ResidenceRoomDto room);

    public void createSpace(ResidenceSpaceDto space);

    public List<ResidenceSpaceDto> findAllSpaces();

    public ResidenceSpaceDto findSpaceById(int id);

    public List<Map<String, Object>> findAllRoomByBuildingId(int buildingId);

    public List<ResidenceRoomTypeDto> findAllRoomType(String gender);
}
