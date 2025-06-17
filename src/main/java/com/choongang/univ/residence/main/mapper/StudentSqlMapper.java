package com.choongang.univ.residence.main.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.residence.main.dto.ResidenceApplicationDto;
import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomTypeDto;
import com.choongang.univ.residence.main.dto.ResidenceSpaceDto;

@Mapper
public interface StudentSqlMapper {

    public List<ResidenceBuildingDto> findAllBuildings();

    public List<Map<String, Object>> findAllRoomsByBuildingId(int buildingId);

    public List<ResidenceRoomTypeDto> findAllRooms();

    public List<ResidenceSpaceDto> findAllSpaces();

    public void createApplication(ResidenceApplicationDto residenceApplicationDto);

}
