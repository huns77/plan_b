package com.choongang.univ.job.program.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.program.mapper.JobProgramStudentMapper;

@Service
public class JobProgramStudentServiceImpl {

    @Autowired
    private JobProgramStudentMapper jobProgramStudentMapper;

    // 1. [학생] 프로그램 목록 조회
    public List<Map<String, Object>> getAllRegisteredPrograms() {
        return jobProgramStudentMapper.findAllRegisteredProgramList();
    }

    // 1. [학생] 프로그램 목록 조회 (접수 상태 필터)
    public List<Map<String, Object>> getProgramListByApplyStatues(List<String> statusList) {
    return jobProgramStudentMapper.findProgramListByApplyStatuses(statusList);
}
}
