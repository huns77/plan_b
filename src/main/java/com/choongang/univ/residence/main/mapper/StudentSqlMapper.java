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

    public void createApplication(ResidenceApplicationDto residenceApplicationDto);



    public List<ResidenceRoomDto> findAllRoomsByBuildingIdStudent(int buildingId);





    public Double findLatestGpaByStudentId(int studentId);

    public List<Map<String, Object>> findAllRoomRecruits(int studentId);

    public List<Map<String, Object>> findAllCancelableApplicationsByStudentId(int studentId);

    public void createApplicationCancel(ResidenceApplicationCancelDto applicationCancel);

    public Map<String, Object> findRecentRoomAssignmentByStudentId(int studentId);

    // 위의 메서드랑 목적이 사실상 비슷함 (임시)
    public Map<String, Object> findLatestRoomInfoByStudentId(int studentId);
}
