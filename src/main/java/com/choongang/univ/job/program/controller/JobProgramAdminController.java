package com.choongang.univ.job.program.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.choongang.univ.job.program.dto.JobProgramAttendanceDetailDto;
import com.choongang.univ.job.program.dto.JobProgramAttendanceFormDto;
import com.choongang.univ.job.program.dto.JobProgramDailyLecturePlanDto;
import com.choongang.univ.job.program.dto.JobProgramDto;
import com.choongang.univ.job.program.service.JobProgramAdminServiceImpl;
import com.choongang.univ.portal.auth.service.MemberRegisterService;
import com.choongang.univ.portal.dto.DepartmentDto;

@Controller
@RequestMapping("job/program/admin")
public class JobProgramAdminController {

    @Autowired
    private JobProgramAdminServiceImpl jobProgramAdminService;

    @Autowired
    private MemberRegisterService memberRegisterService; // 학과 목록 불러오느라 사용 좀 할게요~


    // 1. [관리자]프로그램 등록 페이지
    @RequestMapping("registerProgramPage")
    public String registerProgramPage(Model model) {

        // 1. 학과 목록 조회
        List<DepartmentDto> departmentList = memberRegisterService.getDepartmentList();
        
        // 2. html view에 전달
        model.addAttribute("departmentList", departmentList);

        return "job/program/admin/registerProgramPage";
    }

    // 1. [관리자]프로그램 등록 프로세스
    @RequestMapping("registerProgramProcess")
    public String registerProgramProcess(
        @ModelAttribute JobProgramDto jobProgramDto,
        @RequestParam("detailImageFiles") List<MultipartFile> detailImageFiles,
        @RequestParam(value = "selectedDepartments", required = false) List<Integer> departmentIds,
        @RequestParam(value = "selectedGrades", required = false) List<Integer> gradeLevelIds,
        @RequestParam Map<String, String> paramMap) {

        // + 파일 업로드 아직 안함

        // 1. 프로그램 등록
        int programId = jobProgramAdminService.registerProgram(jobProgramDto);

        // 2. 선택 학과 저장
        if(departmentIds != null && !departmentIds.isEmpty()) {
            jobProgramAdminService.registerProgramDepartments(jobProgramDto.getProgramId(), departmentIds);
        }

        // 3. 선택 학년 저장
        if (gradeLevelIds != null && !gradeLevelIds.isEmpty()) {
            jobProgramAdminService.registerProgramGrades(programId, gradeLevelIds);
        }

        // 4. 프로그램 등록 - 상세이미지 리스트 등록
        jobProgramAdminService.registerProgramDetailImage(jobProgramDto.getProgramId(), detailImageFiles);

        // 5. 프로그램 등록 - 회차 등록
        // 회차 등록을 위한 빈 리스트 생성
        List<JobProgramDailyLecturePlanDto> lecturePlans = new ArrayList<>();

        // 회차 번호를 추적하기 위한 변수 초기화
        int sessionCounter = 1;
        while (true) {
            // 파라미터 맵에서 각 회차의 값 추출 (날짜, 시간, 제목, 설명)
            String dateStr = paramMap.get("sessionDate_" + sessionCounter);
            String timeStr = paramMap.get("sessionTime_" + sessionCounter);
            String title = paramMap.get("sessionTitle_" + sessionCounter);
            String description = paramMap.get("sessionDescription_" + sessionCounter);

            // 하나라도 값이 없으면 회차 등록 중단 (더 이상 회차가 없다는 의미)
            if (dateStr == null || timeStr == null || title == null || description == null) break;

            // 회차 정보를 담을 DTO 객체 생성
            JobProgramDailyLecturePlanDto dto = new JobProgramDailyLecturePlanDto();
            dto.setProgramId(programId); // 방금 등록된 프로그램 ID 설정
            dto.setLectureRound(sessionCounter); // 회차 번호 설정
            dto.setAttendanceDate(LocalDate.parse(dateStr));  // 날짜 파싱 후 설정
            dto.setDailyBeginsAt(LocalTime.parse(timeStr)); // 시작 시각 설정
            dto.setDailyEndsAt(LocalTime.parse(timeStr).plusHours(1)); // // 종료 시각은 시작시각 + 1시간으로 임시 지정
            dto.setDetailLectureTitle(title); // 강의 제목 설정
            dto.setDetailLectureDescription(description); // 강의 설명 설정

            // 리스트에 DTO 추가
            lecturePlans.add(dto);

            // 다음 회차로 증가
            sessionCounter++;
        }

        // 모든 회차 등록 정보를 서비스로 전달하여 DB에 저장
        jobProgramAdminService.registerLecturePlans(lecturePlans);
       
        return "redirect:/job/program/admin/showProgramListPage";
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
        JobProgramDto programDto = jobProgramAdminService.getProgramById(programId);
        model.addAttribute("programDto", programDto);

        return "job/program/admin/updateProgramPage";
    }
    
