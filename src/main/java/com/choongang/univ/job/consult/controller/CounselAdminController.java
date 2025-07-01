package com.choongang.univ.job.consult.controller;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.job.consult.dto.AdminConsultListDto;
import com.choongang.univ.job.consult.dto.AvailableTimeDto;
import com.choongang.univ.job.consult.dto.CounselJournalDto;
import com.choongang.univ.job.consult.dto.CounselJournalListDto;
import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;
import com.choongang.univ.job.consult.dto.CounselTypeDto;
import com.choongang.univ.job.consult.dto.JobCounselorDto;
import com.choongang.univ.job.consult.dto.JobCounselorProfileImageDto;
import com.choongang.univ.job.consult.dto.recommendLinkCategoryDto;
import com.choongang.univ.job.consult.servcie.AdminConsultService;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
@Controller
@RequestMapping("job/consult/admin")
public class CounselAdminController {

    @Autowired
    private AdminConsultService adminConsultService;

    @RequestMapping("consultList")
    public String consultList(@RequestParam(value = "startDate", required = false) String startDate,
                              @RequestParam(value = "endDate", required = false) String endDate,
                              @RequestParam(value = "keyword", required = false) String keyword,
                              @RequestParam(value = "status", required = false) List<String> status,
                            Model model){
        List<AdminConsultListDto> consultList;
        if((startDate == null || startDate.isEmpty()) &&
        (endDate == null || endDate.isEmpty()) &&
        (keyword == null || keyword.isEmpty()) &&
        (status == null || status.isEmpty())){
            consultList = adminConsultService.getAllconsultListForAdmin();
        }else{
            consultList = adminConsultService.searchConsultList(startDate, endDate, keyword, status);
        }
        model.addAttribute("consultList", consultList);
        model.addAttribute("currentMenu", "consultList");
        // List<AdminConsultListDto> consultList;
        // List<AdminConsultListDto> consultList = adminConsultService.getAllconsultListForAdmin();
        // model.addAttribute("consultList", consultList);
        // System.out.println("consultList size : " + consultList.size());
        // for (AdminConsultListDto dto : consultList) {
        //     System.out.println(dto);
        // }
        return "job/consult/admin/consultList";
    }

    //상세내역 조회
    @RequestMapping("consultDetail")
    public String consultDetail(@RequestParam("id") int requestId, Model model){
        CounselRequestSaveDto dto = adminConsultService.findById(requestId);
        model.addAttribute("consult", dto);
        System.out.println(dto);
        model.addAttribute("currentMenu", "consultDetail");
        return "job/consult/admin/consultDetail";
    }

    //승인
    @RequestMapping("approveConsult")
    public String approveConsult(@RequestParam("requestId") int requestId, Model model){
        adminConsultService.insertProcess(requestId, "승인", null);
        adminConsultService.updateState(requestId, "승인");
        model.addAttribute("currentMenu", "approveConsult");
        return "redirect:/job/consult/admin/consultList";
    }

    //반려
    @RequestMapping(value = "rejectConsult", method = RequestMethod.POST)
    public String rejectConsult(@RequestParam("requestId") int requestId,
                                @RequestParam("newState") String newState,
                                @RequestParam("counselorComment") String comment,
                                Model model){
        adminConsultService.insertProcess(requestId, newState, comment);
        adminConsultService.updateState(requestId, newState);
        model.addAttribute("currentMenu", "rejectConsult");
        return "redirect:/job/consult/admin/consultList";
    }

    //상담일지..
    @RequestMapping("consultLog")
    public String consultLog(Model model){
        List<Map<String, Object>> consultLogs = adminConsultService.getConsultLogs();
        model.addAttribute("consultLogs", consultLogs);
        model.addAttribute("currentMenu", "consultLog");
        return "job/consult/admin/consultLog";
    }

