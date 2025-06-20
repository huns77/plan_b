package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.*;
import com.choongang.univ.residence.main.dto.search.ResidenceApplicationCancelSearchDto;
import com.choongang.univ.residence.main.dto.search.ResidencePaymentHistorySearchDto;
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
    private final int PAGE_COUNT = 10;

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

    public ResidenceArticleDto getArticleByCategoryId(int categoryId) {
        return manageSqlMapper.findArticleByCategoryId(categoryId);
    }

    public void createArticle(ResidenceArticleDto residenceArticleDto) {
        manageSqlMapper.createArticle(residenceArticleDto);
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

    public int countPayments(ResidencePaymentHistorySearchDto searchDto) {
        return manageSqlMapper.countAllPaymentHistories(searchDto);
    }

    public List<Map<String, Object>> getPayments(ResidencePaymentHistorySearchDto searchDto, int page) {
        searchDto.setIndex((page - 1) * PAGE_COUNT);
        searchDto.setLimit(PAGE_COUNT);
        return manageSqlMapper.findAllPaymentHistories(searchDto);
    }

    @Transactional
    public void completePaymentAndRegisterStudent(List<ResidencePaymentHistoryDto> payments) {
        for (ResidencePaymentHistoryDto payment : payments) {
            processSinglePaymentAndRegistration(payment);
        }
    }

    public void processSinglePaymentAndRegistration(ResidencePaymentHistoryDto payment) {
        // 결제 내역 업데이트 (실제론 여기에 결제 작업이 들어가야함)
        manageSqlMapper.updatePaymentHistory(payment);

        // 학생 등록
        manageSqlMapper.createResidenceStudent(payment.getId());
    }

    public int countApplicationCancels(ResidenceApplicationCancelSearchDto searchDto) {
        log.info(searchDto.toString());
        return manageSqlMapper.countAllApplicationCancels(searchDto);
    }

    public List<Map<String, Object>> getApplicationCancels(ResidenceApplicationCancelSearchDto searchDto, int page) {
        searchDto.setIndex((page - 1) * PAGE_COUNT);
        searchDto.setLimit(PAGE_COUNT);
        return manageSqlMapper.findAllApplicationCancels(searchDto);
    }

    @Transactional
    public void doApplicationCancels(List<ResidenceApplicationCancelDto> cancels) {
        for (ResidenceApplicationCancelDto cancel : cancels) {
            processSingleApplicationCancel(cancel);
        }
    }

    public void processSingleApplicationCancel(ResidenceApplicationCancelDto cancel) {
        int applicationId = manageSqlMapper.findApplicationIdByApplicationCancelId(cancel.getId());

        // 입사신청 취소시 그에 해당하는 데이터도 제거 되어야함 (납부내역, 방배정)
        manageSqlMapper.deletePaymentHistoryByApplicationId(applicationId);
        manageSqlMapper.deleteRoomAssignment(applicationId);

        // TODO: 입사신청 내역 삭제를 어떻게 처리할지?
        // 입사신청 내역은 실제로 삭제하지 않아야 문제가 안생김 (조인 불가능)
        // manageSqlMapper.deleteApplicationById(applicationId);

        manageSqlMapper.updateApplicationCancel(cancel);
    }
}
