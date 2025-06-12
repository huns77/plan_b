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
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.internship.seminar.admin.service.SeminarRoomImageServiceImpl;
import com.choongang.univ.internship.seminar.dto.InternshipCategoryDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomDto;
import com.choongang.univ.internship.seminar.exrelation.service.SeminarExRelationServiceImpl;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.ExRelationDto;

import jakarta.servlet.http.HttpSession;
import net.coobird.thumbnailator.Thumbnails;

@RestController
@RequestMapping("api/seminarExRelation")
public class SeminarExRelationRestController {

    @Autowired
    private SeminarExRelationServiceImpl seminarExRelationServiceImpl;

    @Autowired
    private SeminarRoomImageServiceImpl seminarRoomImageServiceImpl;

    @Autowired
    @Qualifier("fileRootPath")
    private String rootPath;

    @PostMapping("seminarRegisters")
    public Map<String,Object> addSeminar(@RequestPart("data") InternshipSeminarDto dto, @RequestPart("file") MultipartFile file, HttpSession session){
        Map<String, Object> map = new HashMap<>();
        try{
            ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
            if(exRelationDto == null){
                map.put("result", "unauthorized");
                return map;
            }
            String saveFileName = makePhotoLocation(
                file.getBytes(),
                file.getOriginalFilename(),
                String.valueOf(dto.getAgencyId()),
                "agency"
            );
            dto.setStatus("승인대기");
            dto.setAgencyId(exRelationDto.getId());
            dto.setImage(saveFileName);
            seminarExRelationServiceImpl.addSeminar(dto);
            map.put("result", "success");
        }
        catch(Exception e){
            e.printStackTrace();
            map.put("result","fail");
        }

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
    private String makePhotoLocation(byte[] buffer, String originalFilename, String id, String actorCate) {

            String fileDirPathString = rootPath + "/" + actorCate + "/" + id + "/";

            File fileDirPath = new File(fileDirPathString);
            if (!fileDirPath.exists()) {
                fileDirPath.mkdirs();
            }

            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd");
            String fileNameByDate = simpleDateFormat.format(new Date());

            String uuid = UUID.randomUUID().toString();
            long currentTime = System.currentTimeMillis();
            String fileNameByUUIDAndTime = uuid + "_" + currentTime;

            String fileName = fileNameByDate + "_" + fileNameByUUIDAndTime;
            String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
            fileName += ext;

            ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer);
            try {
                Thumbnails.of(inputStream).scale(1.0)
                        .toFile(fileDirPathString + fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }

            return fileName;
    }

    @GetMapping("seminarList")
    public List<InternshipSeminarDto> getSeminarList(HttpSession session){
        ExRelationDto ex = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if(ex == null){
            return List.of();
        }
        
        return seminarExRelationServiceImpl.findSeminarByagencyId(ex.getId());
    }
}
