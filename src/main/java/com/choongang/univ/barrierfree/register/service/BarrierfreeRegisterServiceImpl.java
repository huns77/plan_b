package com.choongang.univ.barrierfree.register.service;

import java.io.File;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.register.dto.BfRegisterAskHelperDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityInfoDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterHelperStatusDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterHelperStudentDto;
import com.choongang.univ.barrierfree.register.mapper.BarrierfreeRegisterSqlMapper;
import com.choongang.univ.portal.dto.SemesterDto;

@Service
public class BarrierfreeRegisterServiceImpl {

    @Autowired
    private BarrierfreeRegisterSqlMapper barrierfreeRegisterSqlMapper;

    // 학생 등록
    public void disabilityStudentRegister(BfRegisterDisabilityStudentDto disabilityStudentDto){
        barrierfreeRegisterSqlMapper.createDisabilityStudent(disabilityStudentDto);
    }

    // 학생 정보 등록
    public void disabilityInfoRegister(BfRegisterDisabilityInfoDto disabilityInfoDto){
        barrierfreeRegisterSqlMapper.createDisabilityInfo(disabilityInfoDto);
    }

    // 학생 id로 장애학생 등록정보 찾기
    public BfRegisterDisabilityStudentDto getDisabilityStudentByFindStdId(int findStdId){
        return barrierfreeRegisterSqlMapper.findDisabilityStudentByFindStdId(findStdId);
    }

    // 장애학생이 도우미 신청 등록
    public void AskHelperRegister(BfRegisterAskHelperDto askHelperDto){
        barrierfreeRegisterSqlMapper.createAskHelper(askHelperDto);
    }

    // 신청일 기준 다음학기에 등록 (장애학생, 도우미학생 신청 및 매칭)
    public SemesterDto getNextSemester(){
        return barrierfreeRegisterSqlMapper.findNextSemester(LocalDateTime.now());
    }

    // 장애학생 중복 신청 방지
    public boolean checkAskHelper(int dsId, int semesterId) {
        BfRegisterAskHelperDto askHelper = barrierfreeRegisterSqlMapper.findAskHelperByDsId(dsId, semesterId);
        return askHelper != null;
    }

    // 도우미 학생 등록
    public void helperStudentRegister(BfRegisterHelperStudentDto helperStatusDto){
        barrierfreeRegisterSqlMapper.createHelperStudent(helperStatusDto);
    }

    // 도우미학생 중복 신청 방지
    public boolean checkHelperStudent(int findStdId, int semesterId) {
        BfRegisterHelperStudentDto helperStudent = barrierfreeRegisterSqlMapper.findHelperStudentBySemesterId(findStdId, semesterId);
        return helperStudent != null;
    }


    // 장애인 증명서용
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

    // 장애학생 - 도우미 신청용
    public BfRegisterAskHelperDto saveAskHelperPdf(MultipartFile file) {

        String uploadRootPath = "C:/uploadFiles/Barrierfree/Register/AskHelperPdf/";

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
        BfRegisterAskHelperDto dto = new BfRegisterAskHelperDto();
        dto.setFileLink("/uploadFiles/Barrierfree/Register/AskHelperPdf/" + filename);
        return dto;
    }

    // 도우미 학생 지원용
    public BfRegisterHelperStudentDto saveHelperStudentPdf(MultipartFile file) {

        String uploadRootPath = "C:/uploadFiles/Barrierfree/Register/HelperStudentPdf/";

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
        BfRegisterHelperStudentDto dto = new BfRegisterHelperStudentDto();
        dto.setFileLink("/uploadFiles/Barrierfree/Register/HelperStudentPdf/" + filename);
        return dto;
    }

}