    @RequestMapping("logDetail")
    public String logDetail(@RequestParam("requestId") int requestId,Model model){

        //기본정보조회
        List<Map<String, Object>> logDetailStudent = adminConsultService.getStudentLogsDetail(requestId);
        if(!logDetailStudent.isEmpty()){
            model.addAttribute("log", logDetailStudent.get(0));
        }else{
            Map<String, Object> emptyLog = new HashMap();
                emptyLog.put("studentName", "");
                emptyLog.put("studentNo", "");
                emptyLog.put("counselDate", "");
                emptyLog.put("counselTypeName", "");
                emptyLog.put("counselorName", "");
                model.addAttribute("log", emptyLog);
        }

        //피드백
        String feedback = adminConsultService.getStudentFeedback(requestId);
        model.addAttribute("studentFeedback", feedback != null ? feedback : "학생 피드백 없음");

        //상담일지
        CounselJournalDto journal = adminConsultService.getJournalByRequestId(requestId);
            if (journal == null) {
                journal = new CounselJournalDto();  // 빈 객체 생성
                journal.setRequestId(requestId);
            }
            model.addAttribute("journal", journal);
            System.out.println("컨트롤러 진입합니다..");
            System.out.println(journal);

            //추천자료카테고리
            List<recommendLinkCategoryDto> categories = adminConsultService.getAllRecommendLinkCategories();
            model.addAttribute("categories", categories); // select 박스용

            // 카테고리 ID -> 이름 매핑 맵 생성 (표시용)
            // recommendLinkCategoryDto가 소문자로 시작해서 이 부분도 그렇게 썼습니다.
            // RecommendLinkCategoryDto (대문자 R)로 바꾸셨다면 이 부분도 바꿔야 합니다.
            Map<Integer, String> categoryMap = categories.stream()
                .collect(Collectors.toMap(recommendLinkCategoryDto::getId, recommendLinkCategoryDto::getName));
            model.addAttribute("categoryMap", categoryMap); // ★★★ 추가 ★★★
            model.addAttribute("currentMenu", "logDetail");
        return "job/consult/admin/logDetail";
    }

    // @RequestMapping("feedbackDetail")
    // public String feedbackDetail(@RequestParam("requestId") int requestId, Model model){
    //     String feedback = adminConsultService.getStudentFeedback(requestId);
    //     model.addAttribute("studentFeedback", feedback != null ? feedback : "학생 피드백 없음");
    //     System.out.println("피드백 값 확인: " + feedback);
    //     return "job/consult/admin/logDetail";
    // }

    @RequestMapping("saveLog")
    public String saveLog(@ModelAttribute CounselJournalDto journalDto, Model model){
        adminConsultService.writeJournal(journalDto);
        System.out.println(journalDto);
        model.addAttribute("currentMenu", "saveLog");
        return "redirect:/job/consult/admin/logDetail?requestId=" + journalDto.getRequestId();
    }

    @RequestMapping("adminDashboard")
    public String adminDashboard(Model model){
        Map<String, Object> statistics = new HashMap();
        
        //총 상담, 승인, 대기
        statistics.put("totalConsultCount", adminConsultService.getTotalConsultCount());
        statistics.put("approvedConsultCount", adminConsultService.getApprovedConsultCount());
        statistics.put("waitingConsultCount", adminConsultService.getWaitingConsultCount());

        //차트
        List<Map<String, Object>> counselTypeData = adminConsultService.getCounselTypeData();
        statistics.put("counselTypeData", counselTypeData);

        // ★★★ 이 부분 추가 ★★★
        System.out.println("컨트롤러에서 counselTypeData 확인: " + counselTypeData);
        if (counselTypeData != null) {
            System.out.println("counselTypeData 크기: " + counselTypeData.size());
            for (Map<String, Object> item : counselTypeData) {
                System.out.println("  Map 아이템: " + item);
            }
        } else {
            System.out.println("counselTypeData가 null 입니다.");
        }
        // ★★★ 여기까지 추가 ★★★
        model.addAttribute("currentMenu", "adminDashboard");
        model.addAttribute("statistics", statistics);
        return "job/consult/admin/adminDashboard";
    }
    
    @RequestMapping("adminConsultMain")
    public String adminConsultMain(Model model){
        int waitCount = adminConsultService.getNewWaitingConsult();
        int emptyJournals = adminConsultService.getEmptyJournals();
        model.addAttribute("waitCount", waitCount);
        model.addAttribute("emptyJournals", emptyJournals);
        model.addAttribute("currentMenu", "adminConsultMain");
        return "job/consult/admin/adminConsultMain";
    }
    
