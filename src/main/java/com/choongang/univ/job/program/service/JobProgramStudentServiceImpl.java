package com.choongang.univ.job.program.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.program.dto.JobProgramApplicationDto;
import com.choongang.univ.job.program.dto.JobProgramApplyDto;
import com.choongang.univ.job.program.dto.JobProgramDailyLecturePlanDto;
import com.choongang.univ.job.program.dto.JobProgramDto;
import com.choongang.univ.job.program.dto.JobProgramReviewDto;
import com.choongang.univ.job.program.dto.LoginStudentDto;
import com.choongang.univ.job.program.mapper.JobProgramStudentMapper;

@Service
public class JobProgramStudentServiceImpl {

    @Autowired
    private JobProgramStudentMapper jobProgramStudentMapper;

    // 로그인
    public LoginStudentDto login(String studentNo, String password) {
        return jobProgramStudentMapper.findByStudentIdAndPassword(studentNo, password);
    }   





    // // 1. [학생] 전체 프로그램 목록 조회
    // public List<Map<String, Object>> getAllRegisteredProgramList() {
    //     List<Map<String, Object>> list = jobProgramStudentMapper.findAllRegisteredProgramList();
    //     convertDateTimeFields(list);
    //     return list;
    // }

    // // 1. [학생] 접수 상태 필터 기반 조회
    // public List<Map<String, Object>> getProgramListByApplyStatues(List<String> applyStatusList) {
    //     List<Map<String, Object>> list = jobProgramStudentMapper.findProgramListByApplyStatuses(applyStatusList);
    //     convertDateTimeFields(list);
    //     return list;
    // }

    // // 1. [학생] 카테고리 필터 기반 조회
    // public List<Map<String, Object>> getProgramListByCategory(String category) {
    //     List<Map<String, Object>> list = jobProgramStudentMapper.findProgramListByCategory(category);
    //     convertDateTimeFields(list); // 카테고리 필터링 구현인데 왜 날짜, 시간 나오냐는 의문에 대한 답: 프로그램 조회 시 상세정보 출력 때문에
    //     return list;
    // }


    // 1. [학생] 전체 프로그램 목록 조회 (접수 + 카테고리 필터 + 신청인원 진행바 추가?)
    public List<Map<String, Object>> getProgramListByFilter(Map<String, Object> filter, List<String> applyStatusList, String category, Integer studentId) {
        return jobProgramStudentMapper.findProgramListByFilter(filter, applyStatusList, category, studentId);
    }


    // 날짜 및 시간 필드 변환 처리 (내가 dto말고 map을 선택했기에...흑흑)
    private void convertDateTimeFields(List<Map<String, Object>> list) {
        for (Map<String, Object> program : list) {
            Object runStartDate = program.get("runStartDate");
            if (runStartDate instanceof java.sql.Date) {
                program.put("runStartDate", ((java.sql.Date) runStartDate).toLocalDate());
            }

            Object runEndDate = program.get("runEndDate");
            if (runEndDate instanceof java.sql.Date) {
                program.put("runEndDate", ((java.sql.Date) runEndDate).toLocalDate());
            }

            Object beginsAt = program.get("beginsAt");
            if (beginsAt instanceof java.sql.Time) {
                program.put("beginsAt", ((java.sql.Time) beginsAt).toLocalTime());
            }

            Object endsAt = program.get("endsAt");
            if (endsAt instanceof java.sql.Time) {
                program.put("endsAt", ((java.sql.Time) endsAt).toLocalTime());
            }

            Object createdAt = program.get("createdAt");
            if (createdAt instanceof java.sql.Timestamp) {
                program.put("createdAt", ((java.sql.Timestamp) createdAt).toLocalDateTime());
            }
        }
    }



