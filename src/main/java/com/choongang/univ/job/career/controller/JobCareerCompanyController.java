package com.choongang.univ.job.career.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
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
import com.choongang.univ.job.career.dto.JobCareerExternalCompanyDto;
import com.choongang.univ.job.career.dto.JobCareerMajorWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerMiddleWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRegionMajorCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRegionMiddleCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerResumeDto;
import com.choongang.univ.job.career.service.JobCareerAiServiceImpl;
import com.choongang.univ.job.career.service.JobCareerCompanyServiceImpl;
import com.choongang.univ.job.career.service.JobCareerStudentServiceImpl;
import com.choongang.univ.portal.dto.ExRelationDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/career/company")
public class JobCareerCompanyController {

    @Autowired
    private JobCareerCompanyServiceImpl jobCareerCompanyService;
    @Autowired
    private JobCareerStudentServiceImpl jobCareerStudentService;
    @Autowired
    private JobCareerAiServiceImpl jobCareerAiService;


    @RequestMapping("companyLoginPage")
    public String companyLoginPage() {
        return "portal/exRelationLoginPage";
    }

    @RequestMapping("companyLoginProcess")
    public String companyLoginProcess(
        HttpSession session,
        @RequestParam("accountName") String accountName,
        @RequestParam("password") String password
    ) {
        ExRelationDto exRelationLoginInfo = jobCareerCompanyService.findCompanyByAccountNameAndPassword(accountName, password);
        if(exRelationLoginInfo != null) {
            session.setAttribute("exRelationLoginInfo", exRelationLoginInfo); // 해당 사람에 대한 정보(값) 저장. 이게 아주 중요한 코드임
            // System.out.println(session.getAttribute("exRelationLoginInfo"));
            return "redirect:/job/career/company/companyMainPage";
        } else {
            System.out.println("로그인안됨");
            return "job/career/company/companyLoginFail";
        }
    }

    @RequestMapping("logoutProcess")
    public String logoutProcess(HttpSession session) {
        session.invalidate();
        return "redirect:/portal/exRelationLoginPage";
    }

    @RequestMapping("companyMainPage")
    public String companyMainPage() {
        return "job/career/company/companyMainPage";
    }

    @RequestMapping("companyDataPage")
    public String companyDataPage(
        Model model,
        HttpSession session

    ) {
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "redirect:/portal/exRelationLoginPage"; // 로그인 페이지로 리디렉션
        }


        model.addAttribute("currentMenu", "companyDataPage");

