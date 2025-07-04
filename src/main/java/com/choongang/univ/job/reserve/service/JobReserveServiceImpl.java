package com.choongang.univ.job.reserve.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.choongang.univ.job.reserve.dto.JobBuildingDto;
import com.choongang.univ.job.reserve.dto.JobLectureReserveDto;
import com.choongang.univ.job.reserve.dto.JobPaySelectDto;
import com.choongang.univ.job.reserve.dto.JobReservationViewDto;
import com.choongang.univ.job.reserve.dto.JobRoomDto;
import com.choongang.univ.job.reserve.dto.ReservationCheckDto;
import com.choongang.univ.job.reserve.mapper.JobReserveAiSqlMapper;
import com.choongang.univ.job.reserve.mapper.JobReserveSqlMapper;

@Service
public class JobReserveServiceImpl {

    @Autowired
    private JobReserveSqlMapper jobReserveSqlMapper;

    @Autowired
    private JobReserveAiSqlMapper jobReserveAiSqlMapper;

    public List<JobReservationViewDto> getSearchDateInfo(LocalDate targetDate) {
        return jobReserveAiSqlMapper.getAvailableRoomsByDate(targetDate);
    }

    // 강의실 선택한 정보 임시저장
    public int savePreReservation(JobPaySelectDto dto) {
        jobReserveSqlMapper.insertPreReserve(dto);
        return dto.getId();
    }

    public int updateStatusToSuccess(int id) {
        return jobReserveSqlMapper.updateStatusToSuccess(id);
    }

    public void updateTidById(int id, String tid) {
        System.out.println("tid 업데이트: id = " + id + ", tid = " + tid);
        jobReserveSqlMapper.updateTidById(id, tid);
    }

    // 강의실 요금
    public int getFacilityFee(int roomId) {
        return jobReserveSqlMapper.getFacilityFee(roomId);
    }

    public List<String> searchDate(int roomId, LocalDate date) {

        // 🔸 특정 강의실, 특정 날짜에 이미 예약된 시간 목록을 DB에서 조회
        List<LocalTime> reserveTimes = jobReserveSqlMapper.getReservedTimes(roomId, date);

        // 🔸 기준이 되는 "전체 예약 가능 시간 목록" 생성 (09:00 ~ 18:00)
        List<LocalTime> allTimes = new ArrayList<>();
        for (int hour = 9; hour <= 18; hour++) {
            allTimes.add(LocalTime.of(hour, 0)); // 09:00, 10:00, ..., 18:00
        }

        // 🔸 예약된 시간만 저장할 리스트
        List<String> reservedOnly = new ArrayList<>();

        // 🔸 시간 포맷터 (→ "HH:mm" 형식으로 프론트에 전달)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        // 🔸 예약된 시간만 필터링
        for (LocalTime time : allTimes) {
            if (reserveTimes.contains(time)) {
                reservedOnly.add(time.format(formatter)); // 예: "13:00"
            }
        }

        // 🔸 예약된 시간 목록 반환
        return reservedOnly;
    }

    public void insertBatch(List<JobLectureReserveDto> list) {
        for (JobLectureReserveDto dto : list) {
            if (dto.getReserveDate() != null && dto.getReserveTime() != null) {
                jobReserveSqlMapper.lectureReserve(dto); // testRecord(dto) 호출 가능
            } else {
                System.err.println("누락된 정보 있음: " + dto);
            }
        }
    }

    // 강의실 Dto
    public JobRoomDto getRoomDtoService(int id) {
        return jobReserveSqlMapper.getRoomDto(id);
    }

    // 건물Dto 찾기
    public JobBuildingDto getBuildingDtoService(int id) {
        return jobReserveSqlMapper.getBuildingDto(id);
    }

    // 단과대
    public String getCollegeNameService(int id) {
        return jobReserveSqlMapper.getCollegeDto(id);
    }

    public List<String> getImgLinkService(int roomId) {
        return jobReserveSqlMapper.getImgLink(roomId);
    }

    public boolean hasUserReservation(ReservationCheckDto dto) {
        return jobReserveSqlMapper.countReservationByUser(dto) > 0;
    }

}
