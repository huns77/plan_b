package com.choongang.univ.barrierfree.consult.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.barrierfree.consult.dto.CounselorDto;
import com.choongang.univ.barrierfree.consult.dto.CounselorTypeDto;
import com.choongang.univ.barrierfree.consult.dto.EducationDto;
import com.choongang.univ.barrierfree.consult.dto.ExperienceDto;
import com.choongang.univ.barrierfree.consult.dto.RealScheduleDto;
import com.choongang.univ.barrierfree.consult.dto.ReservationDto;
import com.choongang.univ.barrierfree.consult.mapper.consultSqlMapper;

@Service
public class consultStudentServiceImpl {

    @Autowired
    consultSqlMapper consultSqlMapper;

    public List<Map<String, Object>> getScheduleByCounselorId(int counselorId) {
        List<Map<String, Object>> dataList = new ArrayList<>();
        List<RealScheduleDto> scheduleList = consultSqlMapper.findScheduleById(counselorId);

        CounselorDto counselorDto = consultSqlMapper.choseCounselor(counselorId);
        if (counselorDto == null) {
            throw new RuntimeException("Counselor not found for id: " + counselorId);
        }

        CounselorTypeDto counselorTypeDto = consultSqlMapper.findTypeById(counselorDto.getCounselorTypeId());
        if (counselorTypeDto == null) {
            throw new RuntimeException("CounselorType not found for id: " + counselorDto.getCounselorTypeId());
        }

        for (RealScheduleDto dto : scheduleList) {
            Map<String, Object> map = new HashMap<>();
            map.put("realScheduleDto", dto);
            map.put("counselorDto", counselorDto);
            map.put("counselorTypeDto", counselorTypeDto);
            dataList.add(map);
        }

        return dataList;
    }

    // 날짜 기준으로 상담사 시간 가져오기
    public List<RealScheduleDto> getScheduleByCounselorIdAndDate(int counselorId, LocalDate date) {
        return consultSqlMapper.findScheduleAndDateById(counselorId, date);
    }

    // 상담사 이름만
    public List<CounselorDto> getNameList() {
        return consultSqlMapper.selectName();
    }

    // 예약하기
    public void registerReservation(ReservationDto reservationDto) {
        consultSqlMapper.reservationRegisterById(reservationDto);
    }

    public List<Map<String, Object>> getReservationListByStudentId(int registerDisabilityStudentId) {
        return consultSqlMapper.reservationListById(registerDisabilityStudentId);
    }

    // public List<Map<String, Object>> getReservationListByStudentId(int
    // registerDisabilityStudentId) {
    // List<Map<String, Object>> dataList = new ArrayList<>();
    // List<ReservationDto> reservationDtoList =
    // consultSqlMapper.reservationListById(registerDisabilityStudentId);

    // for (ReservationDto reservationDto : reservationDtoList) {
    // Map<String, Object> map = new HashMap<>();
    // map.put("reservationDto", reservationDto);

    // // 1. 실일정 가져오기
    // RealScheduleDto realScheduleDto =
    // consultSqlMapper.findRealScheduleById(reservationDto.getScheduleId());
    // map.put("realScheduleDto", realScheduleDto);

    // if (realScheduleDto != null) {
    // int counselorId = realScheduleDto.getCounselorId();

    // // 2. 상담사 정보들 가져오기
    // CounselorDto counselorDto = consultSqlMapper.choseCounselor(counselorId);
    // CounselorTypeDto counselorTypeDto = null;

    // if (counselorDto != null) {
    // counselorTypeDto =
    // consultSqlMapper.findTypeById(counselorDto.getCounselorTypeId());
    // }

    // map.put("counselorDto", counselorDto);
    // map.put("counselorTypeDto", counselorTypeDto);
    // }

    // dataList.add(map);
    // }

    // }
}
