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
import com.choongang.univ.barrierfree.consult.dto.ReviewDto;
import com.choongang.univ.barrierfree.consult.mapper.consultSqlMapper;

@Service
public class consultStudentServiceImpl {

    @Autowired
    consultSqlMapper consultSqlMapper;

    // public Map<String, Object> getCounselor(int id) {
    // Map<String, Object> map = new HashMap<>();
    // CounselorDto counselorDto = consultSqlMapper.choseCounselor(id);
    // // ExperienceDto experienceDto =
    // consultSqlMapper.findCounselorExperience(id);
    // List<ExperienceDto> experienceList =
    // consultSqlMapper.findCounselorExperience(id); // ✅
    // EducationDto educationDto = consultSqlMapper.findCounselorEdu(id);
    // CounselorTypeDto counselorTypeDto = consultSqlMapper.findTypeById(id);

    // map.put("counselorDto", counselorDto);
    // // map.put("experienceDto", experienceDto);
    // map.put("experienceList", experienceList); // ✅
    // map.put("educationDto", educationDto);
    // map.put("counselorTypeDto", counselorTypeDto);

    // return map;
    // }
    public Map<String, Object> getCounselor(int id) {
        Map<String, Object> map = new HashMap<>();
        CounselorDto counselorDto = consultSqlMapper.choseCounselor(id);
        List<ExperienceDto> experienceList = consultSqlMapper.findCounselorExperience(id);
        EducationDto educationDto = consultSqlMapper.findCounselorEdu(id);

        CounselorTypeDto counselorTypeDto = null;
        // counselorTypeId가 0이 아닌 경우에만 조회
        if (counselorDto != null) {
            System.out.println("CounselorTypeId: " + counselorDto.getCounselorTypeId());
            if (counselorDto.getCounselorTypeId() != 0) {
                counselorTypeDto = consultSqlMapper.findTypeById(counselorDto.getCounselorTypeId());
                System.out.println("Found counselorTypeDto: " + counselorTypeDto);
            } else {
                System.out.println("CounselorTypeId is 0, skipping counselorTypeDto fetch");
            }
        }

        map.put("counselorDto", counselorDto);
        map.put("experienceList", experienceList);
        map.put("educationDto", educationDto);
        map.put("counselorTypeDto", counselorTypeDto);

        return map;
    }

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

    public List<Integer> getReservedScheduleIdsByCounselorAndDate(int counselorId, LocalDate date) {
        return consultSqlMapper.findReservedScheduleIds(counselorId, date);
    }

    // 상담사 이름만
    public List<CounselorDto> getNameList() {
        return consultSqlMapper.selectName();
    }

    // 예약하기
    public void registerReservation(ReservationDto reservationDto) {
        consultSqlMapper.reservationRegisterById(reservationDto);
    }

    // public List<Map<String, Object>> getReservationListByStudentId(int
    // registerDisabilityStudentId) {
    // return consultSqlMapper.reservationListById(registerDisabilityStudentId);
    // }
    public List<Map<String, Object>> getReservationListByStudentId(int registerDisabilityStudentId) {
        List<Map<String, Object>> reservationList = consultSqlMapper.reservationListById(registerDisabilityStudentId);

        for (Map<String, Object> reservation : reservationList) {
            Integer reservationId = (Integer) reservation.get("id"); // DTO 기준 예약 PK 필드명 'id'
            boolean hasReview = reviewExistsByReservationId(reservationId);
            reservation.put("hasReview", hasReview);
        }

        return reservationList;
    }


    //예약 취소
    public void cancelReservation(int reservationId) {
        int updatedRows = consultSqlMapper.cancelReservation(reservationId);
        if (updatedRows == 0) {
            throw new RuntimeException("취소 불가능하거나 이미 취소된 예약입니다.");
        }
    }

    // 리뷰
    public void registerReivew(ReviewDto reviewDto) {
        consultSqlMapper.createReivew(reviewDto);
    }

    public boolean reviewExistsByReservationId(int reservationId) {
        return consultSqlMapper.existsByReservationId(reservationId);
    }

}
