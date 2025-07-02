package com.choongang.univ.job.program.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.choongang.univ.job.program.dto.CategoryAvgRatingDto;
import com.choongang.univ.job.program.dto.JobProgramAttendanceDto;
import com.choongang.univ.job.program.dto.JobProgramDailyLecturePlanDto;
import com.choongang.univ.job.program.dto.JobProgramDetailImageDto;
import com.choongang.univ.job.program.dto.JobProgramDto;
import com.choongang.univ.job.program.service.JobProgramAdminServiceImpl;
import com.choongang.univ.portal.auth.service.MemberRegisterService;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.StudentDto;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("job/program/admin")
public class JobProgramAdminController {

    private final JobProgramAdminServiceImpl jobProgramAdminService; // 필드 주입 말고 생성자 주입 방식 사용해볼게요

    @Autowired
    private MemberRegisterService memberRegisterService; // 학과 목록 불러오느라 사용 좀 할게요!


    // 1. [관리자]프로그램 등록 페이지
    @RequestMapping("registerProgramPage")
    public String registerProgramPage(
        // @ModelAttribute("studentLoginInfo") AdministrationDto AdminLoginInfo,
        Model model) {

        // if(AdminLoginInfo == null) {  
        //     return "redirect:/portal/adminLoginPage?redirectUrl=/job/program/admin/registerProgramPage";
        // }

        // 1. 학과 목록 조회
        List<DepartmentDto> departmentList = memberRegisterService.getDepartmentList();
        
        // 2. html view에 전달
        model.addAttribute("departmentList", departmentList);
        model.addAttribute("currentMenu", "registerProgramPage");

        return "job/program/admin/registerProgramPage";
    }






    // 1. [관리자] 프로그램 정보 + 모집 대상 + 이미지 업로드 통합 등록
    @RequestMapping("registerProgramProcess") // saveProgramDraft 라고 했었어서, 그 이름으로 들어간 곳들 이름 바꿔주기
    public String registerProgramProcess(
        @ModelAttribute JobProgramDto jobProgramDto,
        @RequestParam(value = "departmentIds", required = false) List<Integer> departmentIds,
        @RequestParam(value = "gradeLevelIds", required = false) List<Integer> gradeLevelIds,
        @RequestParam(value = "thumbnail", required = false) MultipartFile thumbnail,
        @RequestParam(value = "detailImageFiles", required = false) List<MultipartFile> detailImageFiles
    ) {
        try {
            // 바인딩 주입
            jobProgramDto.setDepartmentIds(departmentIds); // 선택 학과
            jobProgramDto.setGradeCodes(gradeLevelIds); // 선택 학년

            System.out.println("중요글 여부: " + jobProgramDto.getIsHighlight());

            // 등록 처리 (프로그램 정보 + 대표이미지 + 상세이미지)
            int programId = jobProgramAdminService.registerFullProgram(jobProgramDto, thumbnail, detailImageFiles);

            return "redirect:/job/program/admin/adminRegisterProgramCompletePage?programId=" + programId;

        } catch (Exception e) {
            e.printStackTrace();
            return "error/errorPage";
        }

    }


    // 프로그램 등록 완료 페이지
    @RequestMapping("adminRegisterProgramCompletePage")
    public String adminRegisterProgramCompletePage(@RequestParam("programId") int programId, Model model) {
        JobProgramDto program = jobProgramAdminService.getProgramByProgramId(programId);

            System.out.println("🧾 카테고리명: " + program.getCategoryName());
    System.out.println("🖼️ 썸네일: " + program.getThumbnailPath());

        model.addAttribute("program", program);

        model.addAttribute("currentMenu", "adminRegisterProgramCompletePage");

        return "job/program/admin/adminRegisterProgramCompletePage";
    }




    // 세부 회차 등록
    @RequestMapping("registerLecturePlanPage")
    public String registerLecturePlanPage(
        @RequestParam("programId") int programId,
        Model model
    ) {
        JobProgramDto programDto = jobProgramAdminService.getProgramByProgramId(programId);
        List<JobProgramDailyLecturePlanDto> lectureList = jobProgramAdminService.getLecturePlanListByProgramId(programId);

        model.addAttribute("programDto", programDto);
        model.addAttribute("lectureList", lectureList);

        model.addAttribute("currentMenu", "registerLecturePlanPage");

        return "job/program/admin/registerLecturePlanPage";
    }






