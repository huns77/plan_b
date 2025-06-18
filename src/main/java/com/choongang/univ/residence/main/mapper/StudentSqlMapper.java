package com.choongang.univ.residence.main.mapper;

import java.util.List;
import java.util.Map;

import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.residence.main.dto.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface StudentSqlMapper {

    public List<ResidenceBuildingDto> findAllBuildings();

    public List<ResidenceRoomTypeDto> findAllRooms();

    public List<ResidenceSpaceDto> findAllSpaces();

    public List<ResidenceRoomDto> findAllRoomsByBuildingId(int buildingId);

    public void createApplication(ResidenceApplicationDto residenceApplicationDto);



    public List<ResidenceRoomDto> findAllRoomsByBuildingIdStudent(int buildingId);





    public List<Map<String, Object>> findAllRoomRecruits(int studentId);

    public List<Map<String, Object>> findAllCancelableApplications(int studentId);

    public void createApplicationCancel(ResidenceApplicationCancelDto applicationCancel);
}
