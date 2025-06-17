package com.choongang.univ.job.program.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.job.program.dto.JobProgramAttendanceDetailDto;
import com.choongang.univ.job.program.dto.JobProgramAttendanceDto;
import com.choongang.univ.job.program.dto.JobProgramAttendanceStatusCodeDto;
import com.choongang.univ.job.program.dto.JobProgramCategoryDto;
import com.choongang.univ.job.program.dto.JobProgramDailyLecturePlanDto;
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



    // 1.[관리자]프로그램 등록
    public int registerProgram(JobProgramDto jobProgramDto) {
        return jobProgramMapper.registerProgramInfo(jobProgramDto);
    }

    // 1.[관리자]프로그램 학과 저장
    public void registerProgramDepartments(
        int programId,
        List<Integer> departmentIds
    ) {
        for(int departmentId : departmentIds) {
            jobProgramMapper.registerProgramDepartmentInfo(programId, departmentId);
        }
    }

    // 1.[관리자]프로그램 등록 - 상세이미지 등록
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

    // 1.[관리자]프로그램 등록 - 회차 정보
    public void registerLecturePlans(List<JobProgramDailyLecturePlanDto> lecturePlans) {
    for (JobProgramDailyLecturePlanDto dto : lecturePlans) {
        jobProgramMapper.registerLecturePlan(dto);
        }
    }




    // 2.[관리자]프로그램 필터링된 목록 불러오기
    public List<Map<String, Object>> getFilteredProgramList(String searchKeyword, Integer categoryId, String applyStatus, String runStatus) {
        List<Map<String, Object>> programDtoList = jobProgramMapper.findProgramListByFilters(searchKeyword, categoryId, applyStatus, runStatus);
        List<Map<String, Object>> resultList = new ArrayList<>();

        for (Map<String, Object> dto : programDtoList) {
            Map<String, Object> map = new HashMap<>();

            map.put("programId", dto.get("programId"));
            map.put("programTitle", dto.get("programTitle"));
            map.put("categoryName", dto.get("categoryName"));
            map.put("applyStartDate", dto.get("applyStartDate"));
            map.put("applyEndDate", dto.get("applyEndDate"));
            map.put("runStartDate", dto.get("runStartDate"));
            map.put("runEndDate", dto.get("runEndDate"));
            map.put("applicantCount", dto.get("applicantCount"));
            map.put("recruitLimitCount", dto.get("recruitLimitCount"));
            map.put("applyStatus", dto.get("applyStatus"));
            map.put("runStatus", dto.get("runStatus"));

            resultList.add(map);
        }

        return resultList;
           
    }

    public List<Map<String, Object>> getAllCategoryList() {
        return jobProgramMapper.findAllCategoryList();
    }


    // 2.[관리자]프로그램 삭제
    // 2.[관리자]프로그램 단건 삭제
    public void deleteProgramByProgramId(int programId) {
        // 1. 자식테이블: 타겟학과, 상세이미지 먼저 삭제
        jobProgramMapper.deleteTargetDepartmentsByProgramId(programId);
        jobProgramMapper.deleteDetailImagesByProgramId(programId);
        // 2. 부모테이블: 프로그램 삭제
        jobProgramMapper.deleteProgramByProgramId(programId);
    }
    
    // 2.[관리자]프로그램 선택 항목 삭제
    public void deleteProgramsByProgramIds(List<Integer> programIds) {
        for (int programId : programIds) {
            // 자식 테이블 먼저 삭제
            jobProgramMapper.deleteTargetDepartmentsByProgramId(programId);
            jobProgramMapper.deleteDetailImagesByProgramId(programId);
            // 부모 테이블 삭제
            jobProgramMapper.deleteProgramByProgramId(programId);
        }
    }



    // 2.[관리자]프로그램 수정
    public JobProgramDto getProgramById(int programId) {
        return jobProgramMapper.findProgramByProgramId(programId);
    }

    public void updateProgram(JobProgramDto jobProgramDto) {
        jobProgramMapper.updateProgramInfo(jobProgramDto);
    }




    // 3.[관리자]출석 관리 목록 페이지
    public List<JobProgramDto> getAllPrograms() {
        return jobProgramMapper.findAllPrograms();
    }
 


    
    // 4.[관리자]출석 상세 관리
    // 출석 조회용
    // 출석 상세 관리 페이지 상단의 프로그램 정보 출력에 사용
    public JobProgramDto getProgramByProgramId(int programId) {
        return jobProgramMapper.findProgramByProgramId(programId);
    }

    // 프로그램 ID 로 전체 회차 조회 (드롭다운에서 회차 선택 시 사용)
    public List<JobProgramDailyLecturePlanDto> getLectureListByProgramId(int programId) {
        return jobProgramMapper.findLectureListByProgramId(programId);
    }

    // 특정 회차 ID 로 단일 회차 정보 조회 (회차 선택 시 각 회차정보 상세출력 시 사용)
    public JobProgramDailyLecturePlanDto getLectureById(int dailyLectureId) {
        return jobProgramMapper.findLectureByDailyLectureId(dailyLectureId);
    }

    // 프로그램 ID 와 회차 ID로 출석 상세 정보 조회
    public List<JobProgramAttendanceDetailDto> getAttendanceDetails(int programId, int dailyLectureId) {
        // 1. 출석 상세 리스트 조회
        List<JobProgramAttendanceDetailDto> list = jobProgramMapper.findAttendanceDetails(programId, dailyLectureId);

        // 2. 전체 회차 수 조회 (출석률 계산에 활용)
        int totalLectureCount = jobProgramMapper.getTotalLectureCount(programId);

        for (JobProgramAttendanceDetailDto dto : list) {
            // 3. 출석 상태 코드가 'A'이면 결석으로 표시, 아니면 출석
            if ("A".equals(dto.getStatusCode())) {
                dto.setIsAbsent("결석");
            } else {
                dto.setIsAbsent("출석");
            }

            // 4. 출석률 계산용: 출석한 회차 수 조회
            int attendedCount = jobProgramMapper.getAttendedLectureCount(dto.getStudentId(), programId);
                    int attendanceRate = 0;
                    if (totalLectureCount > 0) {
                        attendanceRate = (int)((attendedCount / (double)totalLectureCount) * 100);
                    }
                    dto.setAttendanceRate(attendanceRate); // int

            // 5. 수료 여부: 80% 이상이면 "수료", 아니면 "미수료"
            if (attendanceRate >= 80) {
                dto.setIsCompleted("수료");
            } else {
                dto.setIsCompleted("미수료");
            }
        }

        return list; 
    }


    // 출석 저장용
    public void saveAttendance(List<JobProgramAttendanceDto> attendanceList) {
        for (JobProgramAttendanceDto dto : attendanceList) {
            JobProgramAttendanceDto existing = jobProgramMapper.findExistingAttendance(dto.getStudentId(), dto.getDailyLectureId());

            if (existing == null) {
                jobProgramMapper.insertAttendance(dto); // 신규 출석 데이터 삽입
            } else {
                jobProgramMapper.updateAttendance(dto); // 기존 출석 데이터 수정
            }
        }
    }







}
