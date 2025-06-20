package com.choongang.univ.residence.main.mapper;

import com.choongang.univ.residence.main.dto.ResidenceApplicationDto;
import com.choongang.univ.residence.main.dto.ResidenceApplicationScheduleDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomRecruitDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ResidenceApplicationMapper {

    public void createApplicationSchedule(ResidenceApplicationScheduleDto applicationSchedule);

    public List<ResidenceApplicationScheduleDto> findAllApplicationSchedule(
            @Param("index") int index,
            @Param("limit") int limit);

    public List<Integer> findAllApplicationScheduleDistinctYear();

    public int deleteApplicationScheduleById(int id);

    public void createRoomRecruit(ResidenceRoomRecruitDto applicationRoom);

    public List<Map<String, Object>> findAllRoomRecruits();

    public int deleteRoomRecruitById(int id);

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
}
