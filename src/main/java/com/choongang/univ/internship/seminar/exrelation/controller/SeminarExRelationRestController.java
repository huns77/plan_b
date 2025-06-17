package com.choongang.univ.internship.seminar.exrelation.controller;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.internship.seminar.admin.service.SeminarRoomImageServiceImpl;
import com.choongang.univ.internship.seminar.dto.InternshipCategoryDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomDto;
import com.choongang.univ.internship.seminar.exrelation.service.SeminarExRelationServiceImpl;
import com.choongang.univ.internship.seminar.student.service.SeminarListStudentService;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;
import net.coobird.thumbnailator.Thumbnails;

@RestController
@RequestMapping("api/seminarExRelation")
public class SeminarExRelationRestController {
    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    @Autowired
    private SeminarExRelationServiceImpl seminarExRelationServiceImpl;

    @Autowired
    private SeminarRoomImageServiceImpl seminarRoomImageServiceImpl;


    @PostMapping("seminarRegisters")
    public Map<String, Object> addSeminar(
        @RequestPart("data") InternshipSeminarDto dto,
        @RequestPart(value = "file", required = false) MultipartFile file,
        HttpSession session,
        @RequestParam(value = "ignoreImageCheck", required = false) String ignoreImageCheck
    ) {
        Map<String, Object> map = new HashMap<>();
        try {
            // 1. 로그인 체크
            ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
            if (exRelationDto == null) {
                map.put("result", "unauthorized");
                return map;
            }

            // 2. 수용인원 체크
            int count = seminarRoomImageServiceImpl.seminarRoomCapacity(dto.getSeminarRoomId());
            if (dto.getCapacity() > count) {
                map.put("result", "capacityFail");
                return map;
            }

            // 3. 이미지 체크
            if (file == null || file.isEmpty()) {
                if (!"true".equals(ignoreImageCheck)) {
                    map.put("result", "notImage");
                    return map;
                }
            }

            // 4. 기본 세팅
            dto.setStatus("승인대기");
            dto.setAgencyId(exRelationDto.getId());

            // 5. 이미지가 있을 때만 저장 처리
            if (file != null && !file.isEmpty()) {
                // 파일 저장 경로 설정
                String saveDir = fileRootPath + "seminar/";
                File dir = new File(saveDir);
                if (!dir.exists()) dir.mkdirs();

                // 파일 저장
                String originalFileName = file.getOriginalFilename();
                String fileName = UUID.randomUUID() + "_" + originalFileName;
                String filePath = saveDir + "/" + fileName;

                file.transferTo(new File(filePath));

                // 상대 경로 DTO에 세팅 (웹에서 접근할 수 있는 경로)
                String relativePath = "/uploadFiles/seminar/" + fileName;
                dto.setImage(relativePath);
            }

            // 6. DB 저장
            seminarExRelationServiceImpl.addSeminar(dto);
            map.put("result", "success");

        } catch (Exception e) {
            e.printStackTrace();
            map.put("result", "fail");
        }
        return map;
    }

    @GetMapping("/capResult")
    public Map<String,Object> getCapacity(@RequestParam("roomId")int id){
        Map<String,Object> map = new HashMap<>();
        
        int cap = seminarRoomImageServiceImpl.seminarRoomCapacity(id);
        map.put("cap", cap);
        return map;
    }

    @GetMapping("seminarCategory")
    public List<InternshipCategoryDto> setCategory(){
        List<InternshipCategoryDto> lists =  seminarExRelationServiceImpl.findCategory();
        return lists;
    }
    @GetMapping("seminarRooms")
    public List<InternshipSeminarRoomDto> setRooms(){
        //AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        List<InternshipSeminarRoomDto> list = seminarRoomImageServiceImpl.getAllSeminarRooms();
        return list;
    }

    @GetMapping("seminarList")
    public List<InternshipSeminarDto> getSeminarList(HttpSession session){
        ExRelationDto ex = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if(ex == null){
            return List.of();
        }
        return seminarExRelationServiceImpl.findSeminarByagencyId(ex.getId());
    }

    @GetMapping("reservedTimes")
    public List<String> getSeminar(@RequestParam("date")String date){
        List<String> getDate = seminarExRelationServiceImpl.getReservedTimesByDate(date);
        return getDate;
    }

    @PostMapping("getSeminarById")  
    public InternshipSeminarDto getSeminarById(@RequestParam("id")int id){
        InternshipSeminarDto dto = seminarExRelationServiceImpl.getSeminarById(id);
        System.out.println(dto);
        return dto;
    }
}
