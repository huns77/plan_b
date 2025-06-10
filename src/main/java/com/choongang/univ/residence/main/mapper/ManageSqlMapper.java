package com.choongang.univ.residence.main.mapper;

import com.choongang.univ.residence.main.dto.ResidenceBuildingDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ManageSqlMapper {
    public void createBuilding(ResidenceBuildingDto building);

    public void createBuildingImage();

    public void createRoom(ResidenceRoomDto room);

    public List<ResidenceBuildingDto> findAllBuilding(
            @Param("index") int index,
            @Param("limit") int limit
    );
}
