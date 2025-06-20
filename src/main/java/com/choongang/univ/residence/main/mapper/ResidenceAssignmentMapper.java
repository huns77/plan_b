package com.choongang.univ.residence.main.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface ResidenceAssignmentMapper {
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
    
    public void createResidenceStudent(int paymentHistoryId);
}