        return "job/career/company/companyDataPage";
    }


    @RequestMapping("companyRegisterRecruitment")
    public String companyRegisterRecruitment(
        HttpSession session,
        Model model
    ) {
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if (exRelationDto == null) {
            return "redirect:/portal/exRelationLoginPage"; // 로그인 페이지로 리디렉션
        }
        // System.out.println(exRelationDto);

        // currentMenu 값 설정 (이 문자열이 사이드바에서 비교 기준)
        model.addAttribute("currentMenu", "companyRegisterRecruitment");


        model.addAttribute("addressData", jobCareerCompanyService.findCompanyAllAddress(exRelationDto.getId()));
        // 모집 직무 대분류
        List<JobCareerMajorWorkCategoryDto> jobCareerMajorWorkCategoryList = jobCareerCompanyService.findAllJobCareerMajorWorkCategory();
        // 근무 지역 대분류
        List<JobCareerRegionMajorCategoryDto> jobCareerMajorRegionCategoryList = jobCareerCompanyService.findAllJobCareerRegionMajorCategory();
        // 근무 형태 분류
        List<JobCareerEmploymentTypeDto> jobCareerEmploymentTypeList = jobCareerCompanyService.findAllEmploymentType();

        model.addAttribute("jobCareerMajorWorkCategoryList", jobCareerMajorWorkCategoryList);
        model.addAttribute("jobCareerMajorRegionCategoryList", jobCareerMajorRegionCategoryList);
        model.addAttribute("jobCareerEmploymentTypeList", jobCareerEmploymentTypeList);

        return "job/career/company/companyRegisterRecruitment";
    }




    @RequestMapping("registerRecruitmentProcess")
    public String registerRecruitmentProcess(
        // 채용 공고 등록
        @ModelAttribute JobCareerRecruitmentPostingDto params,
        @RequestParam("middleWorkCategoryId") int middleWorkCategoryId,
        @ModelAttribute("exRelationLoginInfo") ExRelationDto exRelationLoginInfo,
        @RequestParam("basicAddress") String basicAddress,
        @RequestParam(value = "detailAddress", required = false) String detailAddress,
        @RequestParam(value = "imageLink", required = false) MultipartFile imageLink
    ) {
        // System.out.println(params);
        // System.out.println(middleWorkCategoryId);
        // System.out.println(exRelationLoginInfo);
        // exRelationLoginInfo에 해당하는 외부 기업 값 가져오기
        JobCareerExternalCompanyDto jobCareerExternalCompanyDto = jobCareerCompanyService.findExternalCompanyByRelationId(exRelationLoginInfo.getId());
        // 채용 공고에 기업 아이디 넣기
        params.setExternalCompanyId(jobCareerExternalCompanyDto.getId());

        if(imageLink != null) {
            // 증명사진 업로드
            // System.out.println("getName " + imageLink.getName());
            // System.out.println("getOriginalFilename " + imageLink.getOriginalFilename());
            // System.out.println("getContentType " + imageLink.getContentType());
            // System.out.println("getSize " + imageLink.getSize());

            try{
                // 데이터가 채워진 경우
                Map<String,Object> fileData = jobCareerCompanyService.saveImage(imageLink.getBytes(), imageLink.getOriginalFilename());
                // ArticleImageDto articleImageDto = jobCareerStudentService.saveImage(resumeFile.getBytes(), resumeFile.getOriginalFilename());
                // articleImageDtoList.add(articleImageDto);
                // System.out.println(fileData);
                params.setLink((String)fileData.get("imageLink"));
                params.setOriginalFilename((String)fileData.get("originalImagename"));
                // System.out.println(jobCareerResumeDto);
            } catch(Exception e) {
                e.printStackTrace();
            }
        }

        // 일단 채용 공고 먼저 등록하기
        JobCareerRecruitmentWorkCategoryDto JobCareerRecruitmentWorkCategoryDto = new JobCareerRecruitmentWorkCategoryDto();
        JobCareerRecruitmentWorkCategoryDto.setMiddleWorkCategoryId(middleWorkCategoryId);

        String fullAddress = jobCareerCompanyService.mergeAddress(basicAddress, detailAddress);
        params.setAddress(fullAddress);

        // System.out.println(params);

        jobCareerCompanyService.registerRecruitment(JobCareerRecruitmentWorkCategoryDto, params);

        // 이거 채용 공고 목록으로 리다이렉트
        return "redirect:/job/career/company/recruitmentListPage";
    }

    @RequestMapping("recruitmentListPage")
    public String recruitmentListPage(
        // 채용 공고 목록
        HttpSession session,
        Model model,
        @RequestParam(value = "searchOption", required = false) String searchOption,
        @RequestParam(value = "searchWord", required = false) String searchWord
    ) {
        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if (exRelationDto == null) {
            return "redirect:/portal/exRelationLoginPage"; // 로그인 페이지로 리디렉션
        }
        // 먼저 로그인한 외부 관계자의 외부 기업 정보 가져오기
        JobCareerExternalCompanyDto jobCareerExternalCompanyDto = jobCareerCompanyService.findExternalCompanyByRelationId(exRelationDto.getId());
        //
        List<Map<String,Object>> recruitmentPostingList = jobCareerCompanyService.findAllExternalRecruitmentPostingByCompanyId(jobCareerExternalCompanyDto.getId(), searchOption, searchWord);
        // 오늘 날짜 가져오기
        LocalDate today = LocalDate.now();

        // currentMenu 값 설정 (이 문자열이 사이드바에서 비교 기준)
        model.addAttribute("currentMenu", "recruitmentListPage");

        for(Map<String,Object> post : recruitmentPostingList) {
            // 해당 공고에 대한 지원인원 수 찾기
            int apply_count = jobCareerCompanyService.findApplicationCountByRecruitmentId(Integer.parseInt(post.get("recruitment_id").toString()));
            post.put("apply_count", apply_count);
            // created_at 값을 문자열로 가져오기
            String createdAtStr = post.get("created_at").toString();
            String recruitmentTitle = post.get("recruitment_title").toString();
            String summaryRecruitmentTitle;
            if (recruitmentTitle.length() >= 10) {
                summaryRecruitmentTitle = recruitmentTitle.substring(0, 10);
                summaryRecruitmentTitle += "...";
            } else {
                summaryRecruitmentTitle = recruitmentTitle;
            }

            if (createdAtStr.length() > 16) {
                createdAtStr = createdAtStr.substring(0, 16);  // "yyyy-MM-dd HH:mm"
            }

            // 잘라낸 값을 Map에 넣기
            post.put("created_at", createdAtStr);

            // 공고 마감일과 마감 상태를 가져오기
            LocalDate applyDeadline = LocalDate.parse(post.get("apply_deadline").toString());
            String isEnd = post.get("is_end").toString();

            // 마감 여부 결정
            String isExpired = "채용중";
            if(applyDeadline.isBefore(today) || "Y".equals(isEnd)) {
                isExpired = "마감";
            }
            post.put("isExpired", isExpired);
            post.put("summaryRecruitmentTitle", summaryRecruitmentTitle);

        }
        model.addAttribute("recruitmentPostingList", recruitmentPostingList);
        // System.out.println(recruitmentPostingList);
        return "job/career/company/recruitmentListPage";
    }

    // 채용 공고 상세 조회
    @RequestMapping("recruitmentDetailPage")
    public String recruitmentDetailPage(Model model, @RequestParam("recruitmentId") int recruitmentId) {
        // currentMenu 값 설정 (이 문자열이 사이드바에서 비교 기준)
        Map<String,Object> recruitmentDetailData = jobCareerCompanyService.findRecruitmentPostingById(recruitmentId);
        model.addAttribute("recruitmentDetailData", recruitmentDetailData);
        // System.out.println(recruitmentDetailData);
        // currentMenu 값 설정 (이 문자열이 사이드바에서 비교 기준)
        model.addAttribute("currentMenu", "recruitmentDetailPage");
        // 이거 채용 공고 상세 내용 페이지로
        return "job/career/company/recruitmentDetailPage";
    }

    // 공고 수정 페이지
    @RequestMapping("recruitmentUpdatePage")
    public String recruitmentUpdatePage(Model model, @RequestParam("recruitmentId") int recruitmentId) {

        // currentMenu 값 설정 (이 문자열이 사이드바에서 비교 기준)
        model.addAttribute("currentMenu", "recruitmentUpdatePage");
        Map<String,Object> recruitmentDetailData = jobCareerCompanyService.findRecruitmentPostingById(recruitmentId);
        model.addAttribute("recruitmentDetailData", recruitmentDetailData);
        // recruitmentDetailData 여기 들은 중분류에 해당하는 대분류의 중분류 값을 불러와야함;;;;
        // 그리고 얘가 선택한 중분류 값도 불러와야 하네....

        // 공고에서 선택한 직무 중분류값 가져오기
        JobCareerRecruitmentWorkCategoryDto jobCareerRecruitmentWorkCategoryDto = jobCareerCompanyService.findRecruitmentWorkCategory(recruitmentId);
        model.addAttribute("jobCareerRecruitmentWorkCategoryDto", jobCareerRecruitmentWorkCategoryDto);
        // 직무중분류부터 뭔지 가져오기
        JobCareerMiddleWorkCategoryDto selectedMiddleCategory = jobCareerCompanyService.findWorkMiddleCategoryById(jobCareerRecruitmentWorkCategoryDto.getMiddleWorkCategoryId());
        model.addAttribute("selectedMiddleCategory", selectedMiddleCategory);
        // 직무 중분류로 가서 해당하는 대분류값 가져오기..
        JobCareerMajorWorkCategoryDto selectedMajorCategoryDto = jobCareerCompanyService.findWorkMajorCategoryById(selectedMiddleCategory.getMajorCategoryId());
        model.addAttribute("selectedMajorCategoryDto", selectedMajorCategoryDto);
        // 모집 직무 대분류
        List<JobCareerMajorWorkCategoryDto> jobCareerMajorWorkCategoryList = jobCareerCompanyService.findAllJobCareerMajorWorkCategory();
        model.addAttribute("jobCareerMajorWorkCategoryList", jobCareerMajorWorkCategoryList);

        // 근무 지역 중분류로 가서 해당하는 대분류값 가져오기
        JobCareerRegionMiddleCategoryDto selectedMiddleRegionCategoryDto = jobCareerCompanyService.findWorkMiddleRegionCategoryById((Integer)recruitmentDetailData.get("region_middle_category_id"));
        model.addAttribute("selectedMiddleRegionCategoryDto", selectedMiddleRegionCategoryDto);
        // 근무 지역 대분류 리스트
        List<JobCareerRegionMajorCategoryDto> jobCareerMajorRegionCategoryList = jobCareerCompanyService.findAllJobCareerRegionMajorCategory();
        model.addAttribute("jobCareerMajorRegionCategoryList", jobCareerMajorRegionCategoryList);
        // 선택한 근무 지역 대분류
        JobCareerRegionMajorCategoryDto selectedJobCareerMajorRegionCategory = jobCareerCompanyService.findWorkMajorRegionCategoryById(selectedMiddleRegionCategoryDto.getRegionMajorCategoryId());
        model.addAttribute("selectedJobCareerMajorRegionCategory", selectedJobCareerMajorRegionCategory);
        // 다시 근무지역 대분류에 의한 중분류 찾기
        List<JobCareerRegionMiddleCategoryDto> middleRegionCategoryList = jobCareerCompanyService.findRegionMiddleCategoryByMajorCategoryId(selectedJobCareerMajorRegionCategory.getId());
        model.addAttribute("middleRegionCategoryList", middleRegionCategoryList);

        // 근무 형태 분류
        List<JobCareerEmploymentTypeDto> jobCareerEmploymentTypeList = jobCareerCompanyService.findAllEmploymentType();
        model.addAttribute("jobCareerEmploymentTypeList", jobCareerEmploymentTypeList);
        // 산업 대분류랑 근무형태랑 등록 폼에 있던 거 다 가져와야 함...
        List<JobCareerMiddleWorkCategoryDto> allMiddleCategoryList = jobCareerCompanyService.findWorkMiddleCategoryByMajorCategoryId(selectedMajorCategoryDto.getId());
        model.addAttribute("allMiddleCategoryList", allMiddleCategoryList);
        // System.out.println("수정페이지 모델 " + model);
        return "job/career/company/recruitmentUpdatePage";
    }

    @RequestMapping("updateRecruitmentProcess")
    public String updateRecruitmentProcess(
        @RequestParam("recruitmentId") int recruitmentId,
        @RequestParam("middleWorkCategoryId") int middleWorkCategoryId,
        @ModelAttribute JobCareerRecruitmentPostingDto params,
        @RequestParam("basicAddress") String basicAddress,
        @RequestParam(value = "detailAddress", required = false) String detailAddress,
        @RequestParam(value = "imageLink", required = false) MultipartFile imageLink
    ) {
        // System.out.println(recruitmentId);
        // System.out.println(middleWorkCategoryId);
        params.setId(recruitmentId);
        // System.out.println(params);
        if(imageLink != null) {
            // 증명사진 업로드
            // System.out.println("getName " + imageLink.getName());
            // System.out.println("getOriginalFilename " + imageLink.getOriginalFilename());
            // System.out.println("getContentType " + imageLink.getContentType());
            // System.out.println("getSize " + imageLink.getSize());

            try{
                // 데이터가 채워진 경우
                String originalFileName = jobCareerCompanyService.findImageNameByRecruitmentId(recruitmentId);
                if(originalFileName == null || !originalFileName.equals(imageLink.getOriginalFilename())) {
                    Map<String,Object> fileData = jobCareerCompanyService.saveImage(imageLink.getBytes(), imageLink.getOriginalFilename());
                    // ArticleImageDto articleImageDto = jobCareerStudentService.saveImage(resumeFile.getBytes(), resumeFile.getOriginalFilename());
                    // articleImageDtoList.add(articleImageDto);
                    // System.out.println(fileData);
                    params.setLink((String)fileData.get("imageLink"));
                    params.setOriginalFilename((String)fileData.get("originalImagename"));
                }
                // System.out.println(jobCareerResumeDto);
            } catch(Exception e) {
                e.printStackTrace();
            }
        }

        String fullAddress = jobCareerCompanyService.mergeAddress(basicAddress, detailAddress);
        params.setAddress(fullAddress);
        jobCareerCompanyService.updateRecruitment(params);
        jobCareerCompanyService.deleteRecruitmentWorkCategoryById(params.getId());
        // System.out.println(params);
        JobCareerRecruitmentWorkCategoryDto workCategoryDto = new JobCareerRecruitmentWorkCategoryDto();
        workCategoryDto.setRecruitmentId(params.getId());
        workCategoryDto.setMiddleWorkCategoryId(middleWorkCategoryId);
        jobCareerCompanyService.registerRecruitmentWorkCategory(workCategoryDto);

        return "redirect:/job/career/company/recruitmentDetailPage?recruitmentId=" + recruitmentId;
    }

    @RequestMapping("deleteRecruitmentProcess")
    public String deleteRecruitmentProcess(@RequestParam("recruitmentId") int recruitmentId) {
        jobCareerCompanyService.deleteRecruitmentWorkCategoryById(recruitmentId);
        jobCareerCompanyService.deleteRecruitmentById(recruitmentId);
        return "redirect:/job/career/company/recruitmentListPage";
    }

    @RequestMapping("endRecruitmentProcess")
    public String endRecruitmentProcess(@RequestParam("recruitmentId") int recruitmentId) {
        jobCareerCompanyService.updateRecruitmentIsEndById(recruitmentId);
        return "redirect:/job/career/company/recruitmentListPage";
    }

    @RequestMapping("companyApplicationListPage")
    public String companyApplicationListPage(
        Model model,
        @ModelAttribute("exRelationLoginInfo") ExRelationDto exRelationLoginInfo,
        @RequestParam(value = "searchOption", required = false) String searchOption,
        HttpSession session
    ) {
        // currentMenu 값 설정 (이 문자열이 사이드바에서 비교 기준)
        model.addAttribute("currentMenu", "companyApplicationListPage");

        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");
        if (exRelationDto == null) {
            return "redirect:/portal/exRelationLoginPage"; // 로그인 페이지로 리디렉션
        }

        // 테이블 = 지원 번호, 지원자 성명, 공고 제목, 생년월일, 접수일자, 희망연봉, 지원직무, 열람여부, 지원상태
        // 끌어올거 지원내역, 채용공고, 이력서, 채용공고 직무 중분류, 직무 중분류, 직무 대분류
        JobCareerExternalCompanyDto jobCareerExternalCompanyDto = jobCareerCompanyService.findExternalCompanyByRelationId(exRelationLoginInfo.getId());
        List<Map<String,Object>> dataList = jobCareerCompanyService.findAllApplicationByCompanyId(searchOption, jobCareerExternalCompanyDto.getId());
        // System.out.println(dataList);

        // if(dataList.size() > 0) {
        //     for(Map<String,Object> data : dataList) {
        //         String score = jobCareerAiService.getResumeScore((int)data.get("resume_id"));
        //         System.out.println(score);
        //     }

        // }

        // 현재 날짜 가져오기
        LocalDate currentDate = LocalDate.now();
        // model.addAttribute("currentDate", currentDate);

        // 상태 업데이트: 지원 마감일과 현재 날짜를 비교하여 상태 변경

        if (dataList.size() > 0) {
            for (Map<String, Object> data : dataList) {
                String applyResult = (String) data.get("apply_result");
                Object applyDeadlineObj = data.get("apply_deadline");
                String applyResultStatus = applyResult; // 기본값은 apply_result 상태 그대로

                // System.out.println(applyResult);
                String isRead = (String) data.get("is_read");
                // System.out.println(data.get("is_read"));
                // System.out.println(applyDeadlineObj);
                // System.out.println(applyResultStatus);

                // "서류합격" 상태는 그대로 출력
                if ("서류합격".equals(applyResult)) {
                    applyResultStatus = "서류합격";
                } else {
                    // apply_deadline이 null이 아니면 날짜로 파싱
                    if (applyDeadlineObj != null) {
                        // apply_deadline이 java.sql.Date 타입이라면
                        if (applyDeadlineObj instanceof java.sql.Date) {
                            java.sql.Date sqlDate = (java.sql.Date) applyDeadlineObj;
                            LocalDate applyDeadline = sqlDate.toLocalDate(); // LocalDate로 변환

                            // 지원완료 상태이고, 마감일이 현재 날짜 이후면 "불합격"
                            if ("지원완료".equals(applyResult) && applyDeadline.isBefore(LocalDate.now())) {
                                applyResultStatus = "불합격";
                            } else if ("지원완료".equals(applyResult)) {
                                // 지원완료 상태이고, 마감일이 지나지 않으면 "지원완료"
                                applyResultStatus = "지원완료";
                            }
                        }
                    } else {
                        // apply_deadline이 없으면 불합격 처리
                        applyResultStatus = "불합격";
                    }
                }

                // 결과 상태를 데이터에 추가
                data.put("apply_result_status", applyResultStatus);
                data.put("isRead", isRead);

                 // salary_type과 salary 값 처리
                String salaryType = (String) data.get("salary_type");
                Integer salary = (Integer) data.get("salary");
                String salaryInfo = "";

                // 연봉/월급의 경우 salary와 "만원"을 붙여서 출력
                if ("연봉".equals(salaryType) || "월급".equals(salaryType)) {
                    if (salary != null) {
                        salaryInfo = salary + "만원";
                    }
                } else {
                    // 연봉이나 월급이 아닌 경우 salary_type만 출력
                    salaryInfo = salaryType;
                }

                // salary_info 값을 데이터에 추가
                data.put("salary_info", salaryInfo);
            }
        }
        // System.out.println(dataList);
        model.addAttribute("dataList", dataList);
        return "job/career/company/companyApplicationListPage";
    }

    @RequestMapping("companyApplictionDetailPage")
    public String companyApplictionDetailPage(
        @RequestParam("applicationId") int applicationId,
        Model model,
        @ModelAttribute("exRelationLoginInfo") ExRelationDto exRelationLoginInfo
    ) {
        // System.out.println(applicationId);
        // 지원서 정보 불러오기
        JobCareerApplicationDto applicationDto = jobCareerCompanyService.findApplicationById(applicationId);
        model.addAttribute("applicationDto", applicationDto);
        // System.out.println(applicationDto.getResumeId());
        // String summary = jobCareerAiService.getResumeSummary(applicationDto.getResumeId());
        // System.out.println(summary);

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

        return "job/career/company/companyApplictionDetailPage";
    }

     @RequestMapping("companyStatisctics")
    public String companyStatisctics(
        Model model,
        HttpSession session,
        @ModelAttribute("exRelationLoginInfo") ExRelationDto exRelationLoginInfo
    ) {

        ExRelationDto exRelationDto = (ExRelationDto) session.getAttribute("exRelationLoginInfo");

        if (exRelationDto == null) {
            return "redirect:/portal/exRelationLoginPage"; // 로그인 페이지로 리디렉션
        }
        // System.out.println(applicationId);
        // 지원서 정보 불러오기
        // JobCareerApplicationDto applicationDto = jobCareerCompanyService.findApplicationById(applicationId);
        // model.addAttribute("applicationDto", applicationDto);
        // System.out.println(applicationDto.getResumeId());
        // // String summary = jobCareerAiService.getResumeSummary(applicationDto.getResumeId());
        // // System.out.println(summary);

        // // createdAt 포맷팅 (yyyy-MM-dd HH:mm:ss)
        // LocalDateTime createdAt = applicationDto.getCreatedAt();
        // DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        // String formattedApplicationCreatedAt = createdAt.format(formatter);

        // // 포맷팅된 createdAt을 model에 추가
        // model.addAttribute("formattedApplicationCreatedAt", formattedApplicationCreatedAt);

        // // 공고 요약용 정보 불러오기
        // JobCareerRecruitmentPostingDto recruitmentDto = jobCareerCompanyService.findRecruitmentByApplicationId(applicationId);
        // model.addAttribute("recruitmentDto", recruitmentDto);

        // // 고용(근무)형태 불러오기
        // JobCareerEmploymentTypeDto employmentTypeDto = jobCareerCompanyService.findEmploymentTypeById(recruitmentDto.getEmploymentTypeId());
        // model.addAttribute("employmentTypeDto", employmentTypeDto);

        // // 급해서 아무거나 일단 당겨옴. 잡 카테고리랑 연봉 처리 있는ㄱ ㅓㄹ로  공고 요약용 정보 불러오기
        // Map<String,Object> recruitmentDto2 = jobCareerCompanyService.findRecruitmentPostingById(recruitmentDto.getId());
        // model.addAttribute("recruitmentDto2", recruitmentDto2);

        // // 지원자 이력서 불러올거
        // JobCareerResumeDto jobCareerResumeDto = jobCareerStudentService.findResumeById(applicationDto.getResumeId());
        // model.addAttribute("jobCareerResumeDto", jobCareerResumeDto);
        // // System.out.println(jobCareerResumeDto);

        // // 지원자 정보 불러오기
        // StudentDto studentDto =  jobCareerStudentService.findStudentInfo(jobCareerResumeDto.getStudentId());
        // // System.out.println(studentDto);
        // model.addAttribute("studentDto", studentDto);

        // // 인적사항, 학적 가져올거
        // // 지원자 이름, 생년월일, 성별, 연락처, 이메일, 주소, 주전공, (있으면) 부전공, 재학상태 (여기는 한 테이블), 입학일 -> 이거는 그냥 세션 가져오면 됨... 부전공 없으면 0
        // // 주전공, 부전공 이름 불러오면서 학생 정보도 또 불러옴...
        // Map<String,Object> majorData = jobCareerStudentService.findStudentMajorName(studentDto.getId());
        // Date entranceDate = (Date) majorData.get("entrance_year");
        // String entranceYear = entranceDate.toString().substring(0, 4) + "-03-01";
        // majorData.put("entrance_year", entranceYear);
        // model.addAttribute("majorData", majorData);

        // // 재학상태가 grad면 졸업, enrolled면 재학 -> 이것도 졸업은 날짜 끌고 오려면 졸업 테이블 가야하네
        // if(studentDto.getStatus().equals("grad")) {
        //     Map<String,Object> gradDate = jobCareerStudentService.findStudentGraduatedDate(studentDto.getId());
        //     model.addAttribute("gradDate", gradDate.get("date"));
        // } else {
        //     model.addAttribute("gradDate", "");
        // }

        // // 성적평점
        // Map<String,Object> gradeAvg =  jobCareerStudentService.findStudentGradeAVG(studentDto.getId());
        // model.addAttribute("gradeAvg", gradeAvg.get("avg_grade"));

        // System.out.println(model);

        return "job/career/company/companyStatisctics";
    }



}