    // 2. [학생] 프로그램 상세 조회
    public Map<String, Object> getProgramDetailByProgramId(int programId) {
        // 프로그램 상세 정보 단건
        Map<String, Object> program = jobProgramStudentMapper.findProgramDetailByProgramId(programId);
        
        // 날짜 변환
        Object applyStartDate = program.get("applyStartDate");
        if (applyStartDate instanceof java.sql.Date) {
            program.put("applyStartDate", applyStartDate.toString());
        }
        Object applyEndDate = program.get("applyEndDate");
        if (applyEndDate instanceof java.sql.Date) {
            program.put("applyEndDate", applyEndDate.toString());
        }
        Object runStartDate = program.get("runStartDate");
        if (runStartDate instanceof java.sql.Date) {
            program.put("runStartDate", runStartDate.toString());
        }
        Object runEndDate = program.get("runEndDate");
        if (runEndDate instanceof java.sql.Date) {
            program.put("runEndDate", runEndDate.toString());
        }
        
        return program;
    }


    // 상세 이미지 리스트
    public List<String> getProgramDetailImagesByProgramId(int programId) {
        return jobProgramStudentMapper.findDetailImagesByProgramId(programId);
    }

    // 모집 학과
    public List<String> getTargetDepartmentNamesByProgramId(int programId) {
        return jobProgramStudentMapper.findTargetDepartmentNamesByProgramId(programId);
    }

    // 모집 학년
    public List<String> getTargetGradeLevelNamesByProgramId(int programId) {
        return jobProgramStudentMapper.findTargetGradeLevelNamesByProgramId(programId);
    }






    // 3. [학생] 프로그램 신청
    public String applyToProgram(JobProgramApplyDto jobProgramApplyDto) {
        int programId = jobProgramApplyDto.getProgramId();

        int currentApplicantCount = jobProgramStudentMapper.findCurrentApplicantCount(programId);
        int recruitLimitCount = jobProgramStudentMapper.findRecruitLimitCount(programId);

        if(currentApplicantCount >= recruitLimitCount) {
            return "full"; // 정원 초과
        }

        // 신청 상태 등 기본값 설정
        if(!"Y".equals(jobProgramApplyDto.getAgreedToPrivacy())) {
            jobProgramApplyDto.setAgreedToPrivacy("N");
        }

        jobProgramApplyDto.setApplyStatus("신청");
        jobProgramApplyDto.setIsCompleted("N"); // 수료 여부인데 일단은 넣어두자

        jobProgramStudentMapper.insertProgramApply(jobProgramApplyDto);
        
        return "ok";
    }

    // 프로그램 신청 여부 체크
    public boolean isStudentApplied(int programId, int studentId) {
        int count = jobProgramStudentMapper.countStudentApplication(programId, studentId);
        return count > 0;
    }






    // 4. [학생] 프로그램 신청 내역
    // 학생 프로그램 신청 내역 조회
    // public List<Map<String, Object>> getEnrichedAppliedProgramListByStudentId(int studentId) {

    //     List<JobProgramApplicationDto> rawList = jobProgramStudentMapper.findAppliedProgramListByStudentId(studentId);
    //     List<Map<String, Object>> result = new ArrayList<>();

    //     LocalDate today = LocalDate.now();

    //     for (JobProgramApplicationDto jobProgramApplicationDto : rawList) {
    //         Map<String, Object> map = new HashMap<>();
    //         map.put("applyId", jobProgramApplicationDto.getApplyId());
    //         map.put("programId", jobProgramApplicationDto.getProgramId());
    //         map.put("programTitle", jobProgramApplicationDto.getProgramTitle());
    //         map.put("runStartDate", jobProgramApplicationDto.getRunStartDate());
    //         map.put("runEndDate", jobProgramApplicationDto.getRunEndDate());

    //         boolean isRunning = !today.isBefore(jobProgramApplicationDto.getRunStartDate()) && !today.isAfter(jobProgramApplicationDto.getRunEndDate());
    //         boolean isEnded = today.isAfter(jobProgramApplicationDto.getRunEndDate());
    //         boolean isCompleted = "Y".equals(jobProgramApplicationDto.getIsCompleted());
    //         boolean hasWrittenReview = "Y".equals(jobProgramApplicationDto.getIsReviewed());

    //         map.put("isRunning", isRunning);
    //         map.put("isEnded", isEnded);
    //         map.put("isCompleted", isCompleted);
    //         map.put("hasWrittenReview", hasWrittenReview);

