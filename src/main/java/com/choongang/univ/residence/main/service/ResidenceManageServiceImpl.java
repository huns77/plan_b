package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.*;
import com.choongang.univ.residence.main.mapper.ManageSqlMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class ResidenceManageServiceImpl {
    @Autowired
    private ManageSqlMapper manageSqlMapper;

    // TODO: 페이징
    private final int PAGE_COUNT = Integer.MAX_VALUE;

    public void addBuilding(ResidenceBuildingDto building) {
        manageSqlMapper.createBuilding(building);
        createRoomsForBuilding(building);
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

                manageSqlMapper.createRoom(room);
            }
        }
    }

    public List<ResidenceBuildingDto> getBuildings(int page) {
        return manageSqlMapper.findAllBuilding((page - 1) * PAGE_COUNT, PAGE_COUNT);
    }

    public List<ResidenceRoomTypeDto> getRoomTypes() {
        return manageSqlMapper.findAllRoomType("");
    }

    public List<ResidenceRoomTypeDto> getRoomTypes(String gender) {
        return manageSqlMapper.findAllRoomType(gender);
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

    public void addApplicationSchedule(ResidenceApplicationScheduleDto applicationSchedule) {
        manageSqlMapper.createApplicationSchedule(applicationSchedule);
    }

    public List<ResidenceApplicationScheduleDto> getApplicationSchedules(int page) {
        return manageSqlMapper.findAllApplicationSchedule((page - 1) * PAGE_COUNT, PAGE_COUNT);
    }

    public List<Integer> getApplicationScheduleYears() {
        return manageSqlMapper.findAllApplicationScheduleDistinctYear();
    }

    public int deleteApplicationSchedule(int id) {
        return manageSqlMapper.deleteApplicationScheduleById(id);
    }

    public void addRoomRecruit(ResidenceRoomRecruitDto applicationRoom) {
        manageSqlMapper.createRoomRecruit(applicationRoom);
    }

    public List<Map<String, Object>> getRoomRecruits() {
        return manageSqlMapper.findAllRoomRecruits();
    }

    public int deleteRoomRecruit(int id) {
        return manageSqlMapper.deleteRoomRecruitById(id);
    }

    public void addApplication(ResidenceApplicationDto application) {
        manageSqlMapper.createApplication(application);
    }

    public List<Map<String, Object>> getApplications(int year, String term, int scheduleId, int roomTypeId, String applicationStatus, int page) {
        return manageSqlMapper.findAllApplications(year, term, scheduleId, roomTypeId, applicationStatus, (page - 1) * PAGE_COUNT, PAGE_COUNT);
    }

    public Map<String, Object> getApplication(int id) {
        return manageSqlMapper.findApplicationById(id);
    }

    public int editApplication(ResidenceApplicationDto application) {
        return manageSqlMapper.updateApplication(application);
    }

    public int deleteApplication(int id) {
        return manageSqlMapper.deleteApplicationById(id);
    }

    public List<Map<String, Object>> getAllRoomByApplicationRoomId(int applicationScheduleId, int roomTypeId) {
        return manageSqlMapper.findAllRoomByApplicationScheduleIdAndRoomTypeId(applicationScheduleId, roomTypeId);
    }

    public List<Map<String, Object>> getAllRoomRecruitApplication(int applicationScheduleId, int roomTypeId) {
        return manageSqlMapper.findAllRoomRecruitApplicationByApplicationScheduleIdAndRoomTypeId(applicationScheduleId, roomTypeId);
    }

    public void addRoomAssignment(List<Map<String, Object>> assignments) {
        for (Map<String, Object> assignment : assignments) {
            int roomId = (int) assignment.get("roomId");
            List<Integer> applicationIds = (List<Integer>) assignment.get("applicationIds");

            for (Integer applicationId : applicationIds) {
                manageSqlMapper.createRoomAssignment(roomId, applicationId);
                manageSqlMapper.createPaymentHistory(applicationId);
            }
        }
    }

    public List<Map<String, Object>> getRoomAssignments(int year, String term, int scheduleId, int roomTypeId, int page) {
        return manageSqlMapper.findAllRoomAssignments(year, term, scheduleId, roomTypeId, (page - 1) * PAGE_COUNT, PAGE_COUNT);
    }

    public List<Map<String, Object>> getPayments(int year, String term, int scheduleId, int roomTypeId, int page) {
        return manageSqlMapper.findAllPaymentHistories(year, term, scheduleId, roomTypeId, (page - 1) * PAGE_COUNT, PAGE_COUNT);
    }

    @Transactional
    public void editPayments(List<ResidencePaymentHistoryDto> payments) {
        for (ResidencePaymentHistoryDto payment : payments) {
            editPayment(payment);
            addResidenceStudent(payment.getId());
        }
    }

    public int editPayment(ResidencePaymentHistoryDto payment) {
        return manageSqlMapper.updatePaymentHistory(payment);
    }

    public void addResidenceStudent(int paymentHistoryId) {
        manageSqlMapper.createResidenceStudent(paymentHistoryId);
    }
}
