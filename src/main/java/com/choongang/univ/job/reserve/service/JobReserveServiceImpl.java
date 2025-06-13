package com.choongang.univ.job.reserve.service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.reserve.dto.JobLectureReserve;
import com.choongang.univ.job.reserve.mapper.JobReserveSqlMapper;

@Service
public class JobReserveServiceImpl {
 
    @Autowired
    private JobReserveSqlMapper jobReserveSqlMapper;

    public List<String> searchDate( int roomId  ,LocalDate date){
        int a = 1;  // 임시로 둔 방번호 나중에 받아오기 roomId로 수정

        List<LocalTime> reserveTimes = jobReserveSqlMapper.getReservedTimes(a, date);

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

    // 등록한 정보를 Map<String,String> 혹은 Map<String,LocalTime>형태로 저장할필요가있나? 
    // 그냥 객체로 받아도 될거 같기도하고 
    // public void register(String date, List<String> times) {
    //     try {
    //         LocalDate localDate = LocalDate.parse(date); // ISO 형식일 경우

    //         for (String timeStr : times) {
    //             LocalTime time = LocalTime.parse(timeStr, DateTimeFormatter.ofPattern("HH:mm")); // ← 문자열을 시간으로
    //             jobReserveSqlMapper.testRecord(localDate, time);
    //         }            
    //     } catch (Exception e) {
    //        throw new IllegalArgumentException("날짜 또는 시간 형식이 잘못되었습니다.");
    //     }
    // }

    // public void register ( String date , List<String> times ){

    //     // 해당 날짜에 대한 시간 배열들을 각 날짜 단위로 저장 
    //     // 그 저장한 날짜 와 시간들을 
    //     //  public Map<String,Object> testRecord(@Param("date")LocalDate date,@Param("time") LocalTime time ); 매퍼에서 저장장

    // }

        public void insertBatch(List<Map<String, Object>> list) {
            for (Map<String, Object> a : list) {
                LocalDate date = null;
                LocalTime time = null;

                for (Map.Entry<String, Object> entry : a.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();

                    if ("date".equals(key)) {
                        date = LocalDate.parse((String) value);
                    } else if ("time".equals(key)) {
                        time = LocalTime.parse((String) value);
                    }
                }

                // date, time 둘 다 null이 아닐 때만 DB 저장
                if (date != null && time != null) {
                    jobReserveSqlMapper.testRecord(date, time);
                } else {
                    // 로그 찍거나 에러 던질 수도 있음
                    System.err.println("date 또는 time 누락: " + a);
                }
            }
        }

}
