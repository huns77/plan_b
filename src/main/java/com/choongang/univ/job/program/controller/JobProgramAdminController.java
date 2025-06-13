package com.choongang.univ.job.program.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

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


    // [관리자]프로그램 등록 페이지
    @RequestMapping("registerProgramPage")
    public String registerProgramPage(Model model) {
        // 1. 학과 목록 조회
        List<DepartmentDto> departmentList = memberRegisterService.getDepartmentList();

        // 2. html view로 전달
        model.addAttribute("departmentList", departmentList);

        return "job/program/admin/registerProgramPage";
    }

    // [관리자]프로그램 등록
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
       
        return "redirect:/job/program/admin/programListPage";
    }

}
