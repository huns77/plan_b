package com.choongang.univ.residence.main.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface ResidenceStatsMapper {
    int countAllBuildings();

    int countAllRooms();

    int countCumulativeResidents();

    int countAllApplications();

    List<Map<String, Object>> findApplicationStatusCounts(Integer scheduleId);

    List<Map<String, Object>> findApplicationPassedCounts(Integer scheduleId);

    List<Map<String, Object>> findGenderApplicationCounts(Integer scheduleId);

    List<Map<String, Object>> findRoomTypeCounts();

    int countAvailableRooms(Integer scheduleId);

    List<Map<String, Object>> findBuildingRoomCounts();

    List<Map<String, Object>> findPaymentStatusCounts(Integer scheduleId);

    Long sumAllPaidAmount();

    List<Map<String, Object>> findAllApplicationSchedules();
}