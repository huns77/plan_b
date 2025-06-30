package com.choongang.univ.job.reserve.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.job.reserve.dto.JobCollegeDto;
import com.choongang.univ.job.reserve.dto.JobRoomDto;
import com.choongang.univ.job.reserve.service.JobReserveAdminServiceImpl;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;



@Controller
@RequestMapping("job/reserve/admin")
public class JobReserveAdminController {

    @Autowired
    private JobReserveAdminServiceImpl jobReserveAdminService;

    @RequestMapping("reserveList")
    public String reserveList(HttpSession session,Model model){
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        model.addAttribute("currentMenu", "reserveList");
        if(administrationDto != null){
        List<JobCollegeDto>collegeList = jobReserveAdminService.getAllColleges();
        model.addAttribute("collegeList", collegeList);
            
        return "job/reserve/admin/reserveList";
        }
        return "redirect:/portal/adminLoginPage";
    }

    @RequestMapping("refund")
    public String refund(HttpSession session,Model model){
        model.addAttribute("currentMenu", "refund");
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto != null){            
        return "job/reserve/admin/refund";
        }
        return "redirect:/portal/adminLoginPage";
    }

    @RequestMapping("roomList")
    public String roomList(Model model,HttpSession session){
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        model.addAttribute("currentMenu", "roomList");
        if(administrationDto != null){
        List<JobCollegeDto>collegeList = jobReserveAdminService.getAllColleges();
        model.addAttribute("collegeList", collegeList);

        return "job/reserve/admin/roomList";
        }
        return "redirect:/portal/adminLoginPage";
    }

    // 강의실 등록 
    @RequestMapping("registerPage")
    public String resgisterPage(Model model,HttpSession session){
        model.addAttribute("currentMenu", "roomList");
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto != null){
        List<JobCollegeDto>collegeList = jobReserveAdminService.getAllColleges();    
        model.addAttribute("collegeList", collegeList);

        return "job/reserve/admin/registerPage";              
        }
        return "redirect:/portal/adminLoginPage";
    }

    @RequestMapping("registerProcess")
    public String registerRoom(
        @ModelAttribute JobRoomDto roomDto,
        @RequestParam("img") MultipartFile img,
        @RequestParam("imgLists") List<MultipartFile> imgLists
    ) {
        try {
            // 1. 대표 이미지 저장
            if (!img.isEmpty()) {
                byte[] buffer = img.getBytes();
                String savedFileName = jobReserveAdminService.saveImage(buffer, img.getOriginalFilename(), "main");
                roomDto.setImgLink(savedFileName); // 대표 이미지 링크 DTO에 저장
            }

            // 2. Room 등록 → room_id 얻기
            int roomId = jobReserveAdminService.registerRoomAndGetId(roomDto);

            // 3. 상세 이미지 저장
            for (MultipartFile file : imgLists) {
                if (!file.isEmpty()) {
                    byte[] buffer = file.getBytes();                    
                    String savedFileName = jobReserveAdminService.saveImage(buffer, file.getOriginalFilename(), "detail");
                    jobReserveAdminService.insertRoomImageService(roomId, savedFileName);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/error";
        }

        return "redirect:/job/reserve/admin/roomList";
    }

    @RequestMapping("updatePage")
    public String updatePage(Model model,@RequestParam("roomId") int id ,HttpSession session){ // roomId
        model.addAttribute("currentMenu", "roomList");
        // 강의실 Dto 가져오기
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto != null){
        List<JobCollegeDto>collegeList = jobReserveAdminService.getAllColleges();    
        JobRoomDto jobRoomDto = jobReserveAdminService.roomDtoService(id);
        int selectedCollegeId = jobReserveAdminService.getCollegeIdService(jobRoomDto.getBuildingId());
        model.addAttribute("collegeList", collegeList);        
        model.addAttribute("JobRoomDto", jobReserveAdminService.roomDtoService(id)) ;
        model.addAttribute("collegeId", selectedCollegeId);
        return "job/reserve/admin/updatePage";        
        }
        return "redirect:/portal/adminLoginPage";        
    }

    @RequestMapping("updateProcess")
    public String updateProcess(@ModelAttribute JobRoomDto jobRoomDto){
        System.out.println(jobRoomDto.getBuildingId());
        jobReserveAdminService.updateRoomDtoService(jobRoomDto);

        return "redirect:/job/reserve/admin/roomList";
    }
    
    // 강의실 정보 삭제 - 삭제시 예약한 학생이 있을 확률 99
    // 삭제시 예약은 취소처리되고 , 
    // 삭제로 인한 취소와 본인 취소를 구분지어 마이페이지 들어갈시에 분기 구분해서 정리

    @RequestMapping("statistics")
    public String statistics(HttpSession session, Model model){
        model.addAttribute("currentMenu", "statistics");
        int totalReserveCount = jobReserveAdminService.countReserveService();
        int sum = jobReserveAdminService.countSumReserve();
        model.addAttribute("totalReserveCount", totalReserveCount);
        model.addAttribute("sum", sum);
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto != null){
            // 모델에 통계 기본적으로 뭐 가져올지 고려
            // 

        return "job/reserve/admin/statistics";              
        }
        return "redirect:/portal/adminLoginPage";        
    }
}
