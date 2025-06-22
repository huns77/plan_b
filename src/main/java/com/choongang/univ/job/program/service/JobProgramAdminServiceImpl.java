package com.choongang.univ.job.program.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import java.io.File;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.job.program.dto.JobProgramAttendanceDto;
import com.choongang.univ.job.program.dto.JobProgramAttendanceStatusCodeDto;
import com.choongang.univ.job.program.dto.JobProgramCategoryDto;
import com.choongang.univ.job.program.dto.JobProgramDailyLecturePlanDto;
import com.choongang.univ.job.program.dto.JobProgramDetailImageDto;
import com.choongang.univ.job.program.dto.JobProgramDto;
import com.choongang.univ.job.program.dto.JobProgramGradeLevelDto;
import com.choongang.univ.job.program.mapper.JobProgramAdminMapper;
import com.choongang.univ.portal.dto.DepartmentDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobProgramAdminServiceImpl {

    // 세부 회차 등록 (생성자 주입으로, @RequiredArgsConstructor 쓰고 final 붙여준 것만 자동 생성해줌)
    private final JobProgramAdminMapper jobProgramAdminMapper;

    // 이미지 업로드
    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    // 프로그램 분류 카테고리 조회 목록 가져오기
    public List<JobProgramCategoryDto> getAllCategories() {
        return jobProgramAdminMapper.findAllCategories();
    }

    // 학년 상태 조회 목록 가져오기
    public List<JobProgramGradeLevelDto> getAllGradeLevels() {
        return jobProgramAdminMapper.findAllGradeLevels();
    }

    // 출석 상태 코드 조회 목록 가져오기
    public List<JobProgramAttendanceStatusCodeDto> getAllAttendanceStatusCodes() {
        return jobProgramAdminMapper.findAllAttendanceStatusCodes();
    }



    // 1.[관리자]프로그램 등록
    public int registerProgram(JobProgramDto jobProgramDto) {
        return jobProgramAdminMapper.registerProgramInfo(jobProgramDto);
    }

    // 1.[관리자]프로그램 학과 저장
    public void registerProgramDepartments(
        int programId,
        List<Integer> departmentIds
    ) {
        for(int departmentId : departmentIds) {
            jobProgramAdminMapper.registerProgramDepartmentInfo(programId, departmentId);
        }
    }

    // 1. [관리자]프로그램 학년 저장
    public void registerProgramGrades(int programId, List<Integer> gradeLevelIds) {
        for (Integer gradeId : gradeLevelIds) {
            jobProgramAdminMapper.registerProgramGradeInfo(programId, gradeId);
        }
    }

    // 1.[관리자]프로그램 등록 - 상세이미지 등록
    public void registerDetailImage(JobProgramDetailImageDto jobProgramDetailImageDto) {
        jobProgramAdminMapper.registerDetailImage(jobProgramDetailImageDto);
    }

    // 1.[관리자]프로그램 등록 - 상세이미지 리스트 조회
    public List<JobProgramDetailImageDto> getDetailImageListByProgramId(int programId) {
        return jobProgramAdminMapper.findDetailImageListByProgramId(programId);
    }

    // 1.[관리자]프로그램 등록 - 이미지
    public int registerProgramWithImages(JobProgramDto jobProgramDto, List<MultipartFile> files) throws IOException {
        // 1. 대표 이미지 저장 (첫 번째 파일)
        if (files != null && !files.isEmpty()) {
            MultipartFile thumbnailFile = files.get(0);
            if (!thumbnailFile.isEmpty()) {
                String thumbnailPath = saveFile(thumbnailFile);
                jobProgramDto.setThumbnailPath(thumbnailPath);
            }
        }

        // 2. 프로그램 등록 (thumbnailPath 포함됨)
        jobProgramAdminMapper.registerProgramInfo(jobProgramDto);
        int programId = jobProgramDto.getProgramId();
        System.out.println("프로그램 등록됨. ID = " + programId);

        // 3. 상세 이미지들 저장 (두 번째 파일부터)
        for (int i = 1; i < files.size(); i++) {
            MultipartFile file = files.get(i);
            if (file.isEmpty()) continue;

            String detailImagePath = saveFile(file);

            JobProgramDetailImageDto imageDto = new JobProgramDetailImageDto();

            imageDto.setProgramId(programId);
            imageDto.setDetailImagePath(detailImagePath);
            jobProgramAdminMapper.registerDetailImage(imageDto);
        }

        return programId;
    }

    // 파일 저장 메서드 (내부용)
    public String saveFile(MultipartFile file) throws IOException {
        String originalName = file.getOriginalFilename();
        String newFileName = UUID.randomUUID() + "_" + originalName;

        String saveDir = fileRootPath + "program/"; // 파일 저장 경로: fileRootPath/program
        File dir = new File(saveDir);
        if (!dir.exists()) dir.mkdirs();

        String fullPath = saveDir + newFileName;
        file.transferTo(new File(fullPath));

        return "/uploadFiles/program/" + newFileName;
    }

    // 상세 이미지 단건 삭제
    public void deleteDetailImageByDetailImageId(List<Integer> deletedDetailImageIds) {
        if (deletedDetailImageIds != null && !deletedDetailImageIds.isEmpty()) {
            jobProgramAdminMapper.deleteDetailImageByDetailImageIdInfo(deletedDetailImageIds);
        }
    }








    // 2.[관리자]프로그램 필터링된 목록 불러오기
    public List<Map<String, Object>> getFilteredProgramList(String searchKeyword, Integer categoryId, String applyStatus, String runStatus) {
        List<Map<String, Object>> programDtoList = jobProgramAdminMapper.findProgramListByFilters(searchKeyword, categoryId, applyStatus, runStatus);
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
        return jobProgramAdminMapper.findAllCategoryList();
    }


    // 2.[관리자]프로그램 삭제
    // 2.[관리자]프로그램 단건 삭제
    public void deleteProgramByProgramId(int programId) {
        // 1. 자식테이블: 타겟학과, 상세이미지 먼저 삭제
        jobProgramAdminMapper.deleteTargetDepartmentsByProgramId(programId);
        jobProgramAdminMapper.deleteDetailImagesByProgramId(programId);
        // 2. 부모테이블: 프로그램 삭제
        jobProgramAdminMapper.deleteProgramByProgramId(programId);
    }
    
    // 2.[관리자]프로그램 선택 항목 삭제
    public void deleteProgramsByProgramIds(List<Integer> programIds) {
        for (int programId : programIds) {
            // 자식 테이블 먼저 삭제
            jobProgramAdminMapper.deleteTargetDepartmentsByProgramId(programId);
            jobProgramAdminMapper.deleteDetailImagesByProgramId(programId);
            // 부모 테이블 삭제
            jobProgramAdminMapper.deleteProgramByProgramId(programId);
        }
    }



    // 2.[관리자]프로그램 수정
    public JobProgramDto getProgramById(int programId) {
        JobProgramDto programDto = jobProgramAdminMapper.findProgramById(programId);

        List<Integer> departmentIds = jobProgramAdminMapper.findDepartmentIdsByProgramId(programId);
        List<Integer> gradeCodes = jobProgramAdminMapper.findGradeCodesByProgramId(programId);
        List<JobProgramDailyLecturePlanDto> lecturePlans = jobProgramAdminMapper.findLecturePlansByProgramId(programId);

        programDto.setDepartmentIds(departmentIds);
        programDto.setGradeCodes(gradeCodes);
        programDto.setLecturePlans(lecturePlans);

        System.out.println("✔ 학과 선택값: " + departmentIds);
        System.out.println("✔ 학년 선택값: " + gradeCodes);
        System.out.println("✔ 회차 리스트: " + lecturePlans);


        return programDto;
    }

    public List<DepartmentDto> getAllDepartments() {
        List<DepartmentDto> list = jobProgramAdminMapper.findAllDepartments();
        return list != null ? list : new ArrayList<>();
    }

    public void updateProgram(JobProgramDto jobProgramDto) {
        jobProgramAdminMapper.updateProgramInfo(jobProgramDto);

        int programId = jobProgramDto.getProgramId();

        // 학과 갱신
        jobProgramAdminMapper.deleteTargetDepartmentsByProgramId(programId);
        if (jobProgramDto.getDepartmentIds() != null) {
            for (Integer id : jobProgramDto.getDepartmentIds()) {
                jobProgramAdminMapper.registerProgramDepartmentInfo(programId, id);
            }
        }

        // 학년 갱신
        jobProgramAdminMapper.deleteProgramGradesByProgramId(programId); // XML에 새로 추가 필요
        if (jobProgramDto.getGradeCodes() != null) {
            for (Integer code : jobProgramDto.getGradeCodes()) {
                jobProgramAdminMapper.registerProgramGradeInfo(programId, code);
            }
        }

    }





    // 3.[관리자]출석 관리 목록 페이지
    public List<JobProgramDto> getAllPrograms() {
        return jobProgramAdminMapper.findAllPrograms();
    }
 


    
    // 4.[관리자]출석 상세 관리
    // 출석 조회용
    // 출석 상세 관리 페이지 상단의 프로그램 정보 출력에 사용
    public JobProgramDto getProgramByProgramId(int programId) {
        return jobProgramAdminMapper.findProgramById(programId);
    }



    // 출석 저장용
    public void saveAttendance(List<JobProgramAttendanceDto> attendanceList) {

        // 기존 출석 정보 삭제 (중복 저장 방지위해서 그냥 전체삭제 하고 통째로 다시 덮어씌우는 방식) — 회차 ID 기준
        if (!attendanceList.isEmpty()) {
            int programId = attendanceList.get(0).getProgramId(); // 배열 인덱스 느낌인거임
            int dailyLectureId = attendanceList.get(0).getDailyLectureId();
            jobProgramAdminMapper.deleteAttendanceByProgramAndLecture(programId, dailyLectureId);
        }

        // 신규 출석 정보 주입
        for (JobProgramAttendanceDto jobProgramAttendanceDto : attendanceList) {
            jobProgramAdminMapper.insertAttendance(jobProgramAttendanceDto);
        }
    }

    // 수료 여부
    public void updateCompletionStatus(int programId) {
        jobProgramAdminMapper.updateCompletionStatus(programId);
    }



    
    // 회차별 신청자 목록 + 출석 정보 불러오기
    public List<Map<String, Object>> getApplicantListWithAttendance(int programId, Integer dailyLectureId) {
        return jobProgramAdminMapper.findApplicantListWithAttendance(programId, dailyLectureId);
    }





    // 5.[관리자] 프로그램 2차 등록 (프로그램 세부 회차 정보 등록)
    // 세부 회차 등록
    public void registerLecturePlan(JobProgramDailyLecturePlanDto jobProgramDailyLecturePlanDto) {
        // TODO: 중복 날짜 검사, 회차 번호 자동 설정 같은 로직 들어갈 수 있음
        jobProgramAdminMapper.registerLecturePlan(jobProgramDailyLecturePlanDto);
    }

    // 특정 프로그램의 회차 정보 조회
    public List<JobProgramDailyLecturePlanDto> getLecturePlanListByProgramId(int programId) {
        return jobProgramAdminMapper.findLecturePlanListByProgramId(programId);
    }

    // 회차 삭제
    public void deleteLecturePlan(int dailyLectureId) {
        jobProgramAdminMapper.deleteLecturePlanByDailyLectureId(dailyLectureId);
    }   



}
