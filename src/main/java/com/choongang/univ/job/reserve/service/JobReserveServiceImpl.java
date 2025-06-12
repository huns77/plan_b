package com.choongang.univ.job.reserve.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.reserve.mapper.JobReserveSqlMapper;

@Service
public class JobReserveServiceImpl {
 
    @Autowired
    private JobReserveSqlMapper jobReserveSqlMapper;

    public void searchDate( int roomId  ,LocalDate date){
        int a = 1;  // 임시로 둔 방번호 나중에 받아오기 roomId로 수정

        List<LocalTime> reserveTimes = jobReserveSqlMapper.getReservedTimes(a, date);
        
        // 전체 가능한 시간 목록 (예시: 9:00 ~ 18:00까지 매 시간 단위로 예약 가능)
        List<LocalTime> allTimes = new ArrayList<>();
        for (int hour = 9; hour <= 18; hour++) {
            allTimes.add(LocalTime.of(hour, 0));
        }

        // 결과 구분
        for (LocalTime time : allTimes) {
            if (reserveTimes.contains(time)) {
                System.out.println(time + " → 예약됨");
            } else {
                System.out.println(time + " → 예약 가능");
            }
        }

    }

}
