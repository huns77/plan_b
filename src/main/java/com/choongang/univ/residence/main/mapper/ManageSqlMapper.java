package com.choongang.univ.residence.main.mapper;

import com.choongang.univ.residence.main.dto.*;
import com.choongang.univ.residence.main.dto.search.ResidenceApplicationCancelSearchDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Mapper
public interface ManageSqlMapper {
    public void createBuilding(ResidenceBuildingDto building);

    public ResidenceArticleDto findArticleByCategoryId(int categoryId);

    
    public void createBuildingImage();

    public void createRoom(ResidenceRoomDto room);

    public void updateRoomType(ResidenceRoomDto room);

    public List<ResidenceBuildingDto> findAllBuilding(
            @Param("index") int index,
            @Param("limit") int limit
    );


    public List<Map<String, Object>> findAllRoomByBuildingId(int buildingId);

    public List<ResidenceRoomTypeDto> findAllRoomType(String gender);

    public void createApplicationSchedule(ResidenceApplicationScheduleDto applicationSchedule);

    public List<ResidenceApplicationScheduleDto> findAllApplicationSchedule(
            @Param("index") int index,
            @Param("limit") int limit);

    public List<Integer> findAllApplicationScheduleDistinctYear();

    public int deleteApplicationScheduleById(int id);

    public void createRoomRecruit(ResidenceRoomRecruitDto applicationRoom);

    public List<Map<String, Object>> findAllRoomRecruits();

    public int deleteRoomRecruitById(int id);
    
    public void createArticle(ResidenceArticleDto residenceArticleDto);

    public void createApplication(ResidenceApplicationDto application);

    public List<Map<String, Object>> findAllApplications(
            @Param("year") int year,
            @Param("term") String term,
            @Param("scheduleId") int scheduleId,
            @Param("roomTypeId") int roomTypeId,
            @Param("applicationStatus") String applicationStatus,
            @Param("index") int index,
            @Param("limit") int limit);

    public Map<String, Object> findApplicationById(int id);

    public int findApplicationIdByApplicationCancelId(int applicationCancelId);

    public int updateApplication(ResidenceApplicationDto application);

    public int deleteApplicationById(int id);

    public List<Map<String, Object>> findAllRoomByApplicationScheduleIdAndRoomTypeId(
            @Param("applicationScheduleId") int applicationScheduleId,
            @Param("roomTypeId") int roomTypeId);

    public List<Map<String, Object>> findAllRoomRecruitApplicationByApplicationScheduleIdAndRoomTypeId(
            @Param("applicationScheduleId") int applicationScheduleId,
            @Param("roomTypeId") int roomTypeId);

    public void createRoomAssignment(
            @Param("roomId") int roomId,
            @Param("applicationId") int applicationId);

    public List<Map<String, Object>> findAllRoomAssignments(
            @Param("year") int year,
            @Param("term") String term,
            @Param("scheduleId") int scheduleId,
            @Param("roomTypeId") int roomTypeId,
            @Param("index") int index,
            @Param("limit") int limit);

    public int deleteRoomAssignment(int applicationId);

    public void createPaymentHistory(int applicationId);

    public List<Map<String, Object>> findAllPaymentHistories(
            @Param("year") int year,
            @Param("term") String term,
            @Param("scheduleId") int scheduleId,
            @Param("roomTypeId") int roomTypeId,
            @Param("index") int index,
            @Param("limit") int limit);

    public int updatePaymentHistory(ResidencePaymentHistoryDto paymentHistory);

    public int deletePaymentHistoryByApplicationId(int applicationId);

    public void createResidenceStudent(int paymentHistoryId);

    public int countAllApplicationCancels(ResidenceApplicationCancelSearchDto searchDto);

    public List<Map<String, Object>> findAllApplicationCancels(
            ResidenceApplicationCancelSearchDto searchDto);

    public int updateApplicationCancel(ResidenceApplicationCancelDto cancelDto);
}
