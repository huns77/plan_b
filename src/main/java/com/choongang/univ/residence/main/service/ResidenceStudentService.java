package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.common.ResidencePageResponseDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationFormDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationScheduleDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationScheduleRoomTypeDto;
import com.choongang.univ.residence.main.dto.student.ResidencePaginationParamsDto;
import com.choongang.univ.residence.main.mapper.ResidenceStudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    /**
     * 특정 모집 방(room_recruit)의 상세 정보를 조회합니다.
     *
     * @param roomRecruitId 모집 방 ID
     * @return 모집 방 상세 정보 DTO
     */
    public ResidenceApplicationScheduleRoomTypeDto getRoomRecruitDetail(Integer roomRecruitId) {
        return residenceStudentMapper.findRoomRecruitById(roomRecruitId);
    }

    /**
     * 학생의 기숙사 입사 신청을 처리합니다.
     * 포트폴리오 목적상 모든 모집 일정에 대해 자유롭게 신청 가능합니다.
     *
     * @param roomRecruitId 신청할 모집 방 ID
     * @param studentId     신청하는 학생 ID (로그인된 학생 정보에서 가져올 예정)
     * @param formDto       신청 폼 데이터 (주소, 요구사항, GPA 등)
     * @return 신청 성공 여부 (true: 성공, false: 실패 - 이 경우 유효하지 않은 roomRecruitId)
     */
    @Transactional // 트랜잭션 적용
    public boolean submitApplication(Integer roomRecruitId, Integer studentId, ResidenceApplicationFormDto formDto) {
        // 유효한 roomRecruitId인지 확인
        ResidenceApplicationScheduleRoomTypeDto roomRecruitDetail = residenceStudentMapper.findRoomRecruitById(roomRecruitId);
        if (roomRecruitDetail == null) {
            return false; // 유효하지 않은 모집 방 ID
        }

        // 신청 정보 DTO 생성
        ResidenceApplicationDto application = new ResidenceApplicationDto();
        application.setStudentId(studentId);
        application.setRoomRecruitId(roomRecruitId);
        application.setAddress(formDto.getAddress());
        application.setRequirement(formDto.getRequirement());
        application.setGpa(formDto.getGpa());
        // applicationStatus, applicationPassed, gpaScore 등은 DDL default 또는 로직에 따라 설정

        // 데이터베이스에 신청 정보 저장
        residenceStudentMapper.insertApplication(application);

        return true; // 신청 성공
    }
}