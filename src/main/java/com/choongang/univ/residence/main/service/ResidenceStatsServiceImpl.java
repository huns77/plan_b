package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.ResidenceStatsDto;
import com.choongang.univ.residence.main.mapper.ResidenceStatsMapper;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ResidenceStatsServiceImpl {

    private final ResidenceStatsMapper residenceStatsMapper;

    public ResidenceStatsServiceImpl(ResidenceStatsMapper residenceStatsMapper) {
        this.residenceStatsMapper = residenceStatsMapper;
    }

    public ResidenceStatsDto getAllStats(Integer scheduleId) {
        ResidenceStatsDto stats = new ResidenceStatsDto();

        stats.setTotalBuildings(residenceStatsMapper.countAllBuildings());
        stats.setTotalRooms(residenceStatsMapper.countAllRooms());
        stats.setCumulativeResidents(residenceStatsMapper.countCumulativeResidents());
        stats.setTotalApplications(residenceStatsMapper.countAllApplications());

        stats.setApplicationStatus(
                convertToMap(residenceStatsMapper.findApplicationStatusCounts(scheduleId), "status", "count"));

        stats.setApplicationPassed(
                convertToMap(residenceStatsMapper.findApplicationPassedCounts(scheduleId), "status", "count"));

        stats.setGenderApplications(
                convertToMap(residenceStatsMapper.findGenderApplicationCounts(scheduleId), "gender", "count"));

        stats.setRoomTypeCounts(residenceStatsMapper.findRoomTypeCounts());
        stats.setBuildingRoomCounts(residenceStatsMapper.findBuildingRoomCounts());

        stats.setPaymentStatus(
                convertToMap(residenceStatsMapper.findPaymentStatusCounts(scheduleId), "status", "count"));

        stats.setTotalPaidAmount(residenceStatsMapper.sumAllPaidAmount());

        return stats;
    }

    public List<Map<String, Object>> getAllApplicationSchedules() {
        return residenceStatsMapper.findAllApplicationSchedules();
    }

    private Map<String, Integer> convertToMap(List<Map<String, Object>> data, String keyField, String valueField) {
        return data.stream()
                .collect(Collectors.toMap(
                        row -> (String) row.get(keyField),
                        row -> ((Long) row.get(valueField)).intValue(),
                        (existing, replacement) -> existing,
                        HashMap::new
                ));
    }
}