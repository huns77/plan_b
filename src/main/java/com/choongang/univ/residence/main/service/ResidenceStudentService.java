// src/main/java/com/choongang/univ/residence/main/service/ResidenceStudentService.java

package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.common.ResidencePageResponseDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationScheduleDto; // 추가
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationScheduleRoomTypeDto;
import com.choongang.univ.residence.main.dto.student.ResidencePaginationParamsDto;
import com.choongang.univ.residence.main.mapper.ResidenceStudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ResidenceStudentService {

    @Autowired
    private ResidenceStudentMapper residenceStudentMapper;

    public ResidencePageResponseDto<Map<String, Object>> getAllSchedulesWithRoomTypes(ResidencePaginationParamsDto params) {
        // 1. 전체 모집 일정 수 조회
        int totalCount = residenceStudentMapper.countAllSchedules();

        // 2. 현재 페이지의 모집 일정 목록만 조회
        List<ResidenceApplicationScheduleDto> paginatedSchedules = residenceStudentMapper.findAllSchedulesPaginated(params);

        // 3. 현재 페이지에 있는 모집 일정들의 ID 목록 추출
        List<Integer> scheduleIds = paginatedSchedules.stream()
                .map(ResidenceApplicationScheduleDto::getId)
                .collect(Collectors.toList());

        // 4. 추출된 ID 목록을 사용하여 해당 모집 일정들에 속하는 모든 방 종류 정보 조회
        List<ResidenceApplicationScheduleRoomTypeDto> allRoomRecruitsForPage = new ArrayList<>();
        if (!scheduleIds.isEmpty()) { // ID 목록이 비어있지 않은 경우에만 쿼리 실행
            allRoomRecruitsForPage = residenceStudentMapper.findRoomRecruitsByScheduleIds(scheduleIds);
        }

        // 5. 조회된 방 종류 정보를 모집 일정 ID 기준으로 그룹화
        Map<Integer, List<ResidenceApplicationScheduleRoomTypeDto>> groupedRoomRecruits = allRoomRecruitsForPage.stream()
                .collect(Collectors.groupingBy(ResidenceApplicationScheduleRoomTypeDto::getScheduleId));

        // 6. 각 모집 일정에 방 종류 정보를 통합하여 최종 결과 목록 생성
        List<Map<String, Object>> finalResultContent = new ArrayList<>();
        for (ResidenceApplicationScheduleDto schedule : paginatedSchedules) {
            Map<String, Object> scheduleMap = new HashMap<>();
            scheduleMap.put("schedule", schedule); // 모집 일정 정보
            scheduleMap.put("roomTypes", groupedRoomRecruits.getOrDefault(schedule.getId(), new ArrayList<>())); // 해당 일정의 방 종류 리스트

            finalResultContent.add(scheduleMap);
        }

        // 7. 페이지 응답 DTO 생성 및 반환
        return new ResidencePageResponseDto<>(finalResultContent, totalCount, params.getPage(), params.getPageSize());
    }
}