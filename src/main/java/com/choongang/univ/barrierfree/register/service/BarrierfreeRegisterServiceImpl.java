package com.choongang.univ.barrierfree.register.service;

import java.io.File;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityInfoDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.barrierfree.register.mapper.BarrierfreeRegisterSqlMapper;

@Service
public class BarrierfreeRegisterServiceImpl {

    @Autowired
    private BarrierfreeRegisterSqlMapper barrierfreeRegisterSqlMapper;

    public void disabilityStudentRegister(BfRegisterDisabilityStudentDto disabilityStudentDto){
        barrierfreeRegisterSqlMapper.createDisabilityStudent(disabilityStudentDto);
    }

    public void disabilityInfoRegister(BfRegisterDisabilityInfoDto disabilityInfoDto){
        barrierfreeRegisterSqlMapper.createDisabilityInfo(disabilityInfoDto);
    }

    public BfRegisterDisabilityStudentDto selectDisabilityStudentByFindStdId(int findStdId){
        return barrierfreeRegisterSqlMapper.findDisabilityStudentByFindStdId(findStdId);
    }

    public BfRegisterDisabilityStudentDto saveDisabilityStudentPdf(MultipartFile file) {

        String uploadRootPath = "C:/uploadFiles/Barrierfree/Register/DisabilityStudent/";

        // 파일명 충돌 방지
        String uuid = UUID.randomUUID().toString();
        long currentTime = System.currentTimeMillis();
        String filename = uuid + "_" + currentTime;

        // 확장자
        String ext = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
        filename += ext;

        // 폴더 생성
        File dir = new File(uploadRootPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try {
            File targetFile = new File(dir, filename);
            file.transferTo(targetFile);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 경로 DTO에 저장
        BfRegisterDisabilityStudentDto dto = new BfRegisterDisabilityStudentDto();
        dto.setFileLink("/uploadFiles/Barrierfree/Register/DisabilityStudent/" + filename);
        return dto;
    }


}
