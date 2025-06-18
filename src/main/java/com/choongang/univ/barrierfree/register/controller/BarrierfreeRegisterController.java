package com.choongang.univ.barrierfree.register.controller;


import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.register.dto.BfRegisterAskHelperDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityInfoDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterHelperMatchingDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterHelperStudentDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterMatchingInfoDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterWeekScheduleDto;
import com.choongang.univ.barrierfree.register.service.BarrierfreeRegisterServiceImpl;
import com.choongang.univ.portal.dto.SemesterDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;
import jakarta.websocket.OnClose;

@Controller
@RequestMapping("barrierFree/register")
public class BarrierfreeRegisterController {
    
    @Autowired
    private BarrierfreeRegisterServiceImpl barrierfreeRegisterService;

    @RequestMapping("barrierFreeHelperCheckPage")
    public String barrierFreeHelperCheckPage(Model model, HttpSession session) {
        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");
        BfRegisterDisabilityStudentDto disabilityStudentDto  = barrierfreeRegisterService.getDisabilityStudentByFindStdId(studentLoginInfo.getId());

        int dsId = disabilityStudentDto.getId();

        Map<String, Object> nowInfo = barrierfreeRegisterService.getNowDsInfo(dsId);
        model.addAttribute("nowInfo", nowInfo);

        // matching_id 꺼내기 (안전하게 int로 변환)
        int matchingId = 0;
        Object matchingIdObj = nowInfo.get("matching_id");
        if (matchingIdObj != null && matchingIdObj instanceof Number) {
            matchingId = ((Number) matchingIdObj).intValue();
        }

        List<Map<String, Object>> rawList = barrierfreeRegisterService.getHelperStatusByMatchingId(matchingId);
        List<Map<String, Object>> convertedList = new ArrayList<>();

        for (Map<String, Object> map : rawList) {
            Map<String, Object> newMap = new HashMap<>(map);

            // start_date 변환
            java.sql.Date startDateSql = (java.sql.Date) map.get("start_date");
            if (startDateSql != null) {
                newMap.put("start_date", startDateSql.toLocalDate());
            }

            // end_date 변환
            java.sql.Date endDateSql = (java.sql.Date) map.get("end_date");
            if (endDateSql != null) {
                newMap.put("end_date", endDateSql.toLocalDate());
            }

            convertedList.add(newMap);
        }

        model.addAttribute("checkList", convertedList);
        model.addAttribute("today", LocalDate.now());

        return "barrierFree/register/barrierFreeHelperCheckPage";
    }

    // 어드민 헬퍼 체크 페이지 (뒤지게 힘들다)
    @RequestMapping("barrierFreeAdminMatchingCheckPage")
    public String barrierFreeAdminMatchingCheckPage(Model model, @RequestParam("matchingId") int matchingId){
        model.addAttribute("matchingId", matchingId);
        System.out.println("matchingId : " + matchingId);

        Map<String, Object> nowInfo = barrierfreeRegisterService.getMatchingDetailById(matchingId);
        model.addAttribute("nowInfo", nowInfo);

        List<Map<String, Object>> checkList = barrierfreeRegisterService.getHelperStatusByMatchingId(matchingId);
        model.addAttribute("checkList", checkList);

        return "barrierFree/register/barrierFreeAdminMatchingCheckPage";
    }

    // 실험용?
    @RequestMapping("barrierFreeCompletePage")
    public String barrierFreeCompletePage(){
        return "barrierFree/register/barrierFreeCompletePage";
    }

    // 등록 페이지
    @RequestMapping("barrierFreeRegisterDsPage")
    public String barrierFreeRegisterDsPage(HttpSession session, Model model){
        
        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");
        model.addAttribute("studentLoginInfo", studentLoginInfo);

        if (studentLoginInfo != null) {
            BfRegisterDisabilityStudentDto disabilityStudentDto  = barrierfreeRegisterService.getDisabilityStudentByFindStdId(studentLoginInfo.getId());
            model.addAttribute("disabilityStudentDto", disabilityStudentDto);
        } else {
            return "barrierFree/register/barrierFreeRegisterloginAlert";
        }

        return "barrierFree/register/barrierFreeRegisterDsPage";
    }

