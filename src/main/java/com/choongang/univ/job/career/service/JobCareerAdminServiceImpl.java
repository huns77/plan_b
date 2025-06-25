package com.choongang.univ.job.career.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Year;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.career.dto.JobCareerCompanyTypeDto;
import com.choongang.univ.job.career.dto.JobCareerExternalCompanyDto;
import com.choongang.univ.job.career.dto.JobCareerIndustryMiddleSectorDto;
import com.choongang.univ.job.career.dto.JobCareerIndustrySectorDto;
import com.choongang.univ.job.career.mapper.JobCareerAdminMapper;
import com.choongang.univ.portal.dto.ExRelationDto;

import net.coobird.thumbnailator.Thumbnails;

@Service
public class JobCareerAdminServiceImpl {
    @Autowired
    JobCareerAdminMapper jobCareerAdminMapper;

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    public List<JobCareerIndustrySectorDto> getAllIndustrySectorDto() {
        List<JobCareerIndustrySectorDto> industrySectorDtoList = jobCareerAdminMapper.findAllIndustrySectorDto();
        // System.out.println(industrySectorDtoList);
        return industrySectorDtoList;
    }

    public List<JobCareerIndustryMiddleSectorDto> getIndustryMiddleSectorList(int industrySectorId) {
        List<JobCareerIndustryMiddleSectorDto> industryMiddleSectorDtoList = jobCareerAdminMapper.findIndustryMiddleSectorListBySectorId(industrySectorId);
        // System.out.println(industrySectorDtoList);
        return industryMiddleSectorDtoList;
    }

    // 기업 등록할 때 아이디값 불러오려고 기업 회원 있는지 검색
    public Integer findLatestId() {
        return jobCareerAdminMapper.findLatestId();
    }

    // 올해 값 문자열로
    public String getThisYearToString() {
        Year currentYear = Year.now();
        String yearString = currentYear.toString();
        return yearString;
    }

    public List<JobCareerCompanyTypeDto> findAllJobCareerCompanyTypeDto() {
        List<JobCareerCompanyTypeDto> CompanyTypeList = jobCareerAdminMapper.findAllJobCareerCompanyTypeDto();
        // System.out.println(CompanyTypeList);
        return CompanyTypeList;
    }

    // public void registerCompany(JobCareerExternalCompanyDto companyDto, String accountName, String password, ExRelationDto exRelationDto) {
    public void registerCompany(JobCareerExternalCompanyDto companyDto, ExRelationDto exRelationDto) {
        jobCareerAdminMapper.registerCompany(exRelationDto);
        System.out.println("이거 외부관계자 번호여야 하는데 " + exRelationDto.getId());
        companyDto.setRelationId(exRelationDto.getId());
        jobCareerAdminMapper.registerCompanyInfo(companyDto);

    }

    // 주소 결합 메서드
    public String mergeAddress(String basic, String detail) {
        if (detail == null || detail.trim().isEmpty()) {
            return basic;
        }
        return basic + "detailAddrIdentifier" + detail;
    }


    public Map<String, Object> saveImage( byte[] buffer, String originalFileName) {
        // 라이브러리 사용
        // Thumbnailator - 얘 잘 사용하면 생각보다 이미지 관련해서 많은 것 할 수 있음

        // 나중을 위해 원본 이름으로 저장x(파일 충돌 막으려고)
        String uploadRootPath = "c:/uploadFiles/";

        // 파일명 충돌 회피 : 랜덤 + 시간 조합
        // 핵심은 랜덤과 시간으로 대부분 조합함..
        String uuid = UUID.randomUUID().toString(); // 굉장히 큰 문자열로 만들어줌 그럼에도 있을 예외를 위해 더 확률 낮춰주려고 시간을 조합함..
        long currentTime = System.currentTimeMillis(); // 시간을 밀리세컨드 단위로 해줌...

        String filename = uuid + "_" + currentTime; // 문자열 만듦

        // 확장자 붙이기
        // 확장자 추출 - 걍 사용자가 올리는 이름에서 잘라내기로 함.. (더 세밀하게 드가면 진짜 확장자랑 비교하고 그래야 함)
        String ext = originalFileName.substring(originalFileName.lastIndexOf("."));
        filename += ext;

        // 날짜별 폴더 생성
        // 날짜를 문자로 바꿀 거
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd/"); // 슬래시 넣은 이유는 폴더 구조 만들려고
        // 근데 위에 것만으로 안됨
        String todayPath = simpleDateFormat.format(new java.util.Date()); // 아래 두개로 하나 이걸로 하나 비슷 -> 앗 로컬데이트는 오류 나서 이걸로 감
        // simpleDateFormat.format(LocalDateTime.now());
        // String todayPath = simpleDateFormat.format(LocalDate.now());

        File fileTodayPath = new File(uploadRootPath + todayPath); // 이런 이름을 가진 파일 객체를 생성

        // 폴더도 깊게 드가면 파일임. 이런 파일이 존재하지 않으면 생성하라
        if(!fileTodayPath.exists()) {
            fileTodayPath.mkdirs();
        }

        // 저장하는 코드
        ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer); // 썸네일레이터에서 바이트 자체론 스트림 못만들어서 배열 만듦..
        try {
            // System.out.println(originalFileName);
            Thumbnails.of(inputStream)
                .scale(1.0)
                .toFile(uploadRootPath + todayPath + filename);
        } catch(Exception e) {
            e.printStackTrace();
        }

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("originalFilename", originalFileName);
        resultMap.put("location", todayPath + filename);

        return resultMap;


    }




}
