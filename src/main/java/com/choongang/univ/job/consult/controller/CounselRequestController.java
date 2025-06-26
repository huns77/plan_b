package com.choongang.univ.job.consult.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttribute;

import com.choongang.univ.barrierfree.linku.controller.AdminController;
import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;
import com.choongang.univ.job.consult.dto.JobCounselorDto;
import com.choongang.univ.job.consult.dto.MindPostitDto;
import com.choongang.univ.job.consult.dto.PagingResultDto;
import com.choongang.univ.job.consult.dto.StudentFeedbackDto;
import com.choongang.univ.job.consult.servcie.AdminConsultService;
import com.choongang.univ.job.consult.servcie.ConsultRequestService;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/consult")
public class CounselRequestController {

    private final AdminController adminController;

    private final ConsultRequestService consultRequestService;

    CounselRequestController(ConsultRequestService consultRequestService, AdminController adminController) {
        this.consultRequestService = consultRequestService;
        this.adminController = adminController;
    }

    @Autowired
    private AdminConsultService adminConsultService;

    @RequestMapping("consultRequest")
    public String consultRequest(Model model){
        model.addAttribute("currentMenu", "consultRequest");
        return "job/consult/consultRequest";
    }

    @RequestMapping("consultRequestForm")
    public String consultRequestForm(HttpSession session, Model model){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        System.out.println(studentDto);

        if(studentDto == null){
            return "redirect:/portal/studentLoginPage";
        }

        model.addAttribute("student", studentDto); //이름학번용

        List<JobCounselorDto> counselorList = consultRequestService.gettAllCounselors();
        model.addAttribute("counselorList", counselorList);

        return "job/consult/consultRequestForm";
    }


    @RequestMapping("consultProcess")
    public String consultProcess(@ModelAttribute CounselRequestSaveDto dto,
                                        @RequestParam(value = "hopeTime", required = false) String hopeTime,
                                        HttpSession session, 
                                        Model model){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");

        if(studentDto == null){
            return "redirect:/portal/studentLoginPage";
        }

        model.addAttribute("student", studentDto); //이름학번용

        //상담사 선택 필수
        if (dto.getJobCounselorId() == 0){
            model.addAttribute("error", "상담사를 선택해 주세요.");
            List<JobCounselorDto> counselorLIst = consultRequestService.gettAllCounselors();
            model.addAttribute("counselorList", counselorLIst);
            return "job/consult/consultRequestForm";
        }

        //필수값 채워졌나요?
        if(dto.getCounselDate() != null && hopeTime != null){
            dto.setStudentId(studentDto.getId());   
            
            LocalDate date = dto.getCounselDate(); //희망날짜
            LocalTime time = LocalTime.parse(hopeTime); //예를들어 열시면..
            dto.setCounselTime(LocalDateTime.of(date, time));

            dto.setCounselState("대기");
            consultRequestService.saveRequestConsult(dto);

            return "redirect:/job/consult/consultRequestComplete";
        }

        return "job/consult/consultRequestForm";
    }

    @RequestMapping("consultRequestComplete")
    public String consultRequestComplete(Model model){
        model.addAttribute("currentMenu", "consultRequestComplete");
        return "job/consult/consultRequestComplete";
    }

    //상담신청내역은 여기에서..
    @RequestMapping("consultReservationList")
    public String consultReservationList(@RequestParam(value = "counselTypeId", required = false) Integer counselTypeId,
                                        @RequestParam(value = "feedbackFilter", required = false, defaultValue = "ALL") String feedbackFilter,
                                        @RequestParam(value = "page", required = false, defaultValue = "1") int page,
                                        @RequestParam(value = "size", required = false, defaultValue = "10") int size,
                                        HttpSession session,
                                        Model model){

        //로그인..
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        if(student == null){
            return "redirect:/portal/studentLoginPage";
        }
        model.addAttribute("student", student);
        model.addAttribute("currentMenu", "consultReservationList");

        //위에 아이디 기준으로 상담내역 조회하는 메서드 호출 ㄱㄱ <- 얘는예전거..
        // List<Map<String, Object>> reservations = consultRequestService.getReservationsByStudentId(student.getId());
        
        //카테고리별조회 //필터망하면얘로되돌리자..
        // if(counselTypeId == null){
        //     reservations = consultRequestService.getReservationsByStudentId(student.getId());
        // }else{
        //     reservations = consultRequestService.getReservationsByStudentId(student.getId(), counselTypeId);
        // }

        PagingResultDto result = 
            consultRequestService.getReservaionsByStudentIdWithFilterAndPaging(student.getId(), counselTypeId, feedbackFilter, page, size);
        model.addAttribute("reservations", result.getReservations());
        model.addAttribute("totalPages", result.getTotalPages());
        model.addAttribute("counselTypeId", counselTypeId);
        model.addAttribute("feedbackFilter", feedbackFilter);
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);