    @RequestMapping("registerDisabilityProcess")
    public String registerDisabilityProcess(
        @ModelAttribute BfRegisterDisabilityStudentDto disabilityStudentDto,
        @RequestParam("file") MultipartFile file
    ) {
        // 1. 파일 저장
        String fileLink = barrierfreeRegisterService.saveDisabilityStudentPdf(file).getFileLink();
        disabilityStudentDto.setFileLink(fileLink);

        // 2. 장애학생 등록
        barrierfreeRegisterService.disabilityStudentRegister(disabilityStudentDto);

        // 3. 장애 정보 리스트 연결 후 등록
        List<BfRegisterDisabilityInfoDto> disabilities = disabilityStudentDto.getDisabilities();
        if (disabilities != null) {
            for (BfRegisterDisabilityInfoDto infoDto : disabilities) {
                infoDto.setDsId(disabilityStudentDto.getId());
                barrierfreeRegisterService.disabilityInfoRegister(infoDto);
            }
        }

        return "barrierFree/register/barrierFreeCompletePage";
    }

    @RequestMapping("barrierFreeAskHelperPage")
    public String barrierFreeAskHelperPage(HttpSession session, Model model){

        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");
        model.addAttribute("studentLoginInfo", studentLoginInfo);

        if (studentLoginInfo != null) {
            BfRegisterDisabilityStudentDto disabilityStudentDto  = barrierfreeRegisterService.getDisabilityStudentByFindStdId(studentLoginInfo.getId());
            model.addAttribute("disabilityStudentDto", disabilityStudentDto);

        } else {
            return "barrierFree/register/barrierFreeRegisterloginAlert";
        }

        return "barrierFree/register/barrierFreeAskHelperPage";

    }

    @RequestMapping("askHelperProcess")
    public String askHelperProcess(
        HttpSession session,
        @ModelAttribute BfRegisterAskHelperDto askHelperDto,
        @RequestParam("file") MultipartFile file
        ) {
        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");

        BfRegisterDisabilityStudentDto needDsId = barrierfreeRegisterService.getDisabilityStudentByFindStdId(studentLoginInfo.getId());

        SemesterDto nextSemester = barrierfreeRegisterService.getNextSemester();

        boolean already = barrierfreeRegisterService.checkAskHelper(needDsId.getId(), nextSemester.getId());
        if (already) {
            return "redirect:/barrierFree/register/barrierFreeAskHelperPage?already=true";
        }
        
        askHelperDto.setDsId(needDsId.getId());
        askHelperDto.setSemesterId(nextSemester.getId());
        
        String fileLink = barrierfreeRegisterService.saveAskHelperPdf(file).getFileLink();
        askHelperDto.setFileLink(fileLink);

        barrierfreeRegisterService.AskHelperRegister(askHelperDto);

        return "redirect:/barrierFree/register/barrierFreeAskHelperPage?success=true";
    }

    @RequestMapping("barrierFreeRegisterHelperPage")
    public String barrierFreeRegisterHelperPage(HttpSession session, Model model){
        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");
        model.addAttribute("studentLoginInfo", studentLoginInfo);

        if (studentLoginInfo != null) {
            BfRegisterDisabilityStudentDto disabilityStudentDto = barrierfreeRegisterService.getDisabilityStudentByFindStdId(studentLoginInfo.getId());

            if (disabilityStudentDto != null) {
                model.addAttribute("defense", true);
            }

        } else {
            return "barrierFree/register/barrierFreeRegisterloginAlert";
        }

        return "barrierFree/register/barrierFreeRegisterHelperPage";
    }

    @RequestMapping("helperStudentProcess")
    public String helperStudentProcess(
        HttpSession session,
        @ModelAttribute BfRegisterHelperStudentDto helperStudentDto,
        @RequestParam("file") MultipartFile file
    ){
        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");

        SemesterDto nextSemester = barrierfreeRegisterService.getNextSemester();


        boolean already = barrierfreeRegisterService.checkHelperStudent(studentLoginInfo.getId(), nextSemester.getId());
        if (already) {
            return "redirect:/barrierFree/register/barrierFreeRegisterHelperPage?already=true";
        }

        boolean history = barrierfreeRegisterService.getHelperHistory(studentLoginInfo.getId());
        if (history) {
            return "redirect:/barrierFree/register/barrierFreeRegisterHelperPage?history=true";
        }

        helperStudentDto.setFindStdId(studentLoginInfo.getId());
        helperStudentDto.setSemesterId(nextSemester.getId());
        String fileLink = barrierfreeRegisterService.saveHelperStudentPdf(file).getFileLink();
        helperStudentDto.setFileLink(fileLink);

        barrierfreeRegisterService.helperStudentRegister(helperStudentDto);

        return "redirect:/barrierFree/register/barrierFreeRegisterHelperPage?success=true";
    }

