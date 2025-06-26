package com.choongang.univ.residence.main.mapper;

import com.choongang.univ.residence.main.dto.search.ResidenceRoomAssignmentSearchDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ResidenceAssignmentMapper {
    public void createRoomAssignment(
            @Param("roomId") int roomId,
            @Param("applicationId") int applicationId);

    public int countAllRoomAssignments(ResidenceRoomAssignmentSearchDto searchDto);

    public List<ResidenceRoomAssignmentSearchDto> findAllRoomAssignments(ResidenceRoomAssignmentSearchDto searchDto);

    public int updateRoomAssignmentDate(int paymentHistoryId);

    public int deleteRoomAssignment(int applicationId);

    public void createResidenceStudent(int paymentHistoryId);
}
