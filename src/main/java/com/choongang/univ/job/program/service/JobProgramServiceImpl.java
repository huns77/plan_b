package com.choongang.univ.job.program.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.job.program.dto.JobProgramAttendanceStatusCodeDto;
import com.choongang.univ.job.program.dto.JobProgramCategoryDto;
import com.choongang.univ.job.program.dto.JobProgramDetailImageDto;
import com.choongang.univ.job.program.dto.JobProgramDto;
import com.choongang.univ.job.program.dto.JobProgramGradeLevelDto;
import com.choongang.univ.job.program.mapper.JobProgramMapper;

@Service
public class JobProgramServiceImpl {

    // 파일 업로드
    @Autowired
    @Qualifier("fileRootPath")
    private String rootPath;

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



    // [관리자]프로그램 등록
    public void registerProgram(JobProgramDto jobProgramDto) {
        jobProgramMapper.registerProgramInfo(jobProgramDto);
    }

    // [관리자]프로그램 학과 저장
    public void registerProgramDepartments(
        int programId,
        List<Integer> departmentIds
    ) {
        for(int departmentId : departmentIds) {
            jobProgramMapper.registerProgramDepartmentInfo(programId, departmentId);
        }
    }

    // [관리자]프로그램 등록-상세이미지 등록
    public void registerProgramDetailImage(
        int programId,
        List<MultipartFile> files) {

        for(MultipartFile file : files) {
            if(!file.isEmpty()) {
                String uploadRootPath = "C:/uploadFiles/job/program/admin/";

                // 경로 DTO 에 저장
                JobProgramDetailImageDto detailImageDto = new JobProgramDetailImageDto();
                detailImageDto.setProgramId(programId);
                detailImageDto.setDetailImagePath(uploadRootPath);

                jobProgramMapper.registerProgramInfoDetailImage(detailImageDto);
            }
        }
    }
}
