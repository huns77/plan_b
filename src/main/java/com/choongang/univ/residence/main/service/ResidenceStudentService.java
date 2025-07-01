package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.common.ResidencePageResponseDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationFormDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationHistoryDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationScheduleDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationScheduleRoomTypeDto;
import com.choongang.univ.residence.main.dto.student.ResidencePaginationParamsDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationCancelDto;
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

    public ResidencePageResponseDto<Map<String, Object>> getAllSchedulesWithRoomTypes(
            ResidencePaginationParamsDto params, Integer studentId, String studentGender) {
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
        if (!scheduleIds.isEmpty()) {
            allRoomRecruitsForPage = residenceStudentMapper.findRoomRecruitsByScheduleIds(scheduleIds);
        }

        // 5. 조회된 방 종류 정보를 모집 일정 ID 기준으로 그룹화
        Map<Integer, List<ResidenceApplicationScheduleRoomTypeDto>> groupedRoomRecruits = allRoomRecruitsForPage.stream()
                .collect(Collectors.groupingBy(ResidenceApplicationScheduleRoomTypeDto::getScheduleId));

        // 6. 각 모집 일정에 방 종류 정보를 통합하여 최종 결과 목록 생성
        List<Map<String, Object>> finalResultContent = new ArrayList<>();
        for (ResidenceApplicationScheduleDto schedule : paginatedSchedules) {
            Map<String, Object> scheduleMap = new HashMap<>();
            scheduleMap.put("schedule", schedule);

            List<Map<String, Object>> roomTypesWithFlags = new ArrayList<>();
            List<ResidenceApplicationScheduleRoomTypeDto> currentScheduleRoomTypes = groupedRoomRecruits.getOrDefault(schedule.getId(), new ArrayList<>());

            for (ResidenceApplicationScheduleRoomTypeDto roomType : currentScheduleRoomTypes) {
                Map<String, Object> roomTypeMap = new HashMap<>();
                roomTypeMap.put("id", roomType.getId());
                roomTypeMap.put("scheduleId", roomType.getScheduleId());
                roomTypeMap.put("scheduleName", roomType.getScheduleName());
                roomTypeMap.put("year", roomType.getYear());
                roomTypeMap.put("term", roomType.getTerm());
                roomTypeMap.put("applicationStartDate", roomType.getApplicationStartDate());
                roomTypeMap.put("applicationEndDate", roomType.getApplicationEndDate());
                roomTypeMap.put("stayStartDate", roomType.getStayStartDate());
                roomTypeMap.put("stayEndDate", roomType.getStayEndDate());
                roomTypeMap.put("roomTypeId", roomType.getRoomTypeId());
                roomTypeMap.put("capacity", roomType.getCapacity());
                roomTypeMap.put("gender", roomType.getGender());
                roomTypeMap.put("roomSize", roomType.getRoomSize());
                roomTypeMap.put("roomContent", roomType.getRoomContent());
                roomTypeMap.put("fee", roomType.getFee());

                boolean genderMismatch = false;
                if (studentGender != null && roomType.getGender() != null) {
                    if (!roomType.getGender().equals("N/A") && !roomType.getGender().equals("null") && !roomType.getGender().equals(studentGender)) {
                        genderMismatch = true;
                    }
                }
                roomTypeMap.put("genderMismatch", genderMismatch);

                boolean alreadyApplied = false;
                if (studentId != null) {
                    int existingApplicationCount = residenceStudentMapper.countExistingApplication(studentId, roomType.getId());
                    if (existingApplicationCount > 0) {
                        alreadyApplied = true;
                    }
                }
                roomTypeMap.put("alreadyApplied", alreadyApplied);

                roomTypesWithFlags.add(roomTypeMap);
            }
            scheduleMap.put("roomTypes", roomTypesWithFlags);

            finalResultContent.add(scheduleMap);
        }

        return new ResidencePageResponseDto<>(finalResultContent, totalCount, params.getPage(), params.getPageSize());
    }

    public ResidenceApplicationScheduleRoomTypeDto getRoomRecruitDetail(Integer roomRecruitId) {
        return residenceStudentMapper.findRoomRecruitById(roomRecruitId);
    }

    @Transactional
    public boolean submitApplication(Integer roomRecruitId, Integer studentId, ResidenceApplicationFormDto formDto) {
        ResidenceApplicationScheduleRoomTypeDto roomRecruitDetail = residenceStudentMapper.findRoomRecruitById(roomRecruitId);
        if (roomRecruitDetail == null) {
            return false;
        }

        ResidenceApplicationDto application = new ResidenceApplicationDto();
        application.setStudentId(studentId);
        application.setRoomRecruitId(roomRecruitId);
        application.setAddress(formDto.getAddress());
        application.setRequirement(formDto.getRequirement());
        application.setGpa(formDto.getGpa());

        residenceStudentMapper.insertApplication(application);

        return true;
    }

    public List<ResidenceApplicationHistoryDto> getApplicationHistoryByStudentId(Integer studentId) {
        return residenceStudentMapper.findApplicationHistoryByStudentId(studentId);
    }

    /**
     * 학생의 기숙사 신청 취소를 요청합니다.
     * 취소 조건: 이미 취소되지 않았고, (아직 합격하지 않았거나 || 합격했더라도 납부하지 않은 경우)
     * 또한, 이미 '대기' 상태의 취소 요청이 없는 경우에만 새 요청을 생성합니다.
     *
     * @param applicationId 취소할 신청 ID
     * @param studentId     취소 요청을 하는 학생 ID
     * @return 취소 요청 성공 여부 (true: 요청 성공, false: 요청 실패 또는 이미 요청 대기 중)
     */
    @Transactional
    public boolean cancelApplication(Integer applicationId, Integer studentId) {
        // 1. 신청 정보 조회 (취소 검증을 위해 필요)
        ResidenceApplicationHistoryDto application = residenceStudentMapper.findApplicationHistoryById(applicationId);

        // 2. 신청이 유효한지, 그리고 요청한 학생의 신청인지 확인
        if (application == null || !application.getStudentId().equals(studentId)) {
            return false; // 신청이 존재하지 않거나, 다른 학생의 신청임
        }

        // 3. 취소 요청 가능 조건 확인
        // - 이미 '취소' 상태가 아닐 것
        // - '합격' 상태이더라도 납부가 'Y' (납부 완료) 상태가 아닐 것
        boolean isAlreadyCanceled = "취소".equals(application.getApplicationPassed());
        boolean isAcceptedAndPaid = "합격".equals(application.getApplicationPassed()) && "Y".equals(application.getPaid());

        if (isAlreadyCanceled || isAcceptedAndPaid) {
            return false; // 이미 취소되었거나, 합격 후 납부 완료 상태이므로 취소 불가
        }

        // 4. 이미 '대기' 상태의 취소 요청이 있는지 확인
        ResidenceApplicationCancelDto existingPendingCancelRequest =
                residenceStudentMapper.findPendingCancellationRequestByApplicationId(applicationId);

        if (existingPendingCancelRequest != null) {
            return false; // 이미 '대기' 상태의 취소 요청이 존재함 (중복 요청 방지)
        }

        // 5. 신청 취소 내역 기록 (상태는 '대기'로)
        ResidenceApplicationCancelDto cancelDto = new ResidenceApplicationCancelDto();
        cancelDto.setApplicationId(applicationId);
        cancelDto.setStatus("대기"); // DDL 기본값이 '대기'이지만 명시적으로 설정
        cancelDto.setReason("학생 요청에 의한 취소"); // 기본 취소 사유
        residenceStudentMapper.insertApplicationCancel(cancelDto);

        // 중요: 이제 신청 상태(residence_application.application_status/passed)를 여기서 직접 '취소'로 업데이트하지 않습니다.
        // 이는 관리자가 residence_application_cancel의 '대기' 요청을 '승인'했을 때 처리됩니다.

        return true; // 취소 요청 성공
    }
}