package com.choongang.univ.job.career.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.career.dto.JobCareerApplicationDto;
import com.choongang.univ.job.career.dto.JobCareerEmploymentTypeDto;
import com.choongang.univ.job.career.dto.JobCareerMajorWorkCategoryDto;
import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.job.career.dto.JobCareerResumeDto;
import com.choongang.univ.job.career.service.JobCareerCompanyServiceImpl;
import com.choongang.univ.job.career.service.JobCareerStudentServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("api/job/student")
public class RestJobCareerStudentController {
    @Autowired
    private JobCareerStudentServiceImpl jobCareerStudentService;
    @Autowired
    private JobCareerCompanyServiceImpl jobCareerCompanyService;

    // 학생 정보 받아오기
    @RequestMapping("findStudentInfo")
    public Map<String, Object> findStudentInfo (
        HttpSession session
    ) {
        Map<String, Object> map = new HashMap<>();
        // 세션에서 로그인된 사용자 정보 가져오기
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if(studentDto != null){
            map.put("result", studentDto);
        } else {
            map.put("result", "fail");
        }
        return map;
    }


    // 학생의 모든 이력서 가져오기(이미 지원해서 읽혀졌는지 여부 생각 안하고!!!)
    @RequestMapping("findResumeByStudentId")
    public Map<String, Object> findResumeByStudentId (
        HttpSession session, @RequestParam("recruitmentId") int recruitmentId
    ) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        Map<String, Object> map = new HashMap<>();
        if(studentDto != null) {
            // 공고 정보 일부 가져오기
            Map<String,Object> recruitmentDetailData = jobCareerCompanyService.findRecruitmentPostingById(recruitmentId);
            map.put("recruitmentDetailData", recruitmentDetailData);
            // 이력서 리스트 가져오기
            List<JobCareerResumeDto> jobCareerResumeDtoList = jobCareerStudentService.findResumeListByStudentId(studentDto.getId());
            map.put("result", jobCareerResumeDtoList);
            map.put("resumeCount", jobCareerResumeDtoList.size());
        } else {
            map.put("result", "fail");
            map.put("resumeCount", "fail");
        }
        return map;
    }

    @RequestMapping("findResumeTitleByIdAndRecruitmentTitleById")
    public Map<String, Object> findResumeTitleByIdAndRecruitmentTitleById (
        @RequestParam("resumeId") int resumeId,
        @RequestParam("recruitmentId") int recruitmentId
    ) {
        Map<String, Object> map = jobCareerStudentService.findResumeTitleAndRecruitmentTitle(resumeId, recruitmentId);
        // System.out.println(map);
        return map;
    }

    @RequestMapping("registerApplication")
    public Map<String, Object> registerApplication (
        @RequestParam("resumeId") int resumeId,
        @RequestParam("recruitmentId") int recruitmentId
    ) {
        Map<String, Object> map = new HashMap<>();
        jobCareerStudentService.registerApplication(resumeId, recruitmentId);
        map.put("result", "success");
        // System.out.println(map);
        return map;
    }

    @RequestMapping("recruitmentListPage")
    public Map<String, Object> recruitmentListPage(
        HttpSession session,
        @RequestParam(value = "pageIndex", required = false, defaultValue="1") int pageIndex,
        @RequestParam(value = "selectId", required = false, defaultValue="1") int selectId,
        @RequestParam(value = "selectOption", required = false, defaultValue="1") String selectOption
    ) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        Map<String, Object> map = new HashMap<>();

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

        // 로그인하지 않았다면 이건 그냥 지원하기 버튼 쭉 뜨고 키랑 값이 드가면 안됨
        if(studentDto != null) {
            // 로그인 했다면 지원하기 버튼 뜨는 거 있고 안 뜨는 거 있어야 함
            // 해당 공고에 대한 해당 학생의 이력서가 있는지 검색해야함. 그 값을 여기 담을 거..
            if(recruitmentList.size() > 0){
                for(Map<String,Object> recruitment : recruitmentList) {
                    int applyCount = jobCareerStudentService.countApplyByStdIdAndResumeId((int)recruitment.get("id"), studentDto.getId());
                    recruitment.put("applyCount", applyCount);
                }
            }
        }

        map.put("recruitmentList", recruitmentList);
        map.put("currentMenu", "recruitmentListPage");
        // System.out.println(model);
        map.put("startPage", startPage);
        map.put("endPage",   endPage);
        map.put("currentPage", pageIndex);
        map.put("lastPage",  lastPage);

        // 직무 대분류 가져오기
        List<JobCareerMajorWorkCategoryDto> majorWorkCategoryList = jobCareerCompanyService.findAllJobCareerMajorWorkCategory();
        map.put("majorWorkCategoryList", majorWorkCategoryList);
        if(recruitmentList.size() <= 0) {
            map.put("result", "fail");
        } else {
            map.put("result", "success");
        }

        return map;

    }



    @RequestMapping("recruitmentDetailPage")
    public Map<String, Object> recruitmentDetailPage(
        @RequestParam("recruitmentId") int recruitmentId
    ) {
        Map<String,Object> map = jobCareerStudentService.findRecruitmentDetailInfoById(recruitmentId);
        // System.out.println(map);
        return map;
    }

    @RequestMapping("plusReadCount")
    public Map<String, Object> plusReadCount(
        @RequestParam("recruitmentId") int recruitmentId
    ) {
        Map<String, Object> map = new HashMap<>();
        jobCareerStudentService.plusReadCount(recruitmentId);
        map.put("result", "success");
        return map;
    }

    @RequestMapping("cancleApply")
    public Map<String, Object> cancleApply(
        @RequestParam("applicationId") int applicationId
    ) {
        Map<String, Object> map = new HashMap<>();
        jobCareerStudentService.cancleApply(applicationId);
        map.put("result", "success");
        return map;
    }

    @RequestMapping("findApplyPassDataByStudentId")
    public List<Map<String,Object>> findApplyPassDataByStudentId(
        @RequestParam("studentId") int studentId,
        HttpSession session
    ) {
        System.out.println("받은 학생 ID : " + studentId);
        List<Map<String,Object>> dataList = jobCareerStudentService.findApplyPassDataByStudentId(studentId);

        if (dataList != null && !dataList.isEmpty()) {
            session.setAttribute("applyPassIdList", jobCareerStudentService.extractApplyPassIdList(dataList));
            // System.out.println("applyPassIdList " + jobCareerStudentService.extractApplyPassIdList(dataList));
        } else {
            session.removeAttribute("applyPassIdList");
        }

        // System.out.println("학생의 서류합격 정보 : " + dataList);
        return dataList;
    }


    // @RequestMapping("processApplyPassIdList")
    // public Map<String,Object> processApplyPassIdList( // 여기서 할 거 x
    //     @RequestBody List<Integer> applyIdList
    // ) {
    //     Map<String, Object> map = new HashMap<>();
    //     // System.out.println("받은 지원 ID 리스트 : " + applyIdList);
    //     // 전달받은 지원 ID 확인
    //     for (Integer applicationId : applyIdList) {
    //         System.out.println("받은 지원 ID: " + applicationId);
    //         // 여기에 실제 처리 로직 넣기 (예: 읽음 처리 등)
    //         // jobCareerStudentService.updateApplication(applicationId);
    //     }
    //     map.put("result", "success");
    //     return map;
    // }

    // 학생의 특정 이력서 불러오기
    // 지원 내역이랑 공고 요약 불러오기
    @RequestMapping("resumeDetail")
    public Map<String, Object> resumeDetail (
        @RequestParam("resumeId") int resumeId,
        Model model
    ) {
        Map<String, Object> map = new HashMap<>();

        // 지원자 이력서 불러올거
        JobCareerResumeDto jobCareerResumeDto = jobCareerStudentService.findResumeById(resumeId);
        map.put("jobCareerResumeDto", jobCareerResumeDto);
        // System.out.println(jobCareerResumeDto);
        // System.out.println(jobCareerResumeDto.getAddress());

        int applyCount = jobCareerStudentService.findApplyCountByResumeId(resumeId);
        map.put("applyCount", applyCount);

        // 지원자 정보 불러오기
        StudentDto studentDto =  jobCareerStudentService.findStudentInfo(jobCareerResumeDto.getStudentId());
        // System.out.println(studentDto);
        map.put("studentDto", studentDto);

        // createdAt 포맷팅 (yyyy-MM-dd HH:mm:ss)
        LocalDateTime createdAt = jobCareerResumeDto.getCreatedAt();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedResumeCreatedAt = createdAt.format(formatter);

        // 포맷팅된 createdAt을 model에 추가
        map.put("formattedResumeCreatedAt", formattedResumeCreatedAt);


        // 인적사항, 학적 가져올거
        // 지원자 이름, 생년월일, 성별, 연락처, 이메일, 주소, 주전공, (있으면) 부전공, 재학상태 (여기는 한 테이블), 입학일 -> 이거는 그냥 세션 가져오면 됨... 부전공 없으면 0
        // 주전공, 부전공 이름 불러오면서 학생 정보도 또 불러옴...
        Map<String,Object> majorData = jobCareerStudentService.findStudentMajorName(studentDto.getId());
        Date entranceDate = (Date) majorData.get("entrance_year");
        String entranceYear = entranceDate.toString().substring(0, 4) + "-03-01";
        majorData.put("entrance_year", entranceYear);
        map.put("majorData", majorData);


        String originalAddress = jobCareerResumeDto.getAddress();
        if (originalAddress == null || originalAddress.trim().isEmpty()) {
            majorData.put("basicAddress", "");
        } else {
            if (originalAddress.contains("detailAddrIdentifier")) {
                majorData.put("basicAddress", originalAddress.split("detailAddrIdentifier")[0].trim());
                majorData.put("detailAddress", originalAddress.split("detailAddrIdentifier")[1].trim());
            } else {
                majorData.put("basicAddress", originalAddress);
                majorData.put("detailAddress", "");
            }
        }

        // 재학상태가 grad면 졸업, enrolled면 재학 -> 이것도 졸업은 날짜 끌고 오려면 졸업 테이블 가야하네
        if(studentDto.getStatus().equals("grad")) {
            Map<String,Object> gradDate = jobCareerStudentService.findStudentGraduatedDate(studentDto.getId());
            map.put("gradDate", gradDate.get("date"));
        } else {
            map.put("gradDate", "");
        }

        // 성적평점
        Map<String,Object> gradeAvg =  jobCareerStudentService.findStudentGradeAVG(studentDto.getId());
        map.put("gradeAvg", gradeAvg.get("avg_grade"));

        // System.out.println(model);
        return map;
    }


    // 지원 내역이랑 공고 요약 불러오기
    @RequestMapping("studentApplictionDetailPage")
    public Map<String, Object> studentApplictionDetailPage (
        @RequestParam("applicationId") int applicationId,
        Model model
    ) {
        Map<String, Object> map = new HashMap<>();
        // 지원서 정보 불러오기
        JobCareerApplicationDto applicationDto = jobCareerCompanyService.findApplicationById(applicationId);
        map.put("applicationDto", applicationDto);

        // createdAt 포맷팅 (yyyy-MM-dd HH:mm:ss)
        LocalDateTime createdAt = applicationDto.getCreatedAt();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedApplicationCreatedAt = createdAt.format(formatter);

        // 포맷팅된 createdAt을 model에 추가
        map.put("formattedApplicationCreatedAt", formattedApplicationCreatedAt);

        // 공고 요약용 정보 불러오기
        JobCareerRecruitmentPostingDto recruitmentDto = jobCareerCompanyService.findRecruitmentByApplicationId(applicationId);
        map.put("recruitmentDto", recruitmentDto);

        // 고용(근무)형태 불러오기
        JobCareerEmploymentTypeDto employmentTypeDto = jobCareerCompanyService.findEmploymentTypeById(recruitmentDto.getEmploymentTypeId());
        map.put("employmentTypeDto", employmentTypeDto);

        // 급해서 아무거나 일단 당겨옴. 잡 카테고리랑 연봉 처리 있는ㄱ ㅓㄹ로  공고 요약용 정보 불러오기
        Map<String,Object> recruitmentDto2 = jobCareerCompanyService.findRecruitmentPostingById(recruitmentDto.getId());
        map.put("recruitmentDto2", recruitmentDto2);

        // 지원자 이력서 불러올거
        JobCareerResumeDto jobCareerResumeDto = jobCareerStudentService.findResumeById(applicationDto.getResumeId());
        map.put("jobCareerResumeDto", jobCareerResumeDto);
        // System.out.println(jobCareerResumeDto);
        // System.out.println(jobCareerResumeDto.getAddress());

        // 지원자 정보 불러오기
        StudentDto studentDto =  jobCareerStudentService.findStudentInfo(jobCareerResumeDto.getStudentId());
        // System.out.println(studentDto);
        map.put("studentDto", studentDto);

        // 인적사항, 학적 가져올거
        // 지원자 이름, 생년월일, 성별, 연락처, 이메일, 주소, 주전공, (있으면) 부전공, 재학상태 (여기는 한 테이블), 입학일 -> 이거는 그냥 세션 가져오면 됨... 부전공 없으면 0
        // 주전공, 부전공 이름 불러오면서 학생 정보도 또 불러옴...
        Map<String,Object> majorData = jobCareerStudentService.findStudentMajorName(studentDto.getId());
        Date entranceDate = (Date) majorData.get("entrance_year");
        String entranceYear = entranceDate.toString().substring(0, 4) + "-03-01";
        majorData.put("entrance_year", entranceYear);
        map.put("majorData", majorData);


        String originalAddress = jobCareerResumeDto.getAddress();
        if (originalAddress == null || originalAddress.trim().isEmpty()) {
            majorData.put("basicAddress", "");
        } else {
            if (originalAddress.contains("detailAddrIdentifier")) {
                majorData.put("basicAddress", originalAddress.split("detailAddrIdentifier")[0].trim());
                majorData.put("detailAddress", originalAddress.split("detailAddrIdentifier")[1].trim());
            } else {
                majorData.put("basicAddress", originalAddress);
                majorData.put("detailAddress", "");
            }
        }

        // 재학상태가 grad면 졸업, enrolled면 재학 -> 이것도 졸업은 날짜 끌고 오려면 졸업 테이블 가야하네
        if(studentDto.getStatus().equals("grad")) {
            Map<String,Object> gradDate = jobCareerStudentService.findStudentGraduatedDate(studentDto.getId());
            map.put("gradDate", gradDate.get("date"));
        } else {
            map.put("gradDate", "");
        }

        // 성적평점
        Map<String,Object> gradeAvg =  jobCareerStudentService.findStudentGradeAVG(studentDto.getId());
        map.put("gradeAvg", gradeAvg.get("avg_grade"));

        // System.out.println(model);
        return map;
    }

    @RequestMapping("processApplyPassCheckById")
    public Map<String,Object> processApplyPassCheckById(
        HttpSession session
    ) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        Map<String, Object> map = new HashMap<>();
        if(studentDto == null){
            map.put("result", "fail");
            return map;
        }
        List<Integer> applyPassIdList = (List<Integer>) session.getAttribute("applyPassIdList");

        for(int applicationId : applyPassIdList) {
            System.out.println("진짜 체크하는 쪽에서 배열 applyPassIdList " + applicationId);
            // 여기서 업데이트 로직
            jobCareerStudentService.updateApplication(applicationId);
        }

        map.put("result", "success");
        return map;
    }








    // @RequestMapping("studentApplictionDetailPage")
    // public Map<String, Object> allRecruitment(@RequestParam("pageIndex") int pageIndex) {
    //     List<Map<String, Object>> list = jobCareerStudentService.findAllRecruitment(pageIndex);
    //     int totalCount = jobCareerStudentService.countAllRecruitment();
    //     int lastPage = (int) Math.ceil(totalCount / 10.0);

    //     Map<String, Object> result = new HashMap<>();
    //     result.put("recruitmentList", list);
    //     result.put("currentPage", pageIndex);
    //     result.put("lastPage", lastPage);
    //     return result;
    // }







}
