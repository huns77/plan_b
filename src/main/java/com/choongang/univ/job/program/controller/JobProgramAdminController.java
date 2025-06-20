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
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.choongang.univ.job.program.dto.JobProgramAttendanceDetailDto;
import com.choongang.univ.job.program.dto.JobProgramAttendanceFormDto;
import com.choongang.univ.job.program.dto.JobProgramDailyLecturePlanDto;
import com.choongang.univ.job.program.dto.JobProgramDetailImageDto;
import com.choongang.univ.job.program.dto.JobProgramDto;
import com.choongang.univ.job.program.service.JobProgramAdminServiceImpl;
import com.choongang.univ.portal.auth.service.MemberRegisterService;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.StudentDto;

@Controller
@RequestMapping("job/program/admin")
public class JobProgramAdminController {

    @Autowired
    private JobProgramAdminServiceImpl jobProgramAdminService;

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

        return "job/program/admin/registerProgramPage";
    }

    // 1. [관리자]프로그램 등록 프로세스
    @RequestMapping("registerProgramProcess")
    public String registerProgramProcess(
        @ModelAttribute JobProgramDto jobProgramDto,
        @ModelAttribute JobProgramDetailImageDto jobProgramDetailImageDto,
        @RequestParam(value = "departmentIds", required = false) List<Integer> departmentIds,
        @RequestParam(value = "gradeLevelIds", required = false) List<Integer> gradeLevelIds,
        @RequestParam Map<String, String> paramMap) {

        // 바인딩 수동 주입
        jobProgramDto.setDepartmentIds(departmentIds);
        jobProgramDto.setGradeCodes(gradeLevelIds);

        // 로그 확인
        System.out.println(" 학과 ID 리스트: " + jobProgramDto.getDepartmentIds());
        System.out.println(" 학년 코드 리스트: " + jobProgramDto.getGradeCodes());

        // 1. 프로그램 등록
        int programId = jobProgramAdminService.registerProgram(jobProgramDto);

        // 2. 선택 학과 저장
        if(departmentIds != null && !departmentIds.isEmpty()) {
            jobProgramAdminService.registerProgramDepartments(programId, departmentIds);
        }

        // 3. 선택 학년 저장
        if (gradeLevelIds != null && !gradeLevelIds.isEmpty()) {
            jobProgramAdminService.registerProgramGrades(programId, gradeLevelIds);
        }



        // 6. 회차 등록
        List<JobProgramDailyLecturePlanDto> lecturePlans = new ArrayList<>();
        int sessionCounter = 1;
        while (true) {
            String dateStr = paramMap.get("sessionDate_" + sessionCounter);
            String timeStr = paramMap.get("sessionTime_" + sessionCounter);
            String title = paramMap.get("sessionTitle_" + sessionCounter);
            String description = paramMap.get("sessionDescription_" + sessionCounter);

            if (dateStr == null || timeStr == null || title == null || description == null) break;

            JobProgramDailyLecturePlanDto dto = new JobProgramDailyLecturePlanDto();
            dto.setProgramId(programId);
            dto.setLectureRound(sessionCounter);
            dto.setAttendanceDate(LocalDate.parse(dateStr));
            dto.setDailyBeginsAt(LocalTime.parse(timeStr));
            dto.setDailyEndsAt(LocalTime.parse(timeStr).plusHours(1));
            dto.setDetailLectureTitle(title);
            dto.setDetailLectureDescription(description);

            lecturePlans.add(dto);
            sessionCounter++;
        }
        jobProgramAdminService.registerLecturePlans(lecturePlans);

        return "redirect:/job/program/admin/showProgramListPage";
    }


    // 파일 업로드
    @RequestMapping(value = "/registerProgramWithImagesProcess", method = RequestMethod.POST)
    public String registerProgramWithImagesProcess(
        @ModelAttribute JobProgramDto jobProgramDto,
        @RequestParam("thumbnail") MultipartFile thumbnail,
        @RequestParam("detailImageFiles") List<MultipartFile> detailImageFiles
    ) {

        System.out.println("=== 컨트롤러 진입 확인 ==="); // 이거 찍히는지 먼저 확인
        try {
            List<MultipartFile> allFiles = new ArrayList<>();
            if (thumbnail != null && !thumbnail.isEmpty()) {
                allFiles.add(thumbnail);
            }
            if (detailImageFiles != null) {
                allFiles.addAll(detailImageFiles);
            }

            jobProgramAdminService.registerProgramWithImages(jobProgramDto, allFiles);
            return "redirect:/job/program/admin/showProgramListPage"; // 등록 후 목록 페이지로 이동

        } catch (Exception e) {
            e.printStackTrace();
            return "error/errorPage"; // 오류 발생 시 에러 페이지로 이동
        }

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

        List<JobProgramDetailImageDto> detailImageList = jobProgramAdminService.getDetailImageListByProgramId(programId);

        model.addAttribute("programDto", programDto);
        model.addAttribute("departmentList", jobProgramAdminService.getAllDepartments());
        model.addAttribute("gradeLevelList", jobProgramAdminService.getAllGradeLevels());
        model.addAttribute("detailImageList", detailImageList);

        System.out.println("상세 이미지 리스트: " + detailImageList);

        return "job/program/admin/updateProgramPage";
    }
    
    // 2. [관리자]프로그램 수정 프로세스
    // 이미지 기능 구현 버전
    @RequestMapping("updateProgramProcess")
    public String updateProgramProcess(
        @ModelAttribute JobProgramDto jobProgramDto,
        @RequestParam(value = "departmentIds", required = false) List<Integer> departmentIds,
        @RequestParam(value = "gradeCodes", required = false) List<Integer> gradeCodes,
        @RequestParam Map<String, String> paramMap,
        @RequestParam(name = "thumbnail", required = false) MultipartFile thumbnail,
        @RequestParam(name = "detailImageFiles", required = false) List<MultipartFile> detailImageFiles,
        @RequestParam(value = "deletedDetailImageIds", required = false) List<Integer> deletedDetailImageIds
    ) {
        // 수동 바인딩
        jobProgramDto.setDepartmentIds(departmentIds);
        jobProgramDto.setGradeCodes(gradeCodes);

        // 1. 대표 이미지 저장 (변경?)
        try {
            if (thumbnail != null && !thumbnail.isEmpty()) {
                String thumbnailPath = jobProgramAdminService.saveFile(thumbnail); // 내부 메서드 또는 서비스 메서드 사용
                jobProgramDto.setThumbnailPath(thumbnailPath);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 2. 프로그램 정보 수정
        jobProgramAdminService.updateProgram(jobProgramDto);

        // 3. 상세 이미지 추가
        try {
            if (detailImageFiles != null && !detailImageFiles.isEmpty()) {
                for (MultipartFile file : detailImageFiles) {
                    if (file.isEmpty()) continue;

                    String detailPath = jobProgramAdminService.saveFile(file);

                    JobProgramDetailImageDto jobProgramDetailImageDto = new JobProgramDetailImageDto();
                    jobProgramDetailImageDto.setProgramId(jobProgramDto.getProgramId());
                    jobProgramDetailImageDto.setDetailImagePath(detailPath);

                    jobProgramAdminService.registerDetailImage(jobProgramDetailImageDto);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 4. 상세 이미지 삭제
        jobProgramAdminService.deleteDetailImageByDetailImageId(deletedDetailImageIds);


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
    // !!!!!신청자 목록 불러오기 (이름은 출석상세페이지인데, 현재는 사실상 신청자 목록 불러오기만 기능함)

    // 츨석 조회용
    // 출석 상세 페이지 진입 및 회차 선택 시 데이터 조회
    @RequestMapping("showAttendanceDetailPage")
    public String showAttendanceDetailPage(
            @RequestParam("programId") int programId,
            @RequestParam(value = "dailyLectureId", required = false) Integer dailyLectureId,
            Model model) {

        // 1. 프로그램 기본 정보 (상단에 프로그램 개요 출력용)
        JobProgramDto program = jobProgramAdminService.getProgramById(programId); // 프로그램 기본 정보

        // 2. 신청자 목록 불러오기
        List<Map<String, Object>> applicantList = jobProgramAdminService.getApplicantsByProgramId(programId);


        model.addAttribute("program", program);
        model.addAttribute("programId", programId);
        model.addAttribute("applicantList", applicantList);

        // // 2. 회차 목록 조회 (드롭다운용)
        // List<JobProgramDailyLecturePlanDto> lectureList = jobProgramAdminService.getLectureListByProgramId(programId);
        // model.addAttribute("lectureList", lectureList);

        // 3. 출석 상태 코드 목록 조회 (드롭다운에서 상태명 출력용)
        // model.addAttribute("statusCodeList", jobProgramAdminService.getAllAttendanceStatusCodes());

    //     // 4. 회차 선택된 경우 → 해당 회차 상세 + 출석 데이터 조회
    //     if (dailyLectureId != null) {
    //         model.addAttribute("dailyLectureId", dailyLectureId);

    //         // 4-1. 선택된 회차의 강의 정보
    //         JobProgramDailyLecturePlanDto selectedLecture = jobProgramAdminService.getLectureById(dailyLectureId);
    //         model.addAttribute("selectedLecture", selectedLecture);

    //         // 4-2. 선택된 회차의 출석 상세 정보
    //         List<JobProgramAttendanceDetailDto> attendanceList = jobProgramAdminService.getAttendanceDetails(programId, dailyLectureId);
    //         model.addAttribute("attendanceList", attendanceList);
    //     }

        return "job/program/admin/showAttendanceDetailPage";
    }




    // // 출석 저장용
    // @RequestMapping("saveAttendance")
    // public String saveAttendance(@ModelAttribute JobProgramAttendanceFormDto jobProgramAttendanceFormDto) {
    //     jobProgramAdminService.saveAttendance(jobProgramAttendanceFormDto);
    //     return "redirect:/job/program/admin/showAttendanceDetailPage?programId=" + jobProgramAttendanceFormDto.getProgramId();
    // }







}