    // 2. [관리자]프로그램 목록 보기
    @RequestMapping("showProgramListPage")
    public String showProgramListPage(
        Model model,
        @RequestParam(name = "searchKeyword", required = false) String searchKeyword,
        @RequestParam(name = "categoryId", required = false) Integer categoryId,
        @RequestParam(name = "applyStatus", required = false) String applyStatus,
        @RequestParam(name = "runStatus", required = false) String runStatus
        ) {

        List<Map<String, Object>> programList = jobProgramAdminService.getFilteredProgramList(searchKeyword, categoryId, applyStatus, runStatus);
        List<Map<String, Object>> categoryList = jobProgramAdminService.getAllCategoryList();       
        
        model.addAttribute("programList", programList);
        model.addAttribute("categoryList", categoryList);
        model.addAttribute("searchKeyword", searchKeyword);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("applyStatus", applyStatus);
        model.addAttribute("runStatus", runStatus);

        model.addAttribute("currentMenu", "showProgramListPage");

        return "job/program/admin/showProgramListPage";
        
    }


    // 2. [관리자]프로그램 단건 삭제
    @RequestMapping("deleteProgram")
    public String deleteProgram(
        @RequestParam("programId") int programId, 
        RedirectAttributes redirectAttributes) {

        jobProgramAdminService.deleteProgramByProgramId(programId);
        redirectAttributes.addFlashAttribute("message", "프로그램이 삭제되었습니다.");
        return "redirect:/job/program/admin/showProgramListPage";
    }

    // 2. [관리자]프로그램 선택 항목 삭제
    @PostMapping("deleteSelectedPrograms")
    public String deleteSelectedPrograms(
        @RequestParam("programIds") List<Integer> programIds,
        RedirectAttributes redirectAttributes) {

        if (programIds != null && !programIds.isEmpty()) {
            jobProgramAdminService.deleteProgramsByProgramIds(programIds);
            redirectAttributes.addFlashAttribute("message", "선택한 프로그램이 삭제되었습니다.");
        } else {
            redirectAttributes.addFlashAttribute("message", "삭제할 항목을 선택해주세요.");
        }

        return "redirect:/job/program/admin/showProgramListPage";
    }


    // 2. [관리자]프로그램 수정 페이지
    @RequestMapping("updateProgramPage")
    public String updateProgramPage(@RequestParam("programId") int programId, Model model) {
        JobProgramDto programDto = jobProgramAdminService.getProgramByProgramId(programId);

        List<JobProgramDetailImageDto> detailImageList = jobProgramAdminService.getDetailImageListByProgramId(programId);

        model.addAttribute("programDto", programDto);
        model.addAttribute("departmentList", jobProgramAdminService.getAllDepartments());
        model.addAttribute("gradeLevelList", jobProgramAdminService.getAllGradeLevels());
        model.addAttribute("detailImageList", detailImageList);

        System.out.println("상세 이미지 리스트: " + detailImageList);

        model.addAttribute("currentMenu", "updateProgramPage");

        return "job/program/admin/updateProgramPage";
    }
    
    // 2. [관리자]프로그램 수정 프로세스
    @RequestMapping("updateProgramProcess")
    public String updateProgramProcess(
        @ModelAttribute JobProgramDto jobProgramDto,
        @RequestParam(value = "departmentIds", required = false) List<Integer> departmentIds,
        @RequestParam(value = "gradeCodes", required = false) List<Integer> gradeCodes,
        @RequestParam(name = "thumbnail", required = false) MultipartFile thumbnail,
        @RequestParam(name = "detailImageFiles", required = false) List<MultipartFile> detailImageFiles,
        @RequestParam(value = "deletedDetailImageIds", required = false) List<Integer> deletedDetailImageIds
    ) {
        try {
            // DTO 바인딩
            jobProgramDto.setDepartmentIds(departmentIds);
            jobProgramDto.setGradeCodes(gradeCodes);

            // 통합 수정 처리
            jobProgramAdminService.updateProgramWithImages(
                jobProgramDto,
                thumbnail,
                detailImageFiles,
                deletedDetailImageIds
            );

            return "redirect:/job/program/admin/showProgramListPage";

        } catch (Exception e) {
            e.printStackTrace();
            return "error/errorPage";
        }
    }





