package com.choongang.univ.residence.main.mapper;

import com.choongang.univ.residence.main.dto.ResidenceApplicationDto;
import com.choongang.univ.residence.main.dto.ResidenceApplicationScheduleDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomRecruitDto;
import com.choongang.univ.residence.main.dto.search.ResidenceApplicationSearchDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ResidenceApplicationMapper {

    public void createApplicationSchedule(ResidenceApplicationScheduleDto applicationSchedule);

    public int countApplicationSchedule();

    public List<ResidenceApplicationScheduleDto> findAllApplicationSchedule(
            @Param("index") int index,
            @Param("limit") int limit);

    public List<Integer> findAllApplicationScheduleDistinctYear();

    public int deleteApplicationScheduleById(int id);

    public void createRoomRecruit(ResidenceRoomRecruitDto applicationRoom);

    public int countRoomRecruit();

    public List<Map<String, Object>> findAllRoomRecruits(
            @Param("index") int index,
            @Param("limit") int limit);

    public int deleteRoomRecruitById(int id);

    public int countApplications(ResidenceApplicationSearchDto searchDto);

    public List<ResidenceApplicationSearchDto> findAllApplications(ResidenceApplicationSearchDto searchDto);

    public Map<String, Object> findApplicationById(int id);

    public int findApplicationIdByApplicationCancelId(int applicationCancelId);

    public int updateApplication(ResidenceApplicationDto application);

    public List<Map<String, Object>> findAllRoomByApplicationScheduleIdAndRoomTypeId(
            @Param("applicationScheduleId") int applicationScheduleId,
            @Param("roomTypeId") int roomTypeId);

    public List<Map<String, Object>> findAllRoomRecruitApplicationByApplicationScheduleIdAndRoomTypeId(
            @Param("applicationScheduleId") int applicationScheduleId,
            @Param("roomTypeId") int roomTypeId);
}