    //         result.add(map);
    //     }

    //     return result;
    // }
    public List<JobProgramApplicationDto> findAppliedProgramListByStudentId(int studentId) {
        
        List<JobProgramApplicationDto> appliedList = jobProgramStudentMapper.findAppliedProgramListByStudentId(studentId);

        LocalDate today = LocalDate.now();

        for (JobProgramApplicationDto program : appliedList) {

            boolean isRunning = false;
            boolean isEnded = false;

            if (program.getRunStartDate() != null && program.getRunEndDate() != null) {
                isRunning = !today.isBefore(program.getRunStartDate()) && !today.isAfter(program.getRunEndDate());
                isEnded = today.isAfter(program.getRunEndDate());
            }

            program.setIsRunning(isRunning ? "Y" : "N");
            program.setIsEnded(isEnded ? "Y" : "N");
        }

    

        return appliedList;
    }




    // 학생 프로그램 신청 상태별 count 계산 로직
    public Map<String, Integer> getApplicationStatusCounts(List<Map<String, Object>> programList) {

        int applyCount = 0; // 진행 예정
        int runningCount = 0; // 진행 중
        int completeCount = 0; // 수료 완료

        // 진행 상태에 따라 카운트 증가
        for (Map<String, Object> program : programList) {
            if (Boolean.TRUE.equals(program.get("isRunning"))) {
                runningCount++;
            } else if (!Boolean.TRUE.equals(program.get("isEnded"))) {
                applyCount++; // 진행 예정
            }

            if (Boolean.TRUE.equals(program.get("isCompleted"))) {
                completeCount++;
            }
        }

        // Map에 넣어줘야 Thymeleaf에서 쓸 수 있음
        Map<String, Integer> counts = new HashMap<>();
        counts.put("applyCount", applyCount);
        counts.put("runningCount", runningCount);
        counts.put("completeCount", completeCount);

        return counts;
    } 


    // 리뷰 작성
    public void saveReview(JobProgramReviewDto jobProgramReviewDto) {
        jobProgramStudentMapper.registerReview(jobProgramReviewDto);
    }




    // 후기 미리보기 목록 출력
    public List<Map<String, Object>> getRecentVisibleReviewListByProgramId(int programId, int limit) {
        return jobProgramStudentMapper.findRecentVisibleReviewListByProgramId(programId, limit);
    }

    // AJAX 후기 더보기 버튼 누르면 뜨는 후기 전체 목록 모달
    public List<Map<String, Object>> getVisibleReviewList(int programId) {
        return jobProgramStudentMapper.getVisibleReviewListInfo(programId);
    }


    // 추천 프로그램 3개 가져오기
    public List<Map<String, Object>> getRecommendedProgramListByCategoryId(int currentProgramId, int categoryId) {
        return jobProgramStudentMapper.findRandomProgramListByCategoryId(currentProgramId, categoryId);
    }



    // 신청 인원 / 정원 진행바
    public List<JobProgramDto> getAllProgramListWithApplicantCount() {
        return jobProgramStudentMapper.findAllProgramListWithApplicantCount();
    }






    // 스크랩
    // 스크랩 추가
    public void scrap(int programId, int studentId) {
        jobProgramStudentMapper.insertScrap(programId, studentId);
    }

    // 스크랩 제거
    public void unscrap(int programId, int studentId) {
        jobProgramStudentMapper.deleteScrap(programId, studentId);
    }

    // 스크랩 여부
    public boolean isMyScrap(int programId, int studentId) {
        return jobProgramStudentMapper.countMyScrap(programId, studentId) > 0;
    }



    
    // 조회수
    public void increaseProgramViewCount(int programId) {
        jobProgramStudentMapper.increaseProgramViewCount(programId);
    }


    // 세부회차정보 확인
    public List<JobProgramDailyLecturePlanDto> getLecturePlanListByProgramId(int programId) {
        return jobProgramStudentMapper.findLecturePlanListByProgramId(programId);
    }






    // 달력형 보기
    public List<JobProgramDto> getProgramListForCalendar() {
        return jobProgramStudentMapper.findProgramListForCalendar();
    }

}