    // 2. [관리자]프로그램 수정 프로세스
    @PostMapping("updateProgramProcess")
    public String updateProgramProcess(@ModelAttribute JobProgramDto jobProgramDto) {
        jobProgramAdminService.updateProgram(jobProgramDto);

        return "redirect:/job/program/admin/showProgramListPage";
    }




    // 3.[관리자]출석 관리 목록 페이지
    @RequestMapping("showAttendanceListPage")
    public String showAttendanceListPage(Model model) {
        List<JobProgramDto> programList = jobProgramAdminService.getAllPrograms();
        model.addAttribute("programList", programList);

        return "job/program/admin/showAttendanceListPage";
    }


        
    // 4. [관리자] 출석 상세 관리
    // 츨석 조회용
    // 출석 상세 페이지 진입 및 회차 선택 시 데이터 조회
    @RequestMapping("showAttendanceDetailPage")
    public String showAttendanceDetailPage(
            @RequestParam("programId") int programId,
            @RequestParam(value = "dailyLectureId", required = false) Integer dailyLectureId,
            Model model) {

        // 1. 프로그램 기본 정보 (상단에 프로그램 개요 출력용)
        JobProgramDto program = jobProgramAdminService.getProgramById(programId);
        model.addAttribute("program", program);
        model.addAttribute("programId", programId);

        // 2. 회차 목록 조회 (드롭다운용)
        List<JobProgramDailyLecturePlanDto> lectureList = jobProgramAdminService.getLectureListByProgramId(programId);
        model.addAttribute("lectureList", lectureList);

        // 3. 출석 상태 코드 목록 조회 (드롭다운에서 상태명 출력용)
        model.addAttribute("statusCodeList", jobProgramAdminService.getAllAttendanceStatusCodes());

        // 4. 회차 선택된 경우 → 해당 회차 상세 + 출석 데이터 조회
        if (dailyLectureId != null) {
            model.addAttribute("dailyLectureId", dailyLectureId);

            // 4-1. 선택된 회차의 강의 정보
            JobProgramDailyLecturePlanDto selectedLecture = jobProgramAdminService.getLectureById(dailyLectureId);
            model.addAttribute("selectedLecture", selectedLecture);

            // 4-2. 선택된 회차의 출석 상세 정보
            List<JobProgramAttendanceDetailDto> attendanceList = jobProgramAdminService.getAttendanceDetails(programId, dailyLectureId);
            model.addAttribute("attendanceList", attendanceList);
        }

        return "job/program/admin/showAttendanceDetailPage";
    }

    // 출석 저장용
    @RequestMapping("saveAttendance")
    public String saveAttendance(
            @ModelAttribute JobProgramAttendanceFormDto form,
            RedirectAttributes redirectAttributes
    ) {
        jobProgramAdminService.saveAttendance(form.getAttendanceList());

        redirectAttributes.addAttribute("programId", form.getProgramId());
        redirectAttributes.addAttribute("dailyLectureId", form.getDailyLectureId());
        return "redirect:/job/program/admin/showAttendanceDetailPage";
    }



}












