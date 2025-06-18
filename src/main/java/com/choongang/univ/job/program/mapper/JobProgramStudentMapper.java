package com.choongang.univ.job.program.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface JobProgramStudentMapper {

    // 1. [학생] 프로그램 목록 조회
    List<Map<String,Object>> findAllRegisteredProgramList();

    // 1. [학생] 프로그램 목록 조회 (접수 상태 필터)
    List<Map<String, Object>> findProgramListByApplyStatuses(@Param("statusList") List<String> statusList);

}
