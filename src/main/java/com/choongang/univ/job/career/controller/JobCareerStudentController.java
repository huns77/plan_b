package com.choongang.univ.job.career.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.job.career.dto.JobCareerApplicationDto;
import com.choongang.univ.job.career.dto.JobCareerEmploymentTypeDto;
import com.choongang.univ.job.career.dto.JobCareerMajorWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.job.career.dto.JobCareerResumeDto;
import com.choongang.univ.job.career.service.JobCareerCompanyServiceImpl;
import com.choongang.univ.job.career.service.JobCareerStudentServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/career/student")
public class JobCareerStudentController {
    @Autowired
    private JobCareerStudentServiceImpl jobCareerStudentService;
    @Autowired
    private JobCareerCompanyServiceImpl jobCareerCompanyService;

    @RequestMapping("resumeRegiserPage")
    public String resumeRegiserPage(
        HttpSession session,
        Model model
    ) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        model.addAttribute("currentMenu", "resumeListPage");

        if(studentDto == null) {
            // return "redirect:/portal/studentLoginPage";
            return "redirect:/portal/studentLoginPage?redirectUrl=/job/career/student/resumeRegiserPage";
        }
        model.addAttribute("studentDto", studentDto);
        System.out.println(studentDto);

        // 로그인에서 학생 정보 받아와서 학생의 학적 정보 다 가져오기..
        // System.out.println("resumeRegiserPage studentLoginInfo " + studentDto);

        // 가져올거
        // 지원자 이름, 생년월일, 성별, 연락처, 이메일, 주소, 주전공, (있으면) 부전공, 재학상태 (여기는 한 테이블), 입학일 -> 이거는 그냥 세션 가져오면 됨... 부전공 없으면 0
        // 주전공, 부전공 이름 불러오면서 학생 정보도 또 불러옴...
        Map<String,Object> majorData = jobCareerStudentService.findStudentMajorName(studentDto.getId());
        Date entranceDate = (Date) majorData.get("entrance_year");
        String entranceYear = entranceDate.toString().substring(0, 4) + "-03-01";
        majorData.put("entrance_year", entranceYear);
        model.addAttribute("majorData", majorData);

        // 재학상태가 grad면 졸업, enrolled면 재학 -> 이것도 졸업은 날짜 끌고 오려면 졸업 테이블 가야하네
        if(studentDto.getStatus().equals("grad")) {
            Map<String,Object> gradDate = jobCareerStudentService.findStudentGraduatedDate(studentDto.getId());
            model.addAttribute("gradDate", gradDate.get("date"));
        } else {
            model.addAttribute("gradDate", "");
        }

        // 성적평점 (각각 다른 테이블)
        Map<String,Object> gradeAvg =  jobCareerStudentService.findStudentGradeAVG(studentDto.getId());
        if (gradeAvg != null) {
            model.addAttribute("gradeAvg", gradeAvg.get("avg_grade"));
            System.out.println("gradeAvg " + gradeAvg);
        }

        System.out.println(model);

