package com.choongang.univ.job.program.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.job.program.dto.JobProgramAttendanceStatusCodeDto;
import com.choongang.univ.job.program.dto.JobProgramCategoryDto;
import com.choongang.univ.job.program.dto.JobProgramDetailImageDto;
import com.choongang.univ.job.program.dto.JobProgramDto;
import com.choongang.univ.job.program.dto.JobProgramGradeLevelDto;

@Mapper
public interface JobProgramMapper {

    // 프로그램 분류 카테고리 가져오기
    public List<JobProgramCategoryDto> findAllCategories();

    // 학년상태 가져오기
    public List<JobProgramGradeLevelDto> findAllGradeLevels();

    // 출석상태 가져오기
    public List<JobProgramAttendanceStatusCodeDto> findAllAttendanceStatusCodes();




    // 프로그램 등록
    public void registerProgramInfo(JobProgramDto jobProgramDto);
    public void registerProgramInfoDetailImage(JobProgramDetailImageDto jobProgramDetailImageDto);




}
