package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.search.ResidenceRoomAssignmentSearchDto;
import com.choongang.univ.residence.main.mapper.ResidenceAssignmentMapper;
import com.choongang.univ.residence.main.mapper.ResidencePaymentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ResidenceAssignmentServiceImpl {
    @Autowired
    private ResidenceAssignmentMapper assignmentMapper;

    @Autowired
    private ResidencePaymentMapper paymentMapper;

    public static final int PAGE_COUNT = 10;

    public void addRoomAssignment(List<Map<String, Object>> assignments) {
        for (Map<String, Object> assignment : assignments) {
            int roomId = (int) assignment.get("roomId");
            List<Integer> applicationIds = (List<Integer>) assignment.get("applicationIds");

            for (Integer applicationId : applicationIds) {
                assignmentMapper.createRoomAssignment(roomId, applicationId);
                paymentMapper.createPaymentHistory(applicationId);
            }
        }
    }

    public int countRoomAssignments(ResidenceRoomAssignmentSearchDto searchDto) {
        return assignmentMapper.countAllRoomAssignments(searchDto);
    }

    public List<ResidenceRoomAssignmentSearchDto> getRoomAssignments(ResidenceRoomAssignmentSearchDto searchDto, int page) {
        searchDto.setIndex((page - 1) * PAGE_COUNT);
        searchDto.setLimit(PAGE_COUNT);
        return assignmentMapper.findAllRoomAssignments(searchDto);
    }
}
