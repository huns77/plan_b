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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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

        return "job/program/admin/registerProgramPage";
    }

    // 1. [관리자]프로그램 등록 프로세스
    @RequestMapping("saveProgramDraft")
    public String saveProgramDraft(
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

        // 1. 1차 저장 (프로그램 기본 정보)
        int programId = jobProgramAdminService.registerProgram(jobProgramDto);

        // 선택 학과 저장
        if(departmentIds != null && !departmentIds.isEmpty()) {
            jobProgramAdminService.registerProgramDepartments(programId, departmentIds);
        }

        // 선택 학년 저장
        if (gradeLevelIds != null && !gradeLevelIds.isEmpty()) {
            jobProgramAdminService.registerProgramGrades(programId, gradeLevelIds);
        }

        // 2. 2차 저장 페이지로 이동 (세부 회차 정보) 
        return "redirect:/job/program/admin/registerLecturePlanPage?programId=" + programId;
    }


    // 파일 업로드
    @RequestMapping(value = "/registerProgramWithImagesProcess", method = RequestMethod.POST)
    public String registerProgramWithImagesProcess(
        @ModelAttribute JobProgramDto jobProgramDto,
        @RequestParam(value = "thumbnail", required = false) MultipartFile thumbnail,
        @RequestParam(value = "detailImageFiles", required = false) List<MultipartFile> detailImageFiles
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

            
            // 프로그램 정보 + 이미지 등록
            int programId = jobProgramAdminService.registerProgramWithImages(jobProgramDto, allFiles); // 서비스에서 리턴해준 programId 받아주자

            // 등록된 프로그램 ID 로 세부 회차 등록 페이지로 이동
            return "redirect:/job/program/admin/registerLecturePlanPage?programId=" + programId; // 1차 저장 후 세부 회차 등록 페이지로 이동

        } catch (Exception e) {
            e.printStackTrace();
            return "error/errorPage";
        }

    }


    @RequestMapping("registerLecturePlanPage")
    public String registerLecturePlanPage(
        @RequestParam("programId") int programId,
        Model model
    ) {
        JobProgramDto programDto = jobProgramAdminService.getProgramById(programId);
        List<JobProgramDailyLecturePlanDto> lectureList = jobProgramAdminService.getLecturePlanListByProgramId(programId);

        model.addAttribute("programDto", programDto);
        model.addAttribute("lectureList", lectureList);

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

        // 2. 세부 회차 정보 불러오기
        List<JobProgramDailyLecturePlanDto> lectureList = jobProgramAdminService.getLecturePlanListByProgramId(programId);

        // 2. 신청자 목록 불러오기
        List<Map<String, Object>> applicantList = jobProgramAdminService.getApplicantListWithAttendance(programId, dailyLectureId);


        model.addAttribute("program", program);
        model.addAttribute("programId", programId); // 필수인가여? 모르겠어.. 건드리기 무서웡. 일단 냅둘게.
        model.addAttribute("lectureList", lectureList);
        model.addAttribute("dailyLectureId", dailyLectureId);
        model.addAttribute("applicantList", applicantList);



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

}












