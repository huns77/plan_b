package com.choongang.univ.job.consult.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.barrierfree.linku.controller.AdminController;
import com.choongang.univ.job.consult.dto.CounselHistoryDto;
import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;
import com.choongang.univ.job.consult.dto.JobCounselorDto;
import com.choongang.univ.job.consult.dto.PagingResultDto;
import com.choongang.univ.job.consult.dto.StudentFeedbackDto;
import com.choongang.univ.job.consult.servcie.AdminConsultService;
import com.choongang.univ.job.consult.servcie.ConsultRequestService;
import com.choongang.univ.portal.dto.StudentDto;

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
        List<JobCounselorDto> counselors = consultRequestService.getAllCounselors();
        model.addAttribute("counselors", counselors);
        System.out.println("counselors.size() = " + counselors.size());
        return "job/consult/consultRequest";
    }

    @RequestMapping("consultRequestForm")
    public String consultRequestForm(HttpSession session, Model model){
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        System.out.println(studentDto);
        model.addAttribute("currentMenu", "consultRequestForm");
        if(studentDto == null){
            return "redirect:/portal/studentLoginPage";
        }

        model.addAttribute("student", studentDto); //이름학번용
        List<JobCounselorDto> counselorList = consultRequestService.gettAllCounselors();
        model.addAttribute("counselorList", counselorList);
        System.out.println(counselorList);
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
        model.addAttribute("currentMenu", "consultProcess");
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
            // dto.setCounselTime(LocalDateTime.of(date, time));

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
    // @RequestMapping("consultReservationList")
    // public String consultReservationList(@RequestParam(value = "counselTypeId", required = false) Integer counselTypeId,
    //                                     @RequestParam(value = "feedbackFilter", required = false, defaultValue = "ALL") String feedbackFilter,
    //                                     @RequestParam(value = "page", required = false, defaultValue = "1") int page,
    //                                     @RequestParam(value = "size", required = false, defaultValue = "10") int size,
    //                                     HttpSession session,
    //                                     Model model){
    //     model.addAttribute("currentMenu", "consultReservationList");
    //     //로그인..
    //     StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
    //     if(student == null){
    //         return "redirect:/portal/studentLoginPage";
    //     }
    //     model.addAttribute("student", student);
    //     model.addAttribute("currentMenu", "consultReservationList");

    //     //위에 아이디 기준으로 상담내역 조회하는 메서드 호출 ㄱㄱ <- 얘는예전거..
    //     // List<Map<String, Object>> reservations = consultRequestService.getReservationsByStudentId(student.getId());
        
    //     //카테고리별조회 //필터망하면얘로되돌리자..
    //     // if(counselTypeId == null){
    //     //     reservations = consultRequestService.getReservationsByStudentId(student.getId());
    //     // }else{
    //     //     reservations = consultRequestService.getReservationsByStudentId(student.getId(), counselTypeId);
    //     // }

    //     PagingResultDto result = 
    //         consultRequestService.getReservaionsByStudentIdWithFilterAndPaging(student.getId(), counselTypeId, feedbackFilter, page, size);
    //     model.addAttribute("reservations", result.getReservations());
    //     model.addAttribute("totalPages", result.getTotalPages());
    //     model.addAttribute("counselTypeId", counselTypeId);
    //     model.addAttribute("feedbackFilter", feedbackFilter);
    //     model.addAttribute("currentPage", page);
    //     model.addAttribute("pageSize", size);

    //     return "job/consult/consultReservationList";
    // }

    @RequestMapping("studentFeedbackForm")
    public String studentFeedbackForm(@RequestParam("counselRequestId") int requestId, 
                                        Model model){
        model.addAttribute("counselRequestId", requestId);
        model.addAttribute("currentMenu", "studentFeedbackForm");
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

    //ui 확인용..
    @RequestMapping("ex")
    public String ex(){
        return "job/consult/ex";
    }
    

    //다시갈아엎는 나의..
    @RequestMapping("counselorDetail")
    public String counselorDetail(Model model, @RequestParam("id") int id){
        JobCounselorDto counselor = consultRequestService.findByCounselorId(id);
        if (counselor.getCareerDetail() != null) {
            counselor.setCareerDetail(
                counselor.getCareerDetail().replace("\n", "<br>")
            );
        }
    model.addAttribute("counselor", counselor);
    model.addAttribute("currentMenu", "counselorDetail");
        System.out.println("상담자 : " + counselor);
        return "job/consult/counselorDetail";
    }

    @RequestMapping("counselRequestPage")
    public String counselRequestPage(HttpSession session, Model model, @RequestParam("id") int id, @ModelAttribute CounselRequestSaveDto dto){
        StudentDto student = (StudentDto)session.getAttribute("studentLoginInfo");
        System.out.println(student);
        if(student == null){
            return "redirect:/portal/studentLoginPage";
        }
        model.addAttribute("student", student); //이름,학번용
        JobCounselorDto counselor = consultRequestService.findByCounselorId(id);
        model.addAttribute("counselor", counselor);
        System.out.println(counselor);
        model.addAttribute("currentMenu", "counselRequestPage");

        return "job/consult/counselRequestPage";
    }

    //저장
    @RequestMapping("saveCounsel")
    public String saveCounsel(CounselRequestSaveDto dto, HttpSession session, Model model){
        StudentDto student = (StudentDto)session.getAttribute("studentLoginInfo");
        model.addAttribute("currentMenu", "saveCounsel");
        dto.setStudentId(student.getId());
        dto.setStudentName(student.getName());
        dto.setStudentNo(student.getStudentNo());
        dto.setCounselState("대기");
        consultRequestService.insertRequest(dto);
        System.out.println(dto);
        return "redirect:/job/consult/consultRequestComplete";
    }


    //새로운 상담내역이요..
    @RequestMapping("consultReservationList")
    public String consultReservationList(Model model, HttpSession session){
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        if(student == null){
            return "redirect:/portal/studentLoginPage";
        }
        System.out.println(student);
        List<CounselHistoryDto> recentList = consultRequestService.findRecentCounsels(student.getId());
        if(recentList == null){
            recentList = new ArrayList<>();
        }
        List<CounselHistoryDto> completeList = consultRequestService.findCompleteCounsels(student.getId());
        model.addAttribute("student", student);
        model.addAttribute("recentList", recentList);
        model.addAttribute("completeList", completeList);
        System.out.println(recentList);
        System.out.println("완료된 상담 내역..." + completeList);
        return "job/consult/consultReservationList";
    }

}