    // 3.[관리자]출석 관리 목록 페이지
    @RequestMapping("showAttendanceListPage")
    public String showAttendanceListPage(Model model) {
        List<JobProgramDto> programList = jobProgramAdminService.getAllPrograms();
        model.addAttribute("programList", programList);

        model.addAttribute("currentMenu", "showAttendanceListPage");

        return "job/program/admin/showAttendanceListPage";
    }


        
    // 4. [관리자] 출석 상세 관리
    // !!!!!신청자 목록 불러오기 (이름은 출석상세페이지인데, 현재는 사실상 신청자 목록 불러오기만 기능함)

    // 츨석 조회용
    // 출석 상세 페이지 진입 및 회차 선택 시 데이터 조회
    @RequestMapping("showAttendanceDetailPage")
    public String showAttendanceDetailPage(
            @RequestParam("programId") int programId,
            @RequestParam(value = "dailyLectureId", required = false) Integer dailyLectureId,
            Model model) {

        // 1. 프로그램 기본 정보 (상단에 프로그램 개요 출력용)
        JobProgramDto program = jobProgramAdminService.getProgramByProgramId(programId); // 프로그램 기본 정보

        // 2. 세부 회차 정보 불러오기
        List<JobProgramDailyLecturePlanDto> lectureList = jobProgramAdminService.getLecturePlanListByProgramId(programId);

        // 2. 신청자 목록 불러오기
        List<Map<String, Object>> applicantList = jobProgramAdminService.getApplicantListWithAttendance(programId, dailyLectureId);


        model.addAttribute("program", program);
        model.addAttribute("programId", programId); // 필수인가여? 모르겠어.. 건드리기 무서웡. 일단 냅둘게.
        model.addAttribute("lectureList", lectureList);
        model.addAttribute("dailyLectureId", dailyLectureId);
        model.addAttribute("applicantList", applicantList);


        model.addAttribute("currentMenu", "showAttendanceDetailPage");
        
        return "job/program/admin/showAttendanceDetailPage";
    }



    // 출석 저장용
    @RequestMapping("saveAttendance")
    public String saveAttendance(
        @RequestParam("programId") int programId,
        @RequestParam(value = "dailyLectureId", required = false) Integer dailyLectureId,
        @RequestParam Map<String, String> paramMap,
        RedirectAttributes redirectAttributes
    ) {
        System.out.println("[DEBUG] dailyLectureId = " + dailyLectureId);

        // 회차 선택 안 한 경우
        if (dailyLectureId == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "회차가 선택되지 않았습니다.");
            return "redirect:/job/program/admin/showAttendanceDetailPage?programId=" + programId;
        }

        // 출석 저장 로직
        List<JobProgramAttendanceDto> attendanceList = new ArrayList<>();
        int index = 0;

        while (paramMap.containsKey("studentIds[" + index + "]")) {
            JobProgramAttendanceDto dto = new JobProgramAttendanceDto();
            dto.setProgramId(programId);
            dto.setDailyLectureId(dailyLectureId);

            dto.setStudentId(Integer.parseInt(paramMap.get("studentIds[" + index + "]")));
            dto.setStatusCode(paramMap.getOrDefault("attendanceStatuses[" + index + "]", ""));
            dto.setAttendanceNote(paramMap.getOrDefault("attendanceNotes[" + index + "]", ""));

            attendanceList.add(dto);
            index++;
        }

        if (attendanceList.isEmpty()) {
            throw new IllegalArgumentException("신청자 정보가 없습니다.");
        }

        jobProgramAdminService.saveAttendance(attendanceList); // 1. 출석 저장
        System.out.println("출석 저장 후 수료 상태 반영 완료");

        jobProgramAdminService.updateCompletionStatus(programId); // 2. 수료 상태 자동 판단 (여기서 핵심!)
        redirectAttributes.addFlashAttribute("saveSuccess", true); // 3. 저장 완료 메시지

