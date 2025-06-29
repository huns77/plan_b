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
                residenceStatsMapper.findApplicationStatusCounts(scheduleId).stream()
                        .collect(Collectors.toMap(
                                row -> (String) row.get("status"),
                                row -> ((Long) row.get("count")).intValue(),
                                (existing, replacement) -> existing,
                                HashMap::new
                        ))
        );

        stats.setApplicationPassed(
                residenceStatsMapper.findApplicationPassedCounts(scheduleId).stream()
                        .collect(Collectors.toMap(
                                row -> (String) row.get("status"),
                                row -> ((Long) row.get("count")).intValue(),
                                (existing, replacement) -> existing,
                                HashMap::new
                        ))
        );

        stats.setGenderApplications(
                residenceStatsMapper.findGenderApplicationCounts(scheduleId).stream()
                        .collect(Collectors.toMap(
                                row -> (String) row.get("gender"),
                                row -> ((Long) row.get("count")).intValue(),
                                (existing, replacement) -> existing,
                                HashMap::new
                        ))
        );

        stats.setRoomTypeCounts(residenceStatsMapper.findRoomTypeCounts());
        stats.setBuildingRoomCounts(residenceStatsMapper.findBuildingRoomCounts());

        stats.setAvailableRooms(residenceStatsMapper.countAvailableRooms(scheduleId));

        stats.setPaymentStatus(
                residenceStatsMapper.findPaymentStatusCounts(scheduleId).stream()
                        .collect(Collectors.toMap(
                                row -> (String) row.get("status"),
                                row -> ((Long) row.get("count")).intValue(),
                                (existing, replacement) -> existing,
                                HashMap::new
                        ))
        );

        stats.setTotalPaidAmount(residenceStatsMapper.sumAllPaidAmount());
        return stats;
    }

    public List<Map<String, Object>> getAllApplicationSchedules() {
        return residenceStatsMapper.findAllApplicationSchedules();
    }
}