    @RequestMapping("counselorList")
    public String counselorList(Model model, HttpSession session){
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        AdministrationDto counselor = adminConsultService.getAdminInfoByCounselor(administrationDto.getId());
        List<AvailableTimeDto> timeList = adminConsultService.getAllAvailableTimes();
        List<CounselTypeDto> typeList = adminConsultService.getAllCounselTypes();

        model.addAttribute("counselor", counselor);
        model.addAttribute("timeList", timeList);
        model.addAttribute("typeList", typeList);
       
        System.out.println("✅ 불러온 상담사 이름 = " + counselor.getName());
        System.out.println("가능한 시간" + timeList);
        System.out.println("상담 유형" + typeList);
        model.addAttribute("currentMenu", "counselorList");
        return "job/consult/admin/counselorList";
    }

    @RequestMapping("consultListAjax")
    @ResponseBody
    public Map<String, Object> consultListAjax(
        @RequestParam(value =  "startDate", required = false) String startDate,
        @RequestParam(value = "endDate", required = false) String endDate,
        @RequestParam(value = "keyword", required = false) String keyword,
        @RequestParam(value = "status", required = false) String statusString,
        @RequestParam(value = "page", required = false, defaultValue = "1") int page,
        @RequestParam(value = "size", required = false, defaultValue = "10") int size,
        Model model
        ){
            model.addAttribute("currentMenu", "consultListAjax");
            List<String> statusList = null;
            if(statusString != null && !statusString.isEmpty()){
                statusList = Arrays.asList(statusString.split(","));
            }
            List<AdminConsultListDto> list = adminConsultService.searchConsultList(startDate, endDate, keyword, statusList, page, size);
            int totalCount = adminConsultService.searchCounsultListCount(startDate, endDate, keyword, statusList);
            Map<String, Object> result = new HashMap<>();
            result.put("list", list);
            result.put("totalCount", totalCount);
            return result;
        }
    
    //검색기능
    @RequestMapping("journalListAjax")
    @ResponseBody
    public List<CounselJournalListDto> journalListAjax(
        @RequestParam(value = "counselTypeId", required = false) Integer counselTypeId){
            System.out.println(adminConsultService.getJournalListByFilter(counselTypeId));
            return adminConsultService.getJournalListByFilter(counselTypeId);
    }
    
    //페이징
    @RequestMapping("consultListPagingAjax")
    @ResponseBody
    public List<AdminConsultListDto> consultListPagingAjax(@RequestParam(value = "state", required = false) String state){
        return adminConsultService.getConsultListByState(state);
    }

    //이미지 저장
    @RequestMapping("addCounselor")
    public String addCounselor(@ModelAttribute JobCounselorDto dto,
                            @RequestParam("files") List<MultipartFile> files,
                            HttpSession session,
                            Model model){
    AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
    dto.setAdministrationId(administrationDto.getId()); //아이디가 저장이 된
    List<JobCounselorProfileImageDto> images = new ArrayList<>(); //이미지 여기에 받을거고.. 그리고 이미지 없을수도 있으니까 if로 널처리
    
    //예외처리.. 이미지 해저ㅜ야함
    try{
        if(images != null){
            for(MultipartFile e : files){ //한개 이상이 무조건 들어있다.. 한개이상이 들어있다 2개가 들어있다 그럼 2개 이후에 3개일 때 널이니까..그 세번째때 벗어나겠다!
                if(e.isEmpty()){
                    //세번째에 벗어난다!!
                    continue;
                    }
                    //돌리면 한장씩이니까
                    JobCounselorProfileImageDto jobCounselorProfileImageDto = adminConsultService.saveImageService(e.getBytes(),e.getOriginalFilename());
                        images.add(jobCounselorProfileImageDto);
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        dto.setProfileImage(images.get(0).getProfileImageLink()); //첫번째 파일 가져와서 저장했다
        int counselorId = adminConsultService.counselorRegister(dto);
        for(JobCounselorProfileImageDto u : images){
            JobCounselorProfileImageDto jobCounselorProfileImageDto = new JobCounselorProfileImageDto();
            jobCounselorProfileImageDto.setJobCounselorId(counselorId);
            jobCounselorProfileImageDto.setProfileImageLink(u.getProfileImageLink());
            adminConsultService.registerImages(jobCounselorProfileImageDto);
            model.addAttribute("currentMenu", "addCounselor");
        }
        return "redirect:/job/consult/admin/counselorList";
    }

    @RequestMapping("counselorManagement")
    public String counselorManagement(){
        return "job/consult/admin/counselorManagement";
    }
}