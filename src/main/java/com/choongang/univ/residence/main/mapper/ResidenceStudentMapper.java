// src/main/java/com/choongang/univ/residence/main/mapper/ResidenceStudentMapper.java

package com.choongang.univ.residence.main.mapper;

import com.choongang.univ.residence.main.dto.student.ResidenceApplicationScheduleDto; // 추가
import com.choongang.univ.residence.main.dto.student.ResidenceApplicationScheduleRoomTypeDto;
import com.choongang.univ.residence.main.dto.student.ResidencePaginationParamsDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param; // @Param 어노테이션 추가

import java.util.List;

@Mapper
public interface ResidenceStudentMapper {

    // 페이지네이션 적용된 모집 일정 목록만 조회
    List<ResidenceApplicationScheduleDto> findAllSchedulesPaginated(ResidencePaginationParamsDto params);

    // 전체 모집 일정 수 조회 (COUNT(DISTINCT) 그대로 사용)
    int countAllSchedules();

    // 특정 모집 일정 ID 목록에 해당하는 모든 방 모집 정보 조회
    List<ResidenceApplicationScheduleRoomTypeDto> findRoomRecruitsByScheduleIds(@Param("scheduleIds") List<Integer> scheduleIds);
}