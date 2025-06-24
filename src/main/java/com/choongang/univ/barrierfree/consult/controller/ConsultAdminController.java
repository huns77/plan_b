package com.choongang.univ.barrierfree.consult.controller;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.ui.Model;

import com.choongang.univ.barrierfree.consult.dto.CounselorDto;
import com.choongang.univ.barrierfree.consult.dto.EducationDto;
import com.choongang.univ.barrierfree.consult.dto.ExperienceDto;
import com.choongang.univ.barrierfree.consult.dto.RealScheduleDto;
import com.choongang.univ.barrierfree.consult.dto.RepeatScheduleDto;
import com.choongang.univ.barrierfree.consult.service.consultServiceImpl;

@Controller
@RequestMapping("admin/barrierFree")
public class ConsultAdminController {

    @Autowired
    private consultServiceImpl consultService;

    @RequestMapping("counselorRegister")
    public String counselorRegister(Model model) {
        model.addAttribute("typeList", consultService.getTypeList());
        return "barrierFree/consult/counselorRegister";
    }
    // @RequestMapping("counselorRegisterProcess")
    // public String counselorRegisterProcess(
    // @ModelAttribute CounselorDto counselorDto,
    // @ModelAttribute EducationDto educationDto,
    // @ModelAttribute ExperienceDto experienceDto,
    // @RequestParam("uploadFiles") MultipartFile uploadFiles
    // ){
    // try{
    // if(uploadFiles!=null){
    // CounselorDto imageDto = consultService.saveImage(
    // uploadFiles.getBytes(),
    // uploadFiles.getOriginalFilename()
    // );
    // counselorDto.setProfileLink(imageDto.getProfileLink());
    // }
    // }catch(Exception e){
    // e.printStackTrace();
    // }

    // consultService.registerCounselor(counselorDto, educationDto, experienceDto);
    // return "redirect:/admin/barrierFree/counselorRegister";
    // }
    @RequestMapping("counselorRegisterProcess")
    public String counselorRegisterProcess(
            @ModelAttribute CounselorDto counselorDto,
            @ModelAttribute EducationDto educationDto,
            @RequestParam("uploadFiles") MultipartFile uploadFiles,
            @RequestParam("companyName") List<String> companyNames,
            @RequestParam("startDate") List<String> startDates,
            @RequestParam("endDate") List<String> endDates,
            @RequestParam("content") List<String> contents) {
        // 파일 저장
        try {
            if (uploadFiles != null && !uploadFiles.isEmpty()) {
                CounselorDto imageDto = consultService.saveImage(
                        uploadFiles.getBytes(),
                        uploadFiles.getOriginalFilename());
                counselorDto.setProfileLink(imageDto.getProfileLink());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // ExperienceDto 리스트 만들기
        List<ExperienceDto> experienceList = new ArrayList<>();
        for (int i = 0; i < companyNames.size(); i++) {
            ExperienceDto dto = new ExperienceDto();
            dto.setCompanyName(companyNames.get(i));
            dto.setContent(contents.get(i));

            if (startDates.get(i) != null && !startDates.get(i).isEmpty()) {
                dto.setStartDate(Date.valueOf(startDates.get(i)));
            }
            if (endDates.get(i) != null && !endDates.get(i).isEmpty()) {
                dto.setEndDate(Date.valueOf(endDates.get(i)));
            }

            experienceList.add(dto);
        }

        // 등록 서비스 호출
        consultService.registerCounselor(counselorDto, educationDto, experienceList);

        return "redirect:/admin/barrierFree/counselorRegister";
    }

    @RequestMapping("counselorList")
    public String counselorList() {

        return "barrierFree/consult/counselorList";
    }

    @RequestMapping("counselorDetail")
    public String counselorDetail(Model model, @RequestParam("id") int id) {
        Map<String, Object> counselorData = consultService.getCounselor(id);
        model.addAttribute("counselorData", counselorData);
        return "barrierFree/consult/counselorDetail";
    }

    @RequestMapping("scheduleFormRegister")
    public String scheduleFormRegister(Model model) {
        model.addAttribute("counselorList", consultService.getNameList());
        return "barrierFree/consult/scheduleFormRegister";
    }

    // @RequestMapping("realScheduleProcess")
    // public String realScheduleProcess(
    // @ModelAttribute RealScheduleDto realScheduleDto,
    // @RequestParam("counselorId") int counselorId,Model model) {
    // realScheduleDto.setCounselorId(counselorId);

    // boolean isDuplicated = consultService.isScheduleDuplicated(
    // counselorId,
    // realScheduleDto.getDate(),
    // realScheduleDto.getStartTime());

    // if (isDuplicated) {
    // model.addAttribute("error", "이미 해당 시간에 일정이 존재합니다.");
    // } else {
    // consultService.registerSingle(realScheduleDto);
    // model.addAttribute("success", "일정이 등록되었습니다.");
    // }

    // consultService.registerSingle(realScheduleDto);
    // return "redirect:/admin/barrierFree/scheduleFormRegister";
    // }
    @RequestMapping("realScheduleProcess")
    public String realScheduleProcess(
            @ModelAttribute RealScheduleDto realScheduleDto,
            @RequestParam("counselorId") int counselorId,
            Model model) {

        realScheduleDto.setCounselorId(counselorId);

        boolean isDuplicated = consultService.isScheduleDuplicated(
                counselorId,
                realScheduleDto.getDate(),
                realScheduleDto.getStartTime());

        if (isDuplicated) {
            model.addAttribute("alertMessage", "이미 해당 시간에 상담 일정이 존재합니다.");
            model.addAttribute("counselorList", consultService.getNameList()); // 뷰에 필요한 데이터 세팅
            return "barrierFree/consult/scheduleFormRegister"; // 뷰 바로 리턴
        }

        consultService.registerSingle(realScheduleDto);
        model.addAttribute("alertMessage", "일정이 성공적으로 등록되었습니다.");
        model.addAttribute("counselorList", consultService.getNameList()); // 뷰에 필요한 데이터 세팅
        return "barrierFree/consult/scheduleFormRegister"; // 뷰 바로 리턴
    }

    @RequestMapping("repeatScheduleProcess")
    public String repeatScheduleProcess(
            @ModelAttribute RepeatScheduleDto repeatScheduleDto,
            @RequestParam("counselorId") int counselorId) {
        repeatScheduleDto.setCounselorId(counselorId);
        consultService.registerRepeat(repeatScheduleDto);
        return "redirect:/admin/barrierFree/scheduleFormRegister";
    }

    @RequestMapping("realScheduleList")
    public String realScheduleList() {
        return "barrierFree/consult/realScheduleList";
    }

    @RequestMapping("reservationList")
    public String reservationList() {
        return "barrierFree/consult/reservationList";
    }

    @RequestMapping("reviewList")
    public String reviewList() {
        return "barrierFree/consult/reviewList";
    }

    @RequestMapping("dashBoard")
    public String dashBoard() {
        return "barrierFree/consult/dashBoard";
    }
}
