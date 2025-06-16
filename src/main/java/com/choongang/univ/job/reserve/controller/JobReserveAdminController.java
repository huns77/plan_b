package com.choongang.univ.job.reserve.controller;

import java.util.List;
import java.util.Map;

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



@Controller
@RequestMapping("job/reserve/admin")
public class JobReserveAdminController {

    @Autowired
    private JobReserveAdminServiceImpl jobReserveAdminService;

    // 
    @RequestMapping("roomList")
    public String roomList(Model model){
        List<JobCollegeDto>collegeList = jobReserveAdminService.getAllColleges();
        model.addAttribute("collegeList", collegeList);

        return "job/reserve/admin/roomList";
    }

    // 강의실 등록 
    @RequestMapping("registerPage")
    public String resgisterPage(Model model){
        List<JobCollegeDto>collegeList = jobReserveAdminService.getAllColleges();    
        model.addAttribute("collegeList", collegeList);

        return "job/reserve/admin/registerPage";    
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
                String collegeName = jobReserveAdminService.selectCollegeName(roomDto.getBuildingId());
                String savedFileName = jobReserveAdminService.saveImage(buffer, img.getOriginalFilename(), collegeName);
                roomDto.setImgLink(savedFileName); // 대표 이미지 링크 DTO에 저장
            }

            // 2. Room 등록 → room_id 얻기
            int roomId = jobReserveAdminService.registerRoomAndGetId(roomDto);

            // 3. 상세 이미지 저장
            for (MultipartFile file : imgLists) {
                if (!file.isEmpty()) {
                    byte[] buffer = file.getBytes();
                    String collegeName = jobReserveAdminService.selectCollegeName(roomDto.getBuildingId());
                    String savedFileName = jobReserveAdminService.saveImage(buffer, file.getOriginalFilename(), collegeName+"detail");
                    jobReserveAdminService.insertRoomImageService(roomId, savedFileName);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/error";
        }

        return "redirect:/job/reserve/admin/roomList";
    }

    // public String registerSuccess(){

    // }


    // 강의실 관리
    // public String 


    // 강의실 정보 수정

    // 강의실 정보 삭제


}
