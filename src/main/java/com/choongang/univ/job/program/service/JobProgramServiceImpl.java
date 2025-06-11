package com.choongang.univ.job.program.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.program.dto.JobProgramAttendanceStatusCodeDto;
import com.choongang.univ.job.program.dto.JobProgramCategoryDto;
import com.choongang.univ.job.program.dto.JobProgramGradeLevelDto;
import com.choongang.univ.job.program.mapper.JobProgramMapper;

@Service
public class JobProgramServiceImpl {

    @Autowired
    private JobProgramMapper jobProgramMapper;

    // 프로그램 분류 카테고리 조회 목록 가져오기
    public List<JobProgramCategoryDto> getAllCategories() {
        return jobProgramMapper.findAllCategories();
    }

    // 학년 상태 조회 목록 가져오기
    public List<JobProgramGradeLevelDto> getAllGradeLevels() {
        return jobProgramMapper.findAllGradeLevels();
    }

    // 출석 상태 코드 조회 목록 가져오기
    public List<JobProgramAttendanceStatusCodeDto> getAllAttendanceStatusCodes() {
        return jobProgramMapper.findAllAttendanceStatusCodes();
    }

}
