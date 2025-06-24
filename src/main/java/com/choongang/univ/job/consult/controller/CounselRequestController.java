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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.job.consult.dto.AdminConsultListDto;
import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;
import com.choongang.univ.job.consult.dto.JobCounselorDto;
import com.choongang.univ.job.consult.dto.StudentFeedbackDto;
import com.choongang.univ.job.consult.servcie.AdminConsultService;
import com.choongang.univ.job.consult.servcie.ConsultRequestService;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("job/consult")
public class CounselRequestController {

    private final ConsultRequestService consultRequestService;

    CounselRequestController(ConsultRequestService consultRequestService) {
        this.consultRequestService = consultRequestService;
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
    public String consultRequestComplete(){
        return "job/consult/consultRequestComplete";
    }

    //상담신청내역은 여기에서..
    @RequestMapping("consultReservationList")
    public String consultReservationList(@RequestParam(value = "counselTypeId", required = false) Integer counselTypeId,
                                        @ModelAttribute CounselRequestSaveDto dto,
                                        HttpSession session,
                                        Model model){

        //로그인..
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");
        if(student == null){
            return "redirect:/portal/studentLoginPage";
        }
        model.addAttribute("student", student);
        //위에 아이디 기준으로 상담내역 조회하는 메서드 호출 ㄱㄱ
        List<Map<String, Object>> reservations = consultRequestService.getReservationsByStudentId(student.getId());
        
        //카테고리별조회
        if(counselTypeId == null){
            reservations = consultRequestService.getReservationsByStudentId(student.getId());
        }else{
            reservations = consultRequestService.getReservationsByStudentId(student.getId(), counselTypeId);
        }

        // 테스트용으로 첫 번째 상담 상태 '완료' 바꾸기
        // if (!reservations.isEmpty()) {
        //      Map<String , Object> first = reservations.get(0);
        //      first.put("request.counselState", "완료");
        // }
        model.addAttribute("reservations", reservations);
        model.addAttribute("counselTypeId", counselTypeId);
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

    @RequestMapping("mindPostIt")
    public String mindPostIt(){
        return "job/consult/mindPostIt";
    }


    //ui 확인용..
    @RequestMapping("ex")
    public String ex(){
        return "job/consult/ex";
    }
    
}