        return "job/consult/consultReservationList";
    }

    @RequestMapping("studentFeedbackForm")
    public String studentFeedbackForm(@RequestParam("counselRequestId") int requestId, 
                                        Model model){
        model.addAttribute("counselRequestId", requestId);
        return "job/consult/studentFeedbackForm";
    }
    
    @RequestMapping("submitStudentFeedback")
    public String submitStudentFeedback(@ModelAttribute StudentFeedbackDto dto) {
        consultRequestService.insertStudentFeedback(dto);
        return "redirect:/job/consult/submitFeedbackForm";
    }

    @RequestMapping("submitFeedbackForm")
    public String submitFeedbackForm(){
        return "job/consult/submitFeedbackForm";
    }


    //여기에서부터 해야 함
    @RequestMapping("studentCounselorList")
    public String studentCounselorList(){
        return "job/consult/studentCounselorList";
    }

    @RequestMapping("selfTest")
    public String selfTest(){
        return "job/consult/selfTest";
    }

    // @RequestMapping("mindPostIt")
    // @ResponseBody
    // public String mindPostIt(@RequestBody MindPostitDto mindPostitDto, HttpSession session) {
    //     StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
    //     if (studentDto == null) {
    //         return "error: no student login info";
    //     }
    //     mindPostitDto.setStudentId(studentDto.getId());
    //     mindPostitDto.setNickname(studentDto.getName());
    //     mindPostitDto.setQuestionId(1);  // 예시

    //     consultRequestService.saveMindPostit(mindPostitDto);
    //     return "success";
    // }

// @PostMapping("mindPostIt")
// @ResponseBody
// public String mindPostIt(@RequestParam("memoComment") String memoComment,
//                          @RequestParam("isAnonymous") boolean isAnonymous,
//                          @RequestParam("isPublic") boolean isPublic,
//                          HttpSession session) {
//     System.out.println("==== RAW BODY START ====");
//     System.out.println(memoComment);
//     System.out.println(isAnonymous);
//     System.out.println(isPublic);
//     System.out.println("==== RAW BODY END ====");
//     return "success";
// }
    @PostMapping("/mindPostIt")
    @ResponseBody
    public String mindPostIt(@RequestBody MindPostitDto mindPostitDto, HttpSession session) {
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        System.out.println("🔥 POST 호출됨!");
        System.out.println("🔥 받은 데이터: " + mindPostitDto);
        System.out.println("memoComment: " + mindPostitDto.getMemoComment());
        System.out.println("isPublic: " + mindPostitDto.getIsPublic());
        System.out.println("isAnonymous: " + mindPostitDto.getIsAnonymous());
        if (studentDto == null) {
            return "error: no student login info";
        }

        mindPostitDto.setStudentId(studentDto.getId());
        mindPostitDto.setQuestionId(1);

        consultRequestService.saveMindPostit(mindPostitDto);
        return "job/consult/mindPostItPage";
    }

    //색상부여 조회용
    @RequestMapping("mindPostItPage")
    public String mindPostItPage(Model model, HttpSession session){ // <-- HttpSession 추가
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        // 로그인 여부에 따른 처리 (선택 사항이지만 안전을 위해 추가)
        if(studentDto == null){
            // 로그인되어 있지 않다면 로그인 페이지로 리다이렉트
            // 아니면 그냥 student가 null인 상태로 페이지를 렌더링해도 됨 (th:value="${student?.id}"는 안전하게 동작)
            return "redirect:/portal/studentLoginPage"; // 로그인을 강제하는 경우
        }

        // 로그인된 학생 정보를 모델에 추가해야 HTML에서 ${student?.id} 등으로 접근 가능
        model.addAttribute("student", studentDto);

        List<MindPostitDto> publicMemos = consultRequestService.getPublicMemos();
        model.addAttribute("publicMemos", publicMemos);

        return "job/consult/mindPostItPage";
    }

    //ui 확인용..
    @RequestMapping("ex")
    public String ex(){
        return "job/consult/ex";
    }
    
}