    @RequestMapping("barrierFreeAdminAllDsPage")
    public String barrierFreeAdminAllDsPage(Model model){
        List<Map<String, Object>> dsList = barrierfreeRegisterService.getAllDisabilityStudents();
        model.addAttribute("dsList", dsList);

        return "barrierFree/register/barrierFreeAdminAllDsPage";
    }

    @RequestMapping("barrierFreeModalTestPage")
    public String barrierFreeModalTestPage(){
        return "barrierFree/register/barrierFreeModalTestPage";
    }

    @RequestMapping("barrierFreeAdminCanMatchingPage")
    public String barrierFreeAdminCanMatchingPage(Model model){

        List<Map<String, Object>> dsList = barrierfreeRegisterService.getAllDsMatching();
        model.addAttribute("dsList", dsList);

        List<Map<String, Object>> helperList = barrierfreeRegisterService.getAllHelperMatching();
        model.addAttribute("helperList", helperList);


        return "barrierFree/register/barrierFreeAdminCanMatchingPage";
    }

    @RequestMapping("barrierFreeAdminMatchingDetailPage")
    public String barrierFreeAdminMatchingDetailPage(Model model){

        List<Map<String, Object>> matchingList = barrierfreeRegisterService.getMatchingList();
        model.addAttribute("matchingList", matchingList);

        return "barrierFree/register/barrierFreeAdminMatchingDetailPage";
    }

    @RequestMapping("barrierFreeAdminMatchingCancelPage")
    public String barrierFreeAdminMatchingCancelPage(Model model){

        List<Map<String, Object>> cancelList = barrierfreeRegisterService.getMatchingCancelList();
        System.out.println("cancelList size = " + cancelList.size());
        model.addAttribute("cancelList", cancelList);

        return "barrierFree/register/barrierFreeAdminMatchingCancelPage";
    }

    @RequestMapping("barrierFreeMyMatchingPage")
    public String barrierFreeMyMatchingPage(Model model, HttpSession session) {

        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");
        if (studentLoginInfo == null) {
            // 로그인 안 한 경우
            return "barrierFree/register/barrierFreeRegisterloginAlert";
        }
        BfRegisterDisabilityStudentDto disabilityStudentDto  = barrierfreeRegisterService.getDisabilityStudentByFindStdId(studentLoginInfo.getId());
        model.addAttribute("disabilityStudentDto", disabilityStudentDto);

        int dsId = disabilityStudentDto.getId();

        Map<String, Object> dsInfo = barrierfreeRegisterService.getDsInfo(dsId);
        model.addAttribute("dsInfo", dsInfo);

        List<Map<String, Object>> detailInfo = barrierfreeRegisterService.forDsInfo(dsId);
        model.addAttribute("detailInfo", detailInfo);

        Map<String, Object> nowInfo = barrierfreeRegisterService.getNowDsInfo(dsId);
        model.addAttribute("nowInfo", nowInfo);

        List<Map<String, Object>> beforeList = barrierfreeRegisterService.getBeforeDsInfoList(dsId);
        model.addAttribute("beforeList", beforeList);

        return "barrierFree/register/barrierFreeMyMatchingPage";
    }

    @RequestMapping("barrierFreeAdminDsDetailPage")
    public String barrierFreeAdminDsDetailPage(Model model,
    @RequestParam("id") int id){

        Map<String, Object> dsInfo = barrierfreeRegisterService.getDsInfo(id);
        model.addAttribute("dsInfo", dsInfo);
        System.out.println("dsInfo for id " + id + " = " + dsInfo);

        List<Map<String, Object>> detailInfo = barrierfreeRegisterService.forDsInfo(id);
        model.addAttribute("detailInfo", detailInfo);

        Map<String, Object> nowInfo = barrierfreeRegisterService.getNowDsInfo(id);
        model.addAttribute("nowInfo", nowInfo);

        List<Map<String, Object>> beforeList = barrierfreeRegisterService.getBeforeDsInfoList(id);
        model.addAttribute("beforeList", beforeList);

        return "barrierFree/register/barrierFreeAdminDsDetailPage";
    }

