package com.choongang.univ.job.program.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.choongang.univ.job.program.dto.JobProgramAttendanceDetailDto;
import com.choongang.univ.job.program.dto.JobProgramDailyLectureDto;
import com.choongang.univ.job.program.dto.JobProgramDto;
import com.choongang.univ.job.program.service.JobProgramServiceImpl;
import com.choongang.univ.portal.auth.service.MemberRegisterService;
import com.choongang.univ.portal.dto.DepartmentDto;

@Controller
@RequestMapping("job/program/admin")
public class JobProgramAdminController {

    @Autowired
    private JobProgramServiceImpl jobProgramService;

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
        @RequestParam(value = "selectedDepartments", required = false) List<Integer> departmentIds) {

        // + 파일 업로드 아직 안함

        // 1. 프로그램 등록
        jobProgramService.registerProgram(jobProgramDto);

        // 2. 선택 학과 저장
        if(departmentIds != null && !departmentIds.isEmpty()) {
            jobProgramService.registerProgramDepartments(jobProgramDto.getProgramId(), departmentIds);
        }

        // 3. 프로그램 등록 - 상세이미지 리스트 등록
        jobProgramService.registerProgramDetailImage(jobProgramDto.getProgramId(), detailImageFiles);
       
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

        List<Map<String, Object>> programList = jobProgramService.getFilteredProgramList(searchKeyword, categoryId, applyStatus, runStatus);
        List<Map<String, Object>> categoryList = jobProgramService.getAllCategoryList();       
        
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

        jobProgramService.deleteProgramByProgramId(programId);
        redirectAttributes.addFlashAttribute("message", "프로그램이 삭제되었습니다.");
        return "redirect:/job/program/admin/showProgramListPage";
    }

    // 2. [관리자]프로그램 선택 항목 삭제
    @PostMapping("deleteSelectedPrograms")
    public String deleteSelectedPrograms(
        @RequestParam("programIds") List<Integer> programIds,
        RedirectAttributes redirectAttributes) {

        if (programIds != null && !programIds.isEmpty()) {
            jobProgramService.deleteProgramsByProgramIds(programIds);
            redirectAttributes.addFlashAttribute("message", "선택한 프로그램이 삭제되었습니다.");
        } else {
            redirectAttributes.addFlashAttribute("message", "삭제할 항목을 선택해주세요.");
        }

        return "redirect:/job/program/admin/showProgramListPage";
    }


    // 2. [관리자]프로그램 수정 페이지
    @RequestMapping("updateProgramPage")
    public String updateProgramPage(@RequestParam("programId") int programId, Model model) {
        JobProgramDto programDto = jobProgramService.getProgramById(programId);
        model.addAttribute("programDto", programDto);

        return "job/program/admin/updateProgramPage";
    }
    
    // 2. [관리자]프로그램 수정 프로세스
    @PostMapping("updateProgramProcess")
    public String updateProgramProcess(@ModelAttribute JobProgramDto jobProgramDto) {
        jobProgramService.updateProgram(jobProgramDto);

        return "redirect:/job/program/admin/showProgramListPage";
    }




    // 3.[관리자]출석 관리 목록 페이지
    @RequestMapping("showAttendanceListPage")
    public String showAttendanceListPage(Model model) {
        List<JobProgramDto> programList = jobProgramService.getAllPrograms();
        model.addAttribute("programList", programList);

        return "job/program/admin/showAttendanceListPage";
    }


        
    // 4.[관리자]출석 상세 관리
    // 출석 상세 정보 조회
    @RequestMapping("showAttendanceDetailPage")
    public String showAttendanceDetailPage(@RequestParam("programId") int programId,
                                       @RequestParam(value = "dailyLectureId", required = false) Integer dailyLectureId,
                                       Model model) {
        // 1. 프로그램 정보
        JobProgramDto program = jobProgramService.getProgramById(programId);
        model.addAttribute("program", program);
        model.addAttribute("programId", programId);
        model.addAttribute("dailyLectureId", dailyLectureId);

        // 2. 회차 목록 추가
        List<JobProgramDailyLectureDto> lectureList = jobProgramService.getLectureListByProgramId(programId);
        model.addAttribute("lectureList", lectureList);   

        // 3. 회차 선택 시에만 상세 출석 데이터 추가
        if (dailyLectureId != null) {
            List<JobProgramAttendanceDetailDto> attendanceList = jobProgramService.getAttendanceDetails(programId, dailyLectureId);
            model.addAttribute("attendanceList", attendanceList);
        }
        return "job/program/admin/showAttendanceDetailPage"; // HTML 파일명
    }


    // 4.[관리자]출석 상세 관리
    // 출석 출석 회차 정보 조회
    @RequestMapping("showAttendanceDetailRoundSelector")
    public String showAttendanceDetailRoundSelector(@RequestParam("programId") int programId,
                                        @RequestParam(value = "dailyLectureId", required = false) Integer dailyLectureId,
                                        Model model) {

        model.addAttribute("programId", programId);
        model.addAttribute("lectureList", jobProgramService.getLectureListByProgramId(programId));

        // 회차 선택 전에는 조회 안 함
        if (dailyLectureId != null) {
            List<JobProgramAttendanceDetailDto> attendanceList = jobProgramService.getAttendanceDetails(programId, dailyLectureId);
            model.addAttribute("attendanceList", attendanceList);
        }

        return "admin/attendanceDetailPage";
    }


}