        return "redirect:/job/program/admin/showAttendanceDetailPage?programId=" + programId
                + "&dailyLectureId=" + dailyLectureId;
    }




    // 수료 여부 자동 업데이트
    @RequestMapping("updateCompletionStatus")
    public String updateCompletionStatus(@RequestParam("programId") int programId) {
        jobProgramAdminService.updateCompletionStatus(programId);
        return "수료 상태 업데이트 완료";
    }





    // 5.[관리자] 프로그램 2차 등록 (프로그램 세부 회차 정보 등록)
    // 세부 회차 등록 처리
    @PostMapping("saveLectureDraft")
    public String saveLecturePlan(@ModelAttribute JobProgramDailyLecturePlanDto jobProgramDailyLecturePlanDto) {
        jobProgramAdminService.registerLecturePlan(jobProgramDailyLecturePlanDto);
        return "redirect:/job/program/admin/registerLecturePlanPage?programId=" + jobProgramDailyLecturePlanDto.getProgramId();
    }


    // 세부 회차 삭제 처리
    @PostMapping("deleteLecturePlan")
    public String deleteLecturePlan(@RequestParam("dailyLectureId") int dailyLectureId,
                                @RequestParam("programId") int programId) {
        jobProgramAdminService.deleteLecturePlan(dailyLectureId);
        return "redirect:/job/program/admin/registerLecturePlanPage?programId=" + programId;
    }


    // 6.[관리자] 프로그램 + 세부회차정보 최종 등록 Commit
    @PostMapping("commitLecturePlanList")
    public String commitLecturePlanList(@RequestParam("programId") int programId) {

        // TODO: 필요 시 프로그램 상태를 '작성 완료' 로 업데이트하거나,
        // 다른 후처리 로직을 여기에 작성 (ex. 상태 변경: draft → complete)
        
        return "redirect:/job/program/admin/showProgramListPage";
    }









    // 7.[관리자] 전체 후기 목록 관리
    @RequestMapping("adminAllProgramReviewListPage")
    public String adminAllProgramReviewListPage(Model model) {
        List<Map<String, Object>> programList = jobProgramAdminService.getAllProgramReviewList();
        model.addAttribute("programList", programList);

        model.addAttribute("currentMenu", "adminAllProgramReviewListPage");

        return "job/program/admin/adminAllProgramReviewListPage";
    }



    
    // 8.[관리자] 프로그램별 후기 관리 페이지
    @RequestMapping("adminReviewListByProgramIdPage/{programId}")
    public String adminReviewListByProgramIdPage(@PathVariable("programId") int programId, Model model) {
        List<Map<String, Object>> reviewList = jobProgramAdminService.getReviewListByProgramId(programId);
        int reviewCount = reviewList.size();

        model.addAttribute("reviewList", reviewList);
        model.addAttribute("reviewCount", reviewCount);
        model.addAttribute("programId", programId);

        model.addAttribute("currentMenu", "adminReviewListByProgramIdPage");

        return "job/program/admin/adminReviewListByProgramIdPage";
    }





    // 9.[관리자] 대시보드
    @RequestMapping("programAdminDashboard")
    public String programAdminDashboard(Model model) {
        
        // 1. 프로그램 통계 요약 카드 4개
        model.addAttribute("totalProgramCount", jobProgramAdminService.getTotalProgramCount());
        model.addAttribute("totalReviewCount", jobProgramAdminService.getTotalReviewCount());
        model.addAttribute("reviewRate", jobProgramAdminService.getReviewRate());
        model.addAttribute("avgRating", jobProgramAdminService.getAverageRating());

        // 2. 프로그램 조회수 랭킹 Top 5
        model.addAttribute("topViewedPrograms", jobProgramAdminService.getTopViewedPrograms());

        // 3. 프로그램 신청자 수 랭킹 Top 5
        model.addAttribute("topAppliedPrograms", jobProgramAdminService.getTopAppliedPrograms());

        // 4. 프로그램 만족도 비교 (막대그래프)
        model.addAttribute("satisfactionList", jobProgramAdminService.getSatisfactionList());

        // 5. 카테고리별 등록 프로그램 수 + 현재 등록된 카테고리 개수 표시 (막대그래프)
        model.addAttribute("categoryCount", jobProgramAdminService.getCategoryCount());
        model.addAttribute("categoryProgramList", jobProgramAdminService.getCategoryProgramCountList());

        // 6. 카테고리별 조회수 순위 (Top 5)
        model.addAttribute("topCategoryViews", jobProgramAdminService.getTopCategoryViews());

        // 7. 월별 신청자 수 (꺾은선 그래프)
        model.addAttribute("monthlyApplyStats", jobProgramAdminService.getMonthlyApplyStats());

        // 8. 카테고리별 평균 평점
        List<CategoryAvgRatingDto> categoryAvgRatings = jobProgramAdminService.getCategoryAvgRatings();
        model.addAttribute("categoryAvgRatings", categoryAvgRatings);



        // 9. 오늘 신청 프로그램 수 카드
        int todayApplications = jobProgramAdminService.getTodayApplications();
        model.addAttribute("todayApplications", todayApplications);

        // 10. 오늘 마감 프로그램 수 카드
        int todayDeadlines = jobProgramAdminService.getTodayDeadlines();
        model.addAttribute("todayDeadlines", todayDeadlines);

        // 11. 카테고리별 등록 프로그램 수 도넛 그래프
        List<Map<String, Object>> categoryProgramCount = jobProgramAdminService.getCategoryProgramCount();
        model.addAttribute("categoryProgramCount", categoryProgramCount);

        model.addAttribute("currentMenu", "programAdminDashboard");


        return "job/program/admin/programAdminDashboard";
    }






    // 9.[관리자] 대시보드 2
    @RequestMapping("programAdminDashboard2")
    public String programAdminDashboard2(Model model) {
        
        // 1. 프로그램 통계 요약 카드 4개
        model.addAttribute("totalProgramCount", jobProgramAdminService.getTotalProgramCount());
        model.addAttribute("totalReviewCount", jobProgramAdminService.getTotalReviewCount());
        model.addAttribute("reviewRate", jobProgramAdminService.getReviewRate());
        model.addAttribute("avgRating", jobProgramAdminService.getAverageRating());

        // 2. 프로그램 조회수 랭킹 Top 5
        model.addAttribute("topViewedPrograms", jobProgramAdminService.getTopViewedPrograms());

        // 3. 프로그램 신청자 수 랭킹 Top 5
        model.addAttribute("topAppliedPrograms", jobProgramAdminService.getTopAppliedPrograms());

        // 4. 프로그램 만족도 비교 (막대그래프)
        model.addAttribute("satisfactionList", jobProgramAdminService.getSatisfactionList());

        // 5. 카테고리별 등록 프로그램 수 + 현재 등록된 카테고리 개수 표시 (막대그래프)
        model.addAttribute("categoryCount", jobProgramAdminService.getCategoryCount());
        model.addAttribute("categoryProgramList", jobProgramAdminService.getCategoryProgramCountList());

        // 6. 카테고리별 조회수 순위 (Top 5)
        model.addAttribute("topCategoryViews", jobProgramAdminService.getTopCategoryViews());

        // 7. 월별 신청자 수 (꺾은선 그래프)
        model.addAttribute("monthlyApplyStats", jobProgramAdminService.getMonthlyApplyStats());

        // 8. 카테고리별 평균 평점
        List<CategoryAvgRatingDto> categoryAvgRatings = jobProgramAdminService.getCategoryAvgRatings();
        model.addAttribute("categoryAvgRatings", categoryAvgRatings);



        // 9. 오늘 신청 프로그램 수 카드
        int todayApplications = jobProgramAdminService.getTodayApplications();
        model.addAttribute("todayApplications", todayApplications);

        // 10. 오늘 마감 프로그램 수 카드
        int todayDeadlines = jobProgramAdminService.getTodayDeadlines();
        model.addAttribute("todayDeadlines", todayDeadlines);

        // 11. 카테고리별 등록 프로그램 수 도넛 그래프
        List<Map<String, Object>> categoryProgramCount = jobProgramAdminService.getCategoryProgramCount();
        model.addAttribute("categoryProgramCount", categoryProgramCount);

        model.addAttribute("currentMenu", "programAdminDashboard2");


        return "job/program/admin/programAdminDashboard2";
    }



}