    @RequestMapping("barrierFreeHelperMyPage")
    public String barrierFreeHelperMyPage(Model model, HttpSession session) {

    StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");
    if (studentLoginInfo == null) {
        return "barrierFree/register/barrierFreeRegisterloginAlert";
    }

    model.addAttribute("studentLoginInfo", studentLoginInfo);

    // 장애학생 여부 확인
    BfRegisterDisabilityStudentDto disabilityStudentDto =
        barrierfreeRegisterService.getDisabilityStudentByFindStdId(studentLoginInfo.getId());
    if (disabilityStudentDto != null) {
        model.addAttribute("defense", true);
    }

    // 도우미 여부 확인 및 정보 처리
    BfRegisterHelperStudentDto helperStudentDto =
        barrierfreeRegisterService.getHelperStudent(studentLoginInfo.getId());

    if (helperStudentDto != null) {
        int hsId = helperStudentDto.getId();

        Map<String, Object> helperInfo = barrierfreeRegisterService.getHsInfo(hsId);
        model.addAttribute("helperInfo", helperInfo);

        Map<String, Object> nowInfo = barrierfreeRegisterService.getNowHelperInfo(hsId);
        model.addAttribute("nowInfo", nowInfo);

        List<Map<String, Object>> beforeList = barrierfreeRegisterService.getBeforeHelperInfoList(hsId);
        model.addAttribute("beforeList", beforeList);
    } else {
        // 도우미 등록이 안 된 경우
        model.addAttribute("defense", true);
    }

    return "barrierFree/register/barrierFreeHelperMyPage";
    }

    @RequestMapping("barrierFreeAdminHelperDetailPage")
    public String barrierFreeAdminHelperDetailPage(Model model, @RequestParam("id") int id){
        Map<String, Object> helperInfo = barrierfreeRegisterService.getHsInfo(id);
        model.addAttribute("helperInfo", helperInfo);

        Map<String, Object> nowInfo = barrierfreeRegisterService.getNowHelperInfo(id);
        model.addAttribute("nowInfo", nowInfo);
        
        List<Map<String, Object>> beforeList = barrierfreeRegisterService.getBeforeHelperInfoList(id);
        model.addAttribute("beforeList", beforeList);

        return "barrierFree/register/barrierFreeAdminHelperDetailPage";
    }

    @RequestMapping("barrierFreeAdminAllHelperPage")
    public String barrierFreeAdminAllHelperPage(Model model){
        List<Map<String, Object>> helperList = barrierfreeRegisterService.getNowHelperList();
        model.addAttribute("helperList", helperList);

        return "barrierFree/register/barrierFreeAdminAllHelperPage";
    }

    @RequestMapping("barrierFreeAdminHelperBlackPage")
    public String barrierFreeAdminHelperBlackPage(Model model){
        List<Map<String, Object>> blackList = barrierfreeRegisterService.getBlackHelperList();
        model.addAttribute("blackList", blackList);

        return "barrierFree/register/barrierFreeAdminHelperBlackPage";
    }

@RequestMapping("barrierFreeAdminRegisterWeekSchedulePage")
public String barrierFreeAdminRegisterWeekSchedulePage(Model model) {
    SemesterDto nextSemester = barrierfreeRegisterService.getNextSemester();

    int existingWeekCount = barrierfreeRegisterService.countWeekSchedules(nextSemester.getId());

    if (existingWeekCount > 0) {
        model.addAttribute("message", "이미 해당 학기의 주차가 등록되어 있습니다.");
    } else {
        // 주차가 등록되어 있지 않으면 새로 등록
        barrierfreeRegisterService.registerAllWeekSchedules(nextSemester.getId());
        model.addAttribute("message", "주차 등록 완료!");
    }

    return "barrierFree/register/barrierFreeAdminRegisterWeekSchedulePage"; // 이 HTML 만들어두면 됨
}




    






}
