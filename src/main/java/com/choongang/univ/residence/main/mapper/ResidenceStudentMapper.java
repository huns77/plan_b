package com.choongang.univ.residence.main.mapper;

import com.choongang.univ.residence.main.dto.student.ResidenceApplicationDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationHistoryDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationScheduleDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationScheduleRoomTypeDto;
import com.choongang.univ.residence.main.dto.student.ResidencePaginationParamsDto;
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationCancelDto; // 새로 추가
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ResidenceStudentMapper {

    // 페이지네이션 적용된 모집 일정 목록만 조회
    List<ResidenceApplicationScheduleDto> findAllSchedulesPaginated(ResidencePaginationParamsDto params);

    // 전체 모집 일정 수 조회
    int countAllSchedules();

    // 특정 모집 일정 ID 목록에 해당하는 모든 방 모집 정보 조회
    List<ResidenceApplicationScheduleRoomTypeDto> findRoomRecruitsByScheduleIds(List<Integer> scheduleIds);

    // 특정 roomRecruitId에 해당하는 방 상세 정보 조회
    ResidenceApplicationScheduleRoomTypeDto findRoomRecruitById(@Param("roomRecruitId") Integer roomRecruitId);

    // 입사 신청 정보 저장
    void insertApplication(ResidenceApplicationDto application);

    // 특정 학생이 특정 roomRecruitId에 대해 이미 신청했는지 확인
    int countExistingApplication(@Param("studentId") Integer studentId, @Param("roomRecruitId") Integer roomRecruitId);

    // 학생의 신청 내역 조회
    List<ResidenceApplicationHistoryDto> findApplicationHistoryByStudentId(@Param("studentId") Integer studentId);

    // 페이지네이션 적용된 학생의 신청 내역 조회
    List<ResidenceApplicationHistoryDto> findApplicationHistoryByStudentIdPaginated(
            @Param("studentId") Integer studentId,
            @Param("pageSize") int pageSize,
            @Param("offset") int offset
    );

    // 학생의 전체 신청 내역 수 조회
    int countApplicationHistoryByStudentId(@Param("studentId") Integer studentId);

    // 특정 신청 ID에 대한 상세 내역 조회 (취소 로직 검증용)
    ResidenceApplicationHistoryDto findApplicationHistoryById(@Param("applicationId") Integer applicationId);

    // 신청 취소 내역 저장
    void insertApplicationCancel(ResidenceApplicationCancelDto cancelDto);

    // '대기' 상태의 취소 요청 확인
    ResidenceApplicationCancelDto findPendingCancellationRequestByApplicationId(@Param("applicationId") Integer applicationId);
}