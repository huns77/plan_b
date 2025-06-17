package com.choongang.univ.barrierfree.consult.controller;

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
    public String counselorRegister(Model model){
        model.addAttribute("typeList",consultService.getTypeList());
        return "barrierFree/consult/counselorRegister";
    }
    @RequestMapping("counselorRegisterProcess")
    public String counselorRegisterProcess(
        @ModelAttribute CounselorDto counselorDto,
        @ModelAttribute EducationDto educationDto,
        @ModelAttribute ExperienceDto experienceDto,
        @RequestParam("uploadFiles") MultipartFile uploadFiles
    ){
        try{
            if(uploadFiles!=null){
                CounselorDto imageDto = consultService.saveImage(
                    uploadFiles.getBytes(),
                    uploadFiles.getOriginalFilename()
                );
                counselorDto.setProfileLink(imageDto.getProfileLink());
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        consultService.registerCounselor(counselorDto, educationDto, experienceDto);
        return "redirect:/admin/barrierFree/counselorRegister";
    }

    @RequestMapping("counselorList")
    public String counselorList(){
        
        return "barrierFree/consult/counselorList";
    }

    @RequestMapping("counselorDetail")
    public String counselorDetail(Model model,@RequestParam("id") int id){
        Map<String,Object> counselorData = consultService.getCounselor(id);
        model.addAttribute("counselorData", counselorData);
        return "barrierFree/consult/counselorDetail";
    }

    @RequestMapping("scheduleFormRegister")
    public String scheduleFormRegister(Model model){
        model.addAttribute("counselorList", consultService.getNameList());
        return "barrierFree/consult/scheduleFormRegister";
    }

    @RequestMapping("realScheduleProcess")
    public String realScheduleProcess(
        @ModelAttribute RealScheduleDto realScheduleDto,
        @RequestParam("counselorId") int counselorId
    ){
        realScheduleDto.setCounselorId(counselorId);
        consultService.registerSingle(realScheduleDto);
        return "redirect:/admin/barrierFree/scheduleFormRegister";
    }

    @RequestMapping("repeatScheduleProcess")
    public String repeatScheduleProcess(
        @ModelAttribute RepeatScheduleDto repeatScheduleDto,
        @RequestParam("counselorId") int counselorId
    ){
        repeatScheduleDto.setCounselorId(counselorId);
        consultService.registerRepeat(repeatScheduleDto);
        return "redirect:/admin/barrierFree/scheduleFormRegister";
    }

    @RequestMapping("realScheduleList")
    public String realScheduleList(){
        return "barrierFree/consult/realScheduleList";
    }

    @RequestMapping("reservationList")
    public String reservationList(){
        return "barrierFree/consult/reservationList";
    }

    @RequestMapping("reviewList")
    public String reviewList(){
        return "barrierFree/consult/reviewList";
    }

    @RequestMapping("dashBoard")
    public String dashBoard(){
        return "barrierFree/consult/dashBoard";
    }
}