        return "job/career/student/resumeRegiserPage";
    }

    @RequestMapping("registerResumeProcess")
    public String registerResumeProcess(
        HttpSession session,
        Model model,
        @ModelAttribute JobCareerResumeDto jobCareerResumeDto,
        @RequestParam("basicAddress") String basicAddress,
        @RequestParam(value = "detailAddress", required = false) String detailAddress,
        @RequestParam(value = "resumeFile", required = false) MultipartFile resumeFile,
        @RequestParam(value = "photoInput", required = false) MultipartFile photoInput
    ) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if(studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/job/career/student/resumeRegiserPage";
        }

        model.addAttribute("currentMenu", "resumeListPage");

        if(resumeFile != null) {
            // 파일 업로드
            System.out.println("getName " + resumeFile.getName());
            System.out.println("getOriginalFilename " + resumeFile.getOriginalFilename());
            System.out.println("getContentType " + resumeFile.getContentType());
            System.out.println("getSize " + resumeFile.getSize());

            try{
                // 데이터가 채워진 경우
                Map<String,Object> fileData = jobCareerStudentService.saveFile(resumeFile.getBytes(), resumeFile.getOriginalFilename());
                // ArticleImageDto articleImageDto = jobCareerStudentService.saveImage(resumeFile.getBytes(), resumeFile.getOriginalFilename());
                // articleImageDtoList.add(articleImageDto);
                // System.out.println(fileData);
                jobCareerResumeDto.setFileLink((String)fileData.get("location"));
                jobCareerResumeDto.setOriginalFilename((String)fileData.get("originalFilename"));
                System.out.println(jobCareerResumeDto);
            } catch(Exception e) {
                e.printStackTrace();
            }

        }

        if(photoInput != null) {
            // 증명사진 업로드
            System.out.println("getName " + photoInput.getName());
            System.out.println("getOriginalFilename " + photoInput.getOriginalFilename());
            System.out.println("getContentType " + photoInput.getContentType());
            System.out.println("getSize " + photoInput.getSize());

            try{
                // 데이터가 채워진 경우
                Map<String,Object> fileData = jobCareerStudentService.saveImage(photoInput.getBytes(), photoInput.getOriginalFilename());
                // ArticleImageDto articleImageDto = jobCareerStudentService.saveImage(resumeFile.getBytes(), resumeFile.getOriginalFilename());
                // articleImageDtoList.add(articleImageDto);
                // System.out.println(fileData);
                jobCareerResumeDto.setImageLink((String)fileData.get("imageLink"));
                jobCareerResumeDto.setOriginalImagename((String)fileData.get("originalImagename"));
                // System.out.println(jobCareerResumeDto);
            } catch(Exception e) {
                e.printStackTrace();
            }

        }

        String fullAddress = jobCareerStudentService.mergeAddress(basicAddress, detailAddress);

        jobCareerResumeDto.setStudentId(studentDto.getId());
        jobCareerResumeDto.setAddress(fullAddress);
        System.out.println(jobCareerResumeDto);
        // 이력서 관리로
        jobCareerStudentService.registerResume(jobCareerResumeDto);
        return "redirect:/job/career/student/resumeListPage";
    }

    @RequestMapping("resumeListPage")
    public String resumeListPage(
        HttpSession session,
        Model model
    ) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if(studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/job/career/student/resumeListPage";
        }
        model.addAttribute("currentMenu", "resumeListPage");

        // System.out.println("resumeListPage studentDto " + studentDto);
        // 해당 학생의 이력서 목록 불러오기... 제목, 등록일, 최종수정일만 있으면 됨...
        List<JobCareerResumeDto> jobCareerResumeDtoList = jobCareerStudentService.findResumeListByStudentId(studentDto.getId());
        model.addAttribute("jobCareerResumeDtoList", jobCareerResumeDtoList);

        // 날짜 포맷터 설정
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 포맷팅된 날짜만 포함한 Map 리스트 만들기
        List<Map<String, Object>> formattedDateList = new ArrayList<>();
        for (JobCareerResumeDto resume : jobCareerResumeDtoList) {
            Map<String, Object> dateMap = new HashMap<>();

            // 포맷팅된 날짜만 추가
            if (resume.getCreatedAt() != null) {
                String formattedCreatedAt = resume.getCreatedAt().format(formatter);
                dateMap.put("formattedCreatedAt", formattedCreatedAt);  // 포맷된 createdAt 값을 설정
            }

            // updatedAt이 null이면 null을 그대로 넣고, 아니면 포맷팅된 날짜를 넣음
            if (resume.getUpdatedAt() != null) {
                String formattedUpdatedAt = resume.getUpdatedAt().format(formatter);
                dateMap.put("formattedUpdatedAt", formattedUpdatedAt);  // 포맷된 updatedAt 값을 설정
            } else {
                dateMap.put("formattedUpdatedAt", null);  // updatedAt이 null인 경우에는 null을 설정
            }

            // 포맷팅된 날짜만 포함한 맵을 리스트에 추가
            formattedDateList.add(dateMap);
        }


        // 포맷팅된 날짜 리스트를 모델에 추가
        model.addAttribute("formattedDateList", formattedDateList);


        // 여기에 해당 이력서로 지원한 내역이 있는지 확인하기...
        List<Map<String, Object>> applyCountList = new ArrayList<>();
        // 추가로 이 이력서에 대한 지원내역이 있으면 수정 삭제 버튼 막아야 함...
        if(jobCareerResumeDtoList.size() > 0){
            for(JobCareerResumeDto resume : jobCareerResumeDtoList) {
                Map<String, Object> map = new HashMap<>();
                int applyCount = jobCareerStudentService.findApplyCountByResumeId(resume.getId());
                map.put("applyCount", applyCount);
                applyCountList.add(map);
            }
        }

        model.addAttribute("applyCountList", applyCountList);

        // System.out.println(jobCareerResumeDtoList);
        // System.out.println(applyCountList);
        // System.out.println(model);

        // System.out.println(jobCareerResumeDtoList);
        return "job/career/student/resumeListPage";
    }

    @RequestMapping("resumeUpdatePage")
    public String resumeUpdatePage(
        @RequestParam("resumeId") int resumeId,
        Model model,
        HttpSession session
    ) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if(studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/job/career/student/resumeUpdatePage?resumeId=" + resumeId;
        }
        // System.out.println("resumeUpdatePage studentLoginInfo " + studentLoginInfo);
        // System.out.println((StudentDto)session.getAttribute("studentLoginInfo"));

        model.addAttribute("studentDto", studentDto);
        // 해당 학생의 이력서 정보 불러오기
        JobCareerResumeDto jobCareerResumeDto = jobCareerStudentService.findResumeById(resumeId);
        model.addAttribute("jobCareerResumeDto", jobCareerResumeDto);
        System.out.println(jobCareerResumeDto);



        // 인적사항, 학적 가져올거
        // 지원자 이름, 생년월일, 성별, 연락처, 이메일, 주소, 주전공, (있으면) 부전공, 재학상태 (여기는 한 테이블), 입학일 -> 이거는 그냥 세션 가져오면 됨... 부전공 없으면 0
        // 주전공, 부전공 이름 불러오면서 학생 정보도 또 불러옴...
        Map<String,Object> majorData = jobCareerStudentService.findStudentMajorName(studentDto.getId());
        Date entranceDate = (Date) majorData.get("entrance_year");
        String entranceYear = entranceDate.toString().substring(0, 4) + "-03-01";
        majorData.put("entrance_year", entranceYear);
        model.addAttribute("majorData", majorData);

        // detailAddrIdentifier 처리
        String originalAddress = jobCareerResumeDto.getAddress();
        if (originalAddress == null || originalAddress.trim().isEmpty()) {
            majorData.put("address", "");
        } else {
            if (originalAddress.contains("detailAddrIdentifier")) {
                majorData.put("address", originalAddress.split("detailAddrIdentifier")[0].trim());
                majorData.put("detailAddress", originalAddress.split("detailAddrIdentifier")[1].trim());
            } else {
                majorData.put("address", originalAddress);
                majorData.put("detailAddress", "");
            }
        }



        // 재학상태가 grad면 졸업, enrolled면 재학 -> 이것도 졸업은 날짜 끌고 오려면 졸업 테이블 가야하네
        if(studentDto.getStatus().equals("grad")) {
            Map<String,Object> gradDate = jobCareerStudentService.findStudentGraduatedDate(studentDto.getId());
            model.addAttribute("gradDate", gradDate.get("date"));
        } else {
            model.addAttribute("gradDate", "");
        }

        // 성적평점
        Map<String,Object> gradeAvg =  jobCareerStudentService.findStudentGradeAVG(studentDto.getId());
        // System.out.println("gradeAvg " + gradeAvg);
        // System.out.println("studentLoginInfo.getId() " + studentLoginInfo.getId());
        model.addAttribute("gradeAvg", gradeAvg.get("avg_grade"));


        return "job/career/student/resumeUpdatePage";
    }

    @RequestMapping("resumeUpdateProcess")
    public String resumeUpdateProcess(
        @ModelAttribute JobCareerResumeDto jobCareerResumeDto,
        HttpSession session,
        Model model,
        @RequestParam("basicAddress") String basicAddress,
        @RequestParam(value = "detailAddress", required = false) String detailAddress,
        @RequestParam(value = "resumeFile", required = false) MultipartFile resumeFile,
        @RequestParam(value = "photoInput", required = false) MultipartFile photoInput
    ) {

        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        if(studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/job/career/student/resumeRegiserPage";
        }

        String fullAddress = jobCareerStudentService.mergeAddress(basicAddress, detailAddress);

        jobCareerResumeDto.setAddress(fullAddress);

        if(resumeFile != null) {
            // 파일 업로드
            System.out.println("getName " + resumeFile.getName());
            System.out.println("getOriginalFilename " + resumeFile.getOriginalFilename());
            System.out.println("getContentType " + resumeFile.getContentType());
            System.out.println("getSize " + resumeFile.getSize());

            try{
                // 데이터가 채워진 경우
                Map<String,Object> fileData = jobCareerStudentService.saveFile(resumeFile.getBytes(), resumeFile.getOriginalFilename());
                // ArticleImageDto articleImageDto = jobCareerStudentService.saveImage(resumeFile.getBytes(), resumeFile.getOriginalFilename());
                // articleImageDtoList.add(articleImageDto);
                // System.out.println(fileData);
                jobCareerResumeDto.setFileLink((String)fileData.get("location"));
                jobCareerResumeDto.setOriginalFilename((String)fileData.get("originalFilename"));
                System.out.println(jobCareerResumeDto);
            } catch(Exception e) {
                e.printStackTrace();
            }
        }

        if(photoInput != null) {
            // 증명사진 업로드
            System.out.println("getName " + photoInput.getName());
            System.out.println("getOriginalFilename " + photoInput.getOriginalFilename());
            System.out.println("getContentType " + photoInput.getContentType());
            System.out.println("getSize " + photoInput.getSize());

            try{
                // 데이터가 채워진 경우
                Map<String,Object> fileData = jobCareerStudentService.saveImage(photoInput.getBytes(), photoInput.getOriginalFilename());
                // ArticleImageDto articleImageDto = jobCareerStudentService.saveImage(resumeFile.getBytes(), resumeFile.getOriginalFilename());
                // articleImageDtoList.add(articleImageDto);
                // System.out.println(fileData);
                jobCareerResumeDto.setImageLink((String)fileData.get("imageLink"));
                jobCareerResumeDto.setOriginalImagename((String)fileData.get("originalImagename"));
                // System.out.println(jobCareerResumeDto);
            } catch(Exception e) {
                e.printStackTrace();
            }
        }


        jobCareerStudentService.updateResume(jobCareerResumeDto);

        // List<JobCareerResumeDto> jobCareerResumeDtoList = jobCareerStudentService.findResumeByStudentId(studentLoginInfo.getId());
        // model.addAttribute("jobCareerResumeDtoList", jobCareerResumeDtoList);
        // System.out.println(jobCareerResumeDtoList);
        return "redirect:/job/career/student/resumeListPage";
    }


    @RequestMapping("resumeDeleteProcess")
    public String resumeDeleteProcess(
        Model model,
        @RequestParam("resumeId") int resumeId
    ) {
        // System.out.println(resumeId);
        jobCareerStudentService.deleteResume(resumeId);
        return "redirect:/job/career/student/resumeListPage";
    }


    @RequestMapping("recruitmentListPage")
    public String recruitmentListPage(
        Model model,
        HttpSession session,
        @RequestParam(value = "pageIndex", required = false, defaultValue="1") int pageIndex,
        @RequestParam(value = "selectId", required = false, defaultValue="1") int selectId,
        @RequestParam(value = "selectOption", required = false, defaultValue="1") String selectOption
    ) {
        // 회사이름, 공고 제목, 공고 직무 대분류, 주당 근무 일수, 고용형태, 공고 등록일, 마감일... 지원하기버튼(공고 번호 필요)
        List<Map<String,Object>> recruitmentList = jobCareerStudentService.findAllRecruitment(pageIndex, selectId, selectOption);

        int totalCount = jobCareerStudentService.countAllRecruitment();
        int lastPage = (int) Math.ceil(totalCount/10.0);

        int startPage = ((pageIndex - 1) / 10) * 10 + 1;
        int endPage = Math.min(startPage + 9, lastPage);
        // 사실 이런 공식 만들 필요 없고 지피티한테 물어보라심

        // 하나 더 처리할 거
        if(endPage > lastPage) {
            endPage = lastPage;
        }

        if(endPage <=0){
            endPage = 1;
        }

        model.addAttribute("currentPage", pageIndex);
        model.addAttribute("startPage", startPage);
        model.addAttribute("endPage", endPage);


        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        // 로그인하지 않았다면 이건 그냥 지원하기 버튼 쭉 뜨고 키랑 값이 드가면 안됨
        if(studentDto != null) {
            // 로그인 했다면 지원하기 버튼 뜨는 거 있고 안 뜨는 거 있어야 함
            // 해당 공고에 대한 해당 학생의 이력서가 있는지 검색해야함. 그 값을 여기 담을 거..
            for(Map<String,Object> recruitment : recruitmentList) {
                // System.out.println((int)recruitment.get("id"));
                // System.out.println(studentDto.getId());
               int applyCount = jobCareerStudentService.countApplyByStdIdAndResumeId((int)recruitment.get("id"), studentDto.getId());
               recruitment.put("applyCount", applyCount);
            //    System.out.println(applyCount);
            //    System.out.println("?? 왜 안돼");
            }
        }

        int allRecruitmentCount = jobCareerStudentService.countAllRecruitment();

        model.addAttribute("recruitmentList", recruitmentList);
        model.addAttribute("allRecruitmentCount", allRecruitmentCount);
        model.addAttribute("currentMenu", "recruitmentListPage");
        // System.out.println(model);

        // 직무 대분류 가져오기
        List<JobCareerMajorWorkCategoryDto> majorWorkCategoryList = jobCareerCompanyService.findAllJobCareerMajorWorkCategory();
        model.addAttribute("majorWorkCategoryList", majorWorkCategoryList);

        return "job/career/student/recruitmentListPage";
    }

    @RequestMapping("companyInfoPage")
    public String companyInfoPage(
        Model model,
        @RequestParam("companyId") int companyId
    ) {
        // 걍 회사 모든 정보 나오게 하면 됨..
        Map<String,Object> companyInfoData = jobCareerCompanyService.findCompanyInfoById(companyId);
        model.addAttribute("currentMenu", "recruitmentListPage");
        model.addAttribute("companyInfoData", companyInfoData);
        Object foundedYearObj = companyInfoData.get("founded_year");
        int foundedYearInt = 0;
        int yearsInBusiness = 0;

        int currentYear = LocalDate.now().getYear();  // 현재 연도
        model.addAttribute("currentYear", currentYear);
        if (foundedYearObj != null && foundedYearObj instanceof String) {
            String foundedYearStr = (String) foundedYearObj;
            String[] dateParts = foundedYearStr.split("-");
            if (dateParts.length > 0) {
                foundedYearInt = Integer.parseInt(dateParts[0]);
            }
        } else if (foundedYearObj != null && foundedYearObj instanceof java.sql.Date) {
            java.sql.Date foundedDate = (java.sql.Date) foundedYearObj;
            LocalDate localFoundedDate = foundedDate.toLocalDate();
            foundedYearInt = localFoundedDate.getYear();
        }

        // 현재 연도에서 설립 연도를 빼서 몇 년차인지 계산
        yearsInBusiness = (currentYear - foundedYearInt) + 2;
        model.addAttribute("yearsInBusiness", yearsInBusiness);

        System.out.println(companyInfoData);
        return "job/career/student/companyInfoPage";
    }

    @RequestMapping("recruitmentDetailPage")
    public String recruitmentDetailPage(
        Model model,
        @RequestParam("recruitmentId") int recruitmentId,
        HttpSession session
    ) {
        Map<String,Object> recruitmentData = jobCareerStudentService.findRecruitmentDetailInfoById(recruitmentId);
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        // 로그인하지 않았다면 이건 그냥 지원하기 버튼 쭉 뜨고 키랑 값이 드가면 안됨
        if(studentDto != null) {
            // 로그인 했다면 지원하기 버튼 뜨는 거 있고 안 뜨는 거 있어야 함
            // 해당 공고에 대한 해당 학생의 이력서가 있는지 검색해야함. 그 값을 여기 담을 거..
            int applyCount = jobCareerStudentService.countApplyByStdIdAndResumeId((int)recruitmentData.get("id"), studentDto.getId());
            recruitmentData.put("applyCount", applyCount);
        }

        // 걍 회사 모든 정보 나오게 하면 됨..
        Map<String,Object> companyInfoData = jobCareerCompanyService.findCompanyInfoById((Integer)recruitmentData.get("external_company_id"));
        model.addAttribute("companyInfoData", companyInfoData);
        Object foundedYearObj = companyInfoData.get("founded_year");
        int foundedYearInt = 0;
        int yearsInBusiness = 0;

        int currentYear = LocalDate.now().getYear();  // 현재 연도
        model.addAttribute("currentYear", currentYear);
        if (foundedYearObj != null && foundedYearObj instanceof String) {
            String foundedYearStr = (String) foundedYearObj;
            String[] dateParts = foundedYearStr.split("-");
            if (dateParts.length > 0) {
                foundedYearInt = Integer.parseInt(dateParts[0]);
            }
        } else if (foundedYearObj != null && foundedYearObj instanceof java.sql.Date) {
            java.sql.Date foundedDate = (java.sql.Date) foundedYearObj;
            LocalDate localFoundedDate = foundedDate.toLocalDate();
            foundedYearInt = localFoundedDate.getYear();
        }

        // System.out.println(currentYear);
        // System.out.println(foundedYearInt);
        // 현재 연도에서 설립 연도를 빼서 몇 년차인지 계산
        yearsInBusiness = (currentYear - foundedYearInt) + 1;
        model.addAttribute("yearsInBusiness", yearsInBusiness);


        // System.out.println(recruitmentData);
        model.addAttribute("recruitmentData", recruitmentData);


        return "job/career/student/recruitmentDetailPage";
    }

    @RequestMapping("resumeDetailPage")
    public String resumeDetailPage(
        @RequestParam("resumeId") int resumeId,
        Model model
    ) {
        // 이력서 불러올거
        JobCareerResumeDto jobCareerResumeDto = jobCareerStudentService.findResumeById(resumeId);
        model.addAttribute("jobCareerResumeDto", jobCareerResumeDto);
        // System.out.println(jobCareerResumeDto);

        // 학생 정보 불러오기
        StudentDto studentDto =  jobCareerStudentService.findStudentInfo(jobCareerResumeDto.getStudentId());
        // System.out.println(studentDto);
        model.addAttribute("studentDto", studentDto);

        int applyCount = jobCareerStudentService.findApplyCountByResumeId(resumeId);
        model.addAttribute("applyCount", applyCount);

        // createdAt 포맷팅 (yyyy-MM-dd HH:mm:ss)
        LocalDateTime createdAt = studentDto.getCreatedAt();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedApplicationCreatedAt = createdAt.format(formatter);

        // 포맷팅된 createdAt을 model에 추가
        model.addAttribute("formattedApplicationCreatedAt", formattedApplicationCreatedAt);
        // 인적사항, 학적 가져올거
        // 지원자 이름, 생년월일, 성별, 연락처, 이메일, 주소, 주전공, (있으면) 부전공, 재학상태 (여기는 한 테이블), 입학일 -> 이거는 그냥 세션 가져오면 됨... 부전공 없으면 0
        // 주전공, 부전공 이름 불러오면서 학생 정보도 또 불러옴...
        Map<String,Object> majorData = jobCareerStudentService.findStudentMajorName(studentDto.getId());
        Date entranceDate = (Date) majorData.get("entrance_year");
        String entranceYear = entranceDate.toString().substring(0, 4) + "-03-01";
        majorData.put("entrance_year", entranceYear);
        model.addAttribute("majorData", majorData);

        // 재학상태가 grad면 졸업, enrolled면 재학 -> 이것도 졸업은 날짜 끌고 오려면 졸업 테이블 가야하네
        if(studentDto.getStatus().equals("grad")) {
            Map<String,Object> gradDate = jobCareerStudentService.findStudentGraduatedDate(studentDto.getId());
            model.addAttribute("gradDate", gradDate.get("date"));
        } else {
            model.addAttribute("gradDate", "");
        }

        // 성적평점
        Map<String,Object> gradeAvg =  jobCareerStudentService.findStudentGradeAVG(studentDto.getId());
        model.addAttribute("gradeAvg", gradeAvg.get("avg_grade"));

        // System.out.println(model);

        return "job/career/student/resumeDetailPage";
    }



    @RequestMapping("studentApplictionDetailPage")
    public String studentApplictionDetailPage(
        @RequestParam("applicationId") int applicationId,
        Model model
    ) {
        // System.out.println(applicationId);
        // 지원서 정보 불러오기
        JobCareerApplicationDto applicationDto = jobCareerCompanyService.findApplicationById(applicationId);
        model.addAttribute("applicationDto", applicationDto);

        // createdAt 포맷팅 (yyyy-MM-dd HH:mm:ss)
        LocalDateTime createdAt = applicationDto.getCreatedAt();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedApplicationCreatedAt = createdAt.format(formatter);

        // 포맷팅된 createdAt을 model에 추가
        model.addAttribute("formattedApplicationCreatedAt", formattedApplicationCreatedAt);

        // 공고 요약용 정보 불러오기
        JobCareerRecruitmentPostingDto recruitmentDto = jobCareerCompanyService.findRecruitmentByApplicationId(applicationId);
        model.addAttribute("recruitmentDto", recruitmentDto);

        // 고용(근무)형태 불러오기
        JobCareerEmploymentTypeDto employmentTypeDto = jobCareerCompanyService.findEmploymentTypeById(recruitmentDto.getEmploymentTypeId());
        model.addAttribute("employmentTypeDto", employmentTypeDto);

        // 급해서 아무거나 일단 당겨옴. 잡 카테고리랑 연봉 처리 있는ㄱ ㅓㄹ로  공고 요약용 정보 불러오기
        Map<String,Object> recruitmentDto2 = jobCareerCompanyService.findRecruitmentPostingById(recruitmentDto.getId());
        model.addAttribute("recruitmentDto2", recruitmentDto2);

        // 지원자 이력서 불러올거
        JobCareerResumeDto jobCareerResumeDto = jobCareerStudentService.findResumeById(applicationDto.getResumeId());
        model.addAttribute("jobCareerResumeDto", jobCareerResumeDto);
        // System.out.println(jobCareerResumeDto);


        // 지원자 정보 불러오기
        StudentDto studentDto =  jobCareerStudentService.findStudentInfo(jobCareerResumeDto.getStudentId());
        // System.out.println(studentDto);
        model.addAttribute("studentDto", studentDto);

        // 인적사항, 학적 가져올거
        // 지원자 이름, 생년월일, 성별, 연락처, 이메일, 주소, 주전공, (있으면) 부전공, 재학상태 (여기는 한 테이블), 입학일 -> 이거는 그냥 세션 가져오면 됨... 부전공 없으면 0
        // 주전공, 부전공 이름 불러오면서 학생 정보도 또 불러옴...
        Map<String,Object> majorData = jobCareerStudentService.findStudentMajorName(studentDto.getId());
        Date entranceDate = (Date) majorData.get("entrance_year");
        String entranceYear = entranceDate.toString().substring(0, 4) + "-03-01";
        majorData.put("entrance_year", entranceYear);
        model.addAttribute("majorData", majorData);

        // 재학상태가 grad면 졸업, enrolled면 재학 -> 이것도 졸업은 날짜 끌고 오려면 졸업 테이블 가야하네
        if(studentDto.getStatus().equals("grad")) {
            Map<String,Object> gradDate = jobCareerStudentService.findStudentGraduatedDate(studentDto.getId());
            model.addAttribute("gradDate", gradDate.get("date"));
        } else {
            model.addAttribute("gradDate", "");
        }

        // 성적평점
        Map<String,Object> gradeAvg =  jobCareerStudentService.findStudentGradeAVG(studentDto.getId());
        model.addAttribute("gradeAvg", gradeAvg.get("avg_grade"));

        // System.out.println(model);

        return "job/career/student/studentApplictionDetailPage";
    }

    @RequestMapping("studentApplicationListPage")
    public String studentApplicationListPage(
        HttpSession session,
        Model model
    ) {
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if (studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/job/career/student/studentApplicationListPage"; // 로그인 페이지로 리디렉션
        }

        List<Map<String,Object>> applicationList = jobCareerStudentService.findApplicationByStudentId(studentDto.getId());
        // System.out.println(applicationList);
        model.addAttribute("applicationList", applicationList);


        model.addAttribute("currentMenu", "studentApplicationListPage");

        return "job/career/student/studentApplicationListPage";
    }





}
