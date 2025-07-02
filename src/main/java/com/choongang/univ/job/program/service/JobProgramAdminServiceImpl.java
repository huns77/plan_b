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

import com.choongang.univ.job.program.dto.CategoryAvgRatingDto;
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

    // 학과 목록 가져오기
    public List<DepartmentDto> getAllDepartments() {
        return jobProgramAdminMapper.findAllDepartments();
    }

    // 학년 상태 조회 목록 가져오기
    public List<JobProgramGradeLevelDto> getAllGradeLevels() {
        return jobProgramAdminMapper.findAllGradeLevels();
    }

    // 출석 상태 코드 조회 목록 가져오기
    public List<JobProgramAttendanceStatusCodeDto> getAllAttendanceStatusCodes() {
        return jobProgramAdminMapper.findAllAttendanceStatusCodes();
    }



    // 1. 프로그램 전체 등록 (프로그램 정보 + 모집대상 + 이미지)
    public int registerFullProgram(JobProgramDto jobProgramDto, MultipartFile thumbnail, List<MultipartFile> detailImageFiles) throws IOException {
        // 1-1. 대표 이미지 저장
        if (thumbnail != null && !thumbnail.isEmpty()) {
            String thumbnailPath = saveFile(thumbnail);
            jobProgramDto.setThumbnailPath(thumbnailPath);
        }

        // 1-2. 프로그램 정보 저장
        jobProgramAdminMapper.registerProgramInfo(jobProgramDto);
        int programId = jobProgramDto.getProgramId();

        List<Integer> departmentIds = jobProgramDto.getDepartmentIds();

        // ✅ 여기!
        System.out.println("저장된 programId: " + programId);
        System.out.println("넘겨받은 학과 ID들: " + departmentIds);

        // 1-3. 학과 저장
        if (departmentIds != null && !departmentIds.isEmpty()) {
            for (int departmentId : departmentIds) {
                jobProgramAdminMapper.registerProgramDepartment(programId, departmentId);
            }
        }

        // 1-4. 학년 저장
        List<Integer> gradeIds = jobProgramDto.getGradeCodes();
        if (gradeIds != null && !gradeIds.isEmpty()) {
            for (int gradeId : gradeIds) {
                jobProgramAdminMapper.registerProgramGradeInfo(programId, gradeId);
            }
        }

        // 1-5. 상세 이미지 저장
        if (detailImageFiles != null && !detailImageFiles.isEmpty()) {
            for (MultipartFile file : detailImageFiles) {
                if (file.isEmpty()) continue;

                String detailImagePath = saveFile(file);

                JobProgramDetailImageDto imageDto = new JobProgramDetailImageDto();
                imageDto.setProgramId(programId);
                imageDto.setDetailImagePath(detailImagePath);

                jobProgramAdminMapper.registerDetailImage(imageDto);
            }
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


    // 상세 이미지 등록
    public void registerDetailImage(JobProgramDetailImageDto imageDto) {
    jobProgramAdminMapper.registerDetailImage(imageDto);

}
    // 상세 이미지 단건 삭제
    public void deleteDetailImageByDetailImageId(List<Integer> deletedDetailImageIds) {
        if (deletedDetailImageIds != null && !deletedDetailImageIds.isEmpty()) {
            jobProgramAdminMapper.deleteDetailImageByDetailImageIdInfo(deletedDetailImageIds);
        }
    }

    // 상세 이미지 목록 조회
    public List<JobProgramDetailImageDto> getDetailImageListByProgramId(int programId) {
        return jobProgramAdminMapper.findDetailImageListByProgramId(programId);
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
    public void updateProgramWithImages(
        JobProgramDto jobProgramDto,
        MultipartFile thumbnail,
        List<MultipartFile> detailImageFiles,
        List<Integer> deletedDetailImageIds
    ) throws IOException {

        int programId = jobProgramDto.getProgramId();

        // 썸네일 변경 시 파일 저장 및 경로 갱신
        if (thumbnail != null && !thumbnail.isEmpty()) {
            String thumbnailPath = saveFile(thumbnail);
            jobProgramDto.setThumbnailPath(thumbnailPath);
        }

        // 1. 프로그램 기본 정보 + 학과/학년 수정
        updateProgram(jobProgramDto);

        // 2. 상세 이미지 추가
        if (detailImageFiles != null && !detailImageFiles.isEmpty()) {
            for (MultipartFile file : detailImageFiles) {
                if (file.isEmpty()) continue;

                String detailImagePath = saveFile(file);
                JobProgramDetailImageDto imageDto = new JobProgramDetailImageDto();
                imageDto.setProgramId(programId);
                imageDto.setDetailImagePath(detailImagePath);

                registerDetailImage(imageDto);
            }
        }

        // 3. 상세 이미지 삭제
        deleteDetailImageByDetailImageId(deletedDetailImageIds);
    }






    public void updateProgram(JobProgramDto jobProgramDto) {
        jobProgramAdminMapper.updateProgramInfo(jobProgramDto);

        int programId = jobProgramDto.getProgramId();

        // 학과 갱신
        jobProgramAdminMapper.deleteTargetDepartmentsByProgramId(programId);
        List<Integer> departmentIds = jobProgramDto.getDepartmentIds();
        if (departmentIds != null && !departmentIds.isEmpty()) {
            for (int departmentId : departmentIds) {
                jobProgramAdminMapper.registerProgramDepartment(programId, departmentId);
            }
        }

        // 학년 갱신
        jobProgramAdminMapper.deleteProgramGradesByProgramId(programId);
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
    // 출석 상세 관리 페이지 - 상단의 프로그램 정보 출력에 사용
    // 프로그램 등록 완료 페이지 - 프로그램 정보 요약 카드에 사용
    public JobProgramDto getProgramByProgramId(int programId) {
        JobProgramDto programDto = jobProgramAdminMapper.findProgramById(programId);

        // 학과명 주입
        List<String> deptNames = jobProgramAdminMapper.findDepartmentNamesByProgramId(programId);
        programDto.setDepartmentNames(deptNames);

        // 학년명 주입
        List<String> gradeNames = jobProgramAdminMapper.findGradeLevelNamesByProgramId(programId);
        programDto.setGradeLevelNames(gradeNames);

        return programDto;
    }




    // 출석 저장용
    public void saveAttendance(List<JobProgramAttendanceDto> attendanceList) {

        // 기존 출석 정보 삭제 (중복 저장 방지 위해서 그냥 전체삭제 하고 통째로 다시 덮어씌우는 방식) — 회차 ID 기준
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








    // 7.[관리자] 전체 후기 목록 관리
    public List<Map<String, Object>> getAllProgramReviewList() {
        return jobProgramAdminMapper.findAllProgramReviewList();
    }

    // 8.[관리자] 프로그램별 후기 목록
    public List<Map<String, Object>> getReviewListByProgramId(int programId) {
        return jobProgramAdminMapper.findReviewListByProgramId(programId);
    }


    // AJAX 후기 숨김 보임 처리
    public boolean toggleReviewHidden(Integer reviewId, String isVisible) {
        return jobProgramAdminMapper.updateReviewHidden(reviewId, isVisible) > 0;
    }





    // 9.[관리자] 대시보드
    // 1. 프로그램 통계 요약 카드 4개
    public int getTotalProgramCount() {
        return jobProgramAdminMapper.findTotalProgramCount();
    }

    public int getTotalReviewCount() {
        return jobProgramAdminMapper.findTotalReviewCount();
    }

    public double getReviewRate() {
        int reviewCount = jobProgramAdminMapper.findTotalReviewCount();
        int appliedCount = jobProgramAdminMapper.findTotalApplicationCount();
        return appliedCount == 0 ? 0 : Math.round((reviewCount * 100.0 / appliedCount) * 10) / 10.0;
    }

    public double getAverageRating() {
        return jobProgramAdminMapper.findAverageRating();
    }


    // 2. 프로그램 조회수 랭킹 Top 5
    public List<Map<String, Object>> getTopViewedPrograms() {
        return jobProgramAdminMapper.findTopViewedPrograms();
    }


    // 3. 프로그램 신청자 수 랭킹 Top 5
    public List<Map<String, Object>> getTopAppliedPrograms() {
        return jobProgramAdminMapper.findTopAppliedPrograms();
    }







    // 8. 카테고리별 평균 평점
    public List<CategoryAvgRatingDto> getCategoryAvgRatings() {
        return jobProgramAdminMapper.findCategoryAvgRatings();
    }

    // 9. 오늘 신청 프로그램 수 카드
    public int getTodayApplications() {
        return jobProgramAdminMapper.countTodayApplications();
    }

    // 10. 오늘 마감 프로그램 수 카드
    public int getTodayDeadlines() {
        return jobProgramAdminMapper.countTodayDeadlines();
    }

    // 11. 카테고리별 등록 프로그램 수 도넛 그래프
    public List<Map<String, Object>> getCategoryProgramCount() {
        return jobProgramAdminMapper.findCategoryProgramCount();
    }


    // 2] 월별 신청자 수 vs 수료율
    public List<Map<String, Object>> getMonthlyApplyCompleteStats() {
        List<Map<String, Object>> list = jobProgramAdminMapper.findMonthlyApplyCompleteStats();
        return list != null ? list : new ArrayList<>();
    }

    // 3] 일별 조회수 vs 신청수
    public List<Map<String, Object>> getDailyViewApplyStats() {
        List<Map<String, Object>> result = jobProgramAdminMapper.findDailyViewApplyStats();
        return result != null ? result : new ArrayList<>();
    }


    // 4] 일별 신청 및 마감 수 (최근 7일)
    public List<Map<String, Object>> getDailyApplyCloseStats() {
        List<Map<String, Object>> list = jobProgramAdminMapper.findDailyApplyCloseStats();
        return list != null ? list : new ArrayList<>();
    }
    // 5] 카테고리별 신청자 수 vs 수료자 수
    public List<Map<String, Object>> getCategoryApplyCompleteStats() {
        List<Map<String, Object>> result = jobProgramAdminMapper.findCategoryApplyCompleteStats();
        return result != null ? result : new ArrayList<>();
    }








}
