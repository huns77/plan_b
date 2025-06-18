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
import com.choongang.univ.job.reserve.dto.JobRoomDto;
import com.choongang.univ.job.reserve.mapper.JobReserveSqlMapper;


@Service
public class JobReserveServiceImpl {

    @Autowired
    private JobReserveSqlMapper jobReserveSqlMapper;

    public List<String> searchDate( int roomId  ,LocalDate date){
          // 임시로 둔 방번호 나중에 받아오기 roomId로 수정

        List<LocalTime> reserveTimes = jobReserveSqlMapper.getReservedTimes(roomId, date);

        // 전체 가능한 시간 목록 (예시: 9:00 ~ 18:00까지 매 시간 단위로 예약 가능)
        List<LocalTime> allTimes = new ArrayList<>();
        for (int hour = 9; hour <= 18; hour++) {
            allTimes.add(LocalTime.of(hour, 0));
        }

        
        // 결과 구분
        List<String> reservedOnly = new ArrayList<>();


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        for (LocalTime time : allTimes) {
            if (reserveTimes.contains(time)) {
                reservedOnly.add(time.format(formatter));  // ← 여기서 String으로 변환
            }
        }

        return reservedOnly;
    }

        // public void insertBatch(List<Map<String, Object>> list) {
        //     for (Map<String, Object> a : list) {
        //         LocalDate date = null;
        //         LocalTime time = null;

        //         for (Map.Entry<String, Object> entry : a.entrySet()) {
        //             String key = entry.getKey();
        //             Object value = entry.getValue();

        //             if ("date".equals(key)) {
        //                 date = LocalDate.parse((String) value);
        //             } else if ("time".equals(key)) {
        //                 time = LocalTime.parse((String) value);
        //             }
        //         }

        //         // date, time 둘 다 null이 아닐 때만 DB 저장
        //         if (date != null && time != null) {
        //             jobReserveSqlMapper.testRecord(date, time); // reserve에 예약해야함 
        //         } else {
        //             // 로그 찍거나 에러 던질 수도 있음
        //             System.err.println("date 또는 time 누락: " + a);
        //         }
        //     }
        // }
    public void insertBatch(List<JobLectureReserveDto> list) {
    for (JobLectureReserveDto dto : list) {
        if (dto.getReserveDate() != null && dto.getReserveTime() != null) {
            jobReserveSqlMapper.lectureReserve(dto);  // testRecord(dto) 호출 가능
        } else {
            System.err.println("누락된 정보 있음: " + dto);
        }
    }
}


    // 강의실 Dto
    public JobRoomDto getRoomDtoService(int id){
        return jobReserveSqlMapper.getRoomDto(id);
    }

    // 건물Dto 찾기
    public JobBuildingDto getBuildingDtoService(int id){
        return jobReserveSqlMapper.getBuildingDto(id);
    }

    // 단과대
    public String getCollegeNameService(int id){
        return jobReserveSqlMapper.getCollegeDto(id);
    }

    public List<String> getImgLinkService(int roomId){
        return jobReserveSqlMapper.getImgLink(roomId);
    }
  

}
