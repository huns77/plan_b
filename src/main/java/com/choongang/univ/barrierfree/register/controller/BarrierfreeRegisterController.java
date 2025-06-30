package com.choongang.univ.barrierfree.register.controller;


import java.time.LocalDate;
import java.util.ArrayList;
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

import com.choongang.univ.barrierfree.register.dto.BfRegisterAskHelperDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityInfoDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;

import com.choongang.univ.barrierfree.register.dto.BfRegisterHelperStudentDto;

import com.choongang.univ.barrierfree.register.service.BarrierfreeRegisterServiceImpl;

import com.choongang.univ.portal.dto.SemesterDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;


@Controller
@RequestMapping("barrierfree/register")
public class BarrierfreeRegisterController {


    @Autowired
    private BarrierfreeRegisterServiceImpl barrierfreeRegisterService;

    @RequestMapping("barrierFreeAdminChartPage")
    public String barrierFreeAdminChartPage(Model model){

        List<Map<String, Object>> disabilityChartData = barrierfreeRegisterService.forDisabilityNameChart();
        model.addAttribute("disabilityChartData", disabilityChartData);

        List<Map<String, Object>> majorChartData = barrierfreeRegisterService.forMajorChart();
        model.addAttribute("majorChartData", majorChartData);

        return "barrierfree/register/barrierFreeAdminChartPage";
    }

    @RequestMapping("barrierFreeHelperCheckPage")
    public String barrierFreeHelperCheckPage(Model model, HttpSession session) {
        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");
        if (studentLoginInfo == null) {
            // 1. 로그인 정보가 없으면 바로 로그인 알림 페이지로 이동 - 얘는 나의 매칭 페이지로 이동
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierfree/register/barrierFreeMyMatchingPage";
        }
        
        int findStdId = studentLoginInfo.getId();

        // 장애학생 정보 조회
        BfRegisterDisabilityStudentDto disabilityStudentDto = barrierfreeRegisterService.getDisabilityStudentByFindStdId(findStdId);
        int dsId = disabilityStudentDto.getId();

        // 현재 장애학생 상세 정보 조회
        Map<String, Object> nowInfo = barrierfreeRegisterService.getNowDsInfo(dsId);
        model.addAttribute("nowInfo", nowInfo);

        // 매칭 아이디 조회 (서비스 메서드 활용)
        int matchingId = barrierfreeRegisterService.getMatchingIdByStdId(findStdId);
        model.addAttribute("matchingId", matchingId);

        // 도우미 상태 리스트 조회 및 변환
        List<Map<String, Object>> rawStatusList = barrierfreeRegisterService.getHelperStatusByMatchingId(matchingId);
        List<Map<String, Object>> convertedList = convertHelperStatusList(rawStatusList, matchingId);

        model.addAttribute("checkList", convertedList);
        model.addAttribute("today", LocalDate.now());

        return "barrierfree/register/barrierFreeHelperCheckPage";
    }

    private List<Map<String, Object>> convertHelperStatusList(List<Map<String, Object>> rawList, int matchingId) {
        List<Map<String, Object>> resultList = new ArrayList<>();

        for (Map<String, Object> map : rawList) {
            Map<String, Object> newMap = new HashMap<>(map);

            // Date 타입을 LocalDate로 변환
            convertSqlDateToLocalDate(newMap, "start_date");
            convertSqlDateToLocalDate(newMap, "end_date");

            // matchingId 추가
            newMap.put("real_matching_id", matchingId);

            resultList.add(newMap);
        }

        return resultList;
    }

    private void convertSqlDateToLocalDate(Map<String, Object> map, String key) {
        Object obj = map.get(key);
        if (obj instanceof java.sql.Date sqlDate) {
            map.put(key, sqlDate.toLocalDate());
        }
    }
    // 어드민 헬퍼 체크 페이지 (뒤지게 힘들다)
    @RequestMapping("barrierFreeAdminMatchingCheckPage")
    public String barrierFreeAdminMatchingCheckPage(Model model, @RequestParam("matchingId") int matchingId) {
        model.addAttribute("matchingId", matchingId);
        System.out.println("matchingId : " + matchingId);

        // 도우미-장애학생 매칭 상세 정보
        Map<String, Object> nowInfo = barrierfreeRegisterService.getMatchingDetailById(matchingId);
        model.addAttribute("nowInfo", nowInfo);

        // 상태 리스트 조회 및 날짜 변환 처리
        List<Map<String, Object>> rawList = barrierfreeRegisterService.getHelperStatusByMatchingId(matchingId);
        List<Map<String, Object>> checkList = convertHelperStatusList(rawList, matchingId); // 재사용

        model.addAttribute("checkList", checkList);
        model.addAttribute("today", LocalDate.now());

        return "barrierfree/register/barrierFreeAdminMatchingCheckPage";
    }

    // 실험용?
    @RequestMapping("barrierFreeCompletePage")
    public String barrierFreeCompletePage(){
        return "barrierfree/register/barrierFreeCompletePage";
    }

    // 등록 페이지
    @RequestMapping("barrierFreeRegisterDsPage")
    public String barrierFreeRegisterDsPage(HttpSession session, Model model){
        
        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");
        model.addAttribute("studentLoginInfo", studentLoginInfo);

        if (studentLoginInfo != null) {
            BfRegisterDisabilityStudentDto disabilityStudentDto  = barrierfreeRegisterService.getDisabilityStudentByFindStdId(studentLoginInfo.getId());
            model.addAttribute("disabilityStudentDto", disabilityStudentDto);

                if (disabilityStudentDto != null) {
                    model.addAttribute("defense", true);
                }
        } else {
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierfree/register/barrierFreeRegisterDsPage";
        }

        if (barrierfreeRegisterService.countInfo() > 0) {
        System.out.println("이미 기초 정보가 등록되어 있습니다.");
        } else {
            // 주차가 등록되어 있지 않으면 새로 등록
            barrierfreeRegisterService.insertInfo();
            System.out.println("기초 정보 등록 완료");
        }


        return "barrierfree/register/barrierFreeRegisterDsPage";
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

        // ????????

        return "barrierfree/register/barrierFreeCompletePage";
    }

    @RequestMapping("barrierFreeAskHelperPage")
    public String barrierFreeAskHelperPage(HttpSession session, Model model){

        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");
        model.addAttribute("studentLoginInfo", studentLoginInfo);

        if (studentLoginInfo != null) {
            BfRegisterDisabilityStudentDto disabilityStudentDto  = barrierfreeRegisterService.getDisabilityStudentByFindStdId(studentLoginInfo.getId());
            model.addAttribute("disabilityStudentDto", disabilityStudentDto);

        } else {
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierfree/register/barrierFreeAskHelperPage";
        }

        SemesterDto nextSemester = barrierfreeRegisterService.getNextSemester();

        int existingWeekCount = barrierfreeRegisterService.countWeekSchedules(nextSemester.getId());

        if (existingWeekCount > 0) {
            System.out.println("이미 해당 학기의 주차가 등록되어 있습니다.");
        } else {
            // 주차가 등록되어 있지 않으면 새로 등록
            barrierfreeRegisterService.registerAllWeekSchedules(nextSemester.getId());
            System.out.println("주차 등록 완료");
        }

        return "barrierfree/register/barrierFreeAskHelperPage";

    }

    @RequestMapping("askHelperProcess")
    public String askHelperProcess(
        HttpSession session,
        @ModelAttribute BfRegisterAskHelperDto askHelperDto,
        @RequestParam("file") MultipartFile file
        ) {
        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");

        // 뒤늦게 추가 - 문제 생기면 지울것
        if (studentLoginInfo == null) {
            // 1. 로그인 정보가 없으면 바로 로그인 알림 페이지로 이동
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierfree/register/barrierFreeAskHelperPage";
        }

        BfRegisterDisabilityStudentDto needDsId = barrierfreeRegisterService.getDisabilityStudentByFindStdId(studentLoginInfo.getId());

        SemesterDto nextSemester = barrierfreeRegisterService.getNextSemester();

        boolean already = barrierfreeRegisterService.checkAskHelper(needDsId.getId(), nextSemester.getId());
        if (already) {
            return "redirect:/barrierfree/register/barrierFreeAskHelperPage?already=true";
        }
        
        askHelperDto.setDsId(needDsId.getId());
        askHelperDto.setSemesterId(nextSemester.getId());
        
        String fileLink = barrierfreeRegisterService.saveAskHelperPdf(file).getFileLink();
        askHelperDto.setFileLink(fileLink);

        barrierfreeRegisterService.AskHelperRegister(askHelperDto);

        return "redirect:/barrierfree/register/barrierFreeAskHelperPage?success=true";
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
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierfree/register/barrierFreeRegisterHelperPage";
        }

        SemesterDto nextSemester = barrierfreeRegisterService.getNextSemester();

        int existingWeekCount = barrierfreeRegisterService.countWeekSchedules(nextSemester.getId());

        if (existingWeekCount > 0) {
            System.out.println("이미 해당 학기의 주차가 등록되어 있습니다.");
        } else {
            // 주차가 등록되어 있지 않으면 새로 등록
            barrierfreeRegisterService.registerAllWeekSchedules(nextSemester.getId());
            System.out.println("주차 등록 완료");
        }

        return "barrierfree/register/barrierFreeRegisterHelperPage";
    }

    @RequestMapping("helperStudentProcess")
    public String helperStudentProcess(
        HttpSession session,
        @ModelAttribute BfRegisterHelperStudentDto helperStudentDto,
        @RequestParam("file") MultipartFile file
    ){
        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");

        // 뒤늦게 추가 - 문제 생기면 지울것
        if (studentLoginInfo == null) {
            // 1. 로그인 정보가 없으면 바로 로그인 알림 페이지로 이동
            return "redirect:/portal/studentLoginPage?redirectUrl=/barrierfree/register/barrierFreeRegisterHelperPage";
        }

        SemesterDto nextSemester = barrierfreeRegisterService.getNextSemester();


        boolean already = barrierfreeRegisterService.checkHelperStudent(studentLoginInfo.getId(), nextSemester.getId());
        if (already) {
            return "redirect:/barrierfree/register/barrierFreeRegisterHelperPage?already=true";
        }

        boolean history = barrierfreeRegisterService.getHelperHistory(studentLoginInfo.getId());
        if (history) {
            return "redirect:/barrierfree/register/barrierFreeRegisterHelperPage?history=true";
        }

        helperStudentDto.setFindStdId(studentLoginInfo.getId());
        helperStudentDto.setSemesterId(nextSemester.getId());
        String fileLink = barrierfreeRegisterService.saveHelperStudentPdf(file).getFileLink();
        helperStudentDto.setFileLink(fileLink);

        barrierfreeRegisterService.helperStudentRegister(helperStudentDto);

        return "redirect:/barrierfree/register/barrierFreeRegisterHelperPage?success=true";
    }

    @RequestMapping("barrierFreeAdminAllDsPage")
    public String barrierFreeAdminAllDsPage(Model model){
        List<Map<String, Object>> dsList = barrierfreeRegisterService.getAllDisabilityStudents();
        model.addAttribute("dsList", dsList);

        return "barrierfree/register/barrierFreeAdminAllDsPage";
    }

    @RequestMapping("barrierFreeModalTestPage")
    public String barrierFreeModalTestPage(){
        return "barrierfree/register/barrierFreeModalTestPage";
    }

    @RequestMapping("barrierFreeAdminCanMatchingPage")
    public String barrierFreeAdminCanMatchingPage(Model model){

    SemesterDto nextSemester = barrierfreeRegisterService.getNextSemester();

    int existingWeekCount = barrierfreeRegisterService.countWeekSchedules(nextSemester.getId());

    if (existingWeekCount > 0) {
        System.out.println("이미 해당 학기의 주차가 등록되어 있습니다.");
    } else {
        // 주차가 등록되어 있지 않으면 새로 등록
        barrierfreeRegisterService.registerAllWeekSchedules(nextSemester.getId());
        System.out.println("주차 등록 완료");
    }

        List<Map<String, Object>> dsList = barrierfreeRegisterService.getAllDsMatching();
        model.addAttribute("dsList", dsList);

        List<Map<String, Object>> helperList = barrierfreeRegisterService.getAllHelperMatching();
        model.addAttribute("helperList", helperList);


        return "barrierfree/register/barrierFreeAdminCanMatchingPage";
    }

    @RequestMapping("barrierFreeAdminMatchingDetailPage")
    public String barrierFreeAdminMatchingDetailPage(Model model){

        List<Map<String, Object>> matchingList = barrierfreeRegisterService.getMatchingList();
        model.addAttribute("matchingList", matchingList);

        LocalDate today = LocalDate.now();

        Integer semesterId = barrierfreeRegisterService.getCurrentSemesterId(today);
        if (semesterId == null) {
            System.out.println("현재 진행중인 학기가 없습니다");
            return "barrierfree/register/barrierFreeAdminMatchingDetailPage"; 
        }

        LocalDate semesterEndDate = barrierfreeRegisterService.getSemesterEndDateById(semesterId);

        if (today.isAfter(semesterEndDate)) {
            barrierfreeRegisterService.updateMatchingBySemesterId(semesterId);
            barrierfreeRegisterService.updateHelperStatusBySemesterId(semesterId);
            System.out.println("학기 종료에 따라 매칭 상태가 업데이트 되었습니다.");
        } else {
            System.out.println("아직 학기가 종료되지 않았습니다.");
        }

        return "barrierfree/register/barrierFreeAdminMatchingDetailPage";
    }

    @RequestMapping("barrierFreeAdminMatchingCancelPage")
    public String barrierFreeAdminMatchingCancelPage(Model model){

        List<Map<String, Object>> cancelList = barrierfreeRegisterService.getMatchingCancelList();
        System.out.println("cancelList size = " + cancelList.size());
        model.addAttribute("cancelList", cancelList);

        return "barrierfree/register/barrierFreeAdminMatchingCancelPage";
    }

    @RequestMapping("barrierFreeMyMatchingPage")
    public String barrierFreeMyMatchingPage(Model model, HttpSession session) {

        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");
        if (studentLoginInfo == null) {
            // 로그인 안 한 경우
            return "redirect:/portal/studentLoginPage?redirectUrl=%2FbarrierFree";
        }
        BfRegisterDisabilityStudentDto disabilityStudentDto  = barrierfreeRegisterService.getDisabilityStudentByFindStdId(studentLoginInfo.getId());
        model.addAttribute("disabilityStudentDto", disabilityStudentDto);
        if (disabilityStudentDto == null) {
            return "barrierfree/register/barrierFreeRegisterDsPageAlert";
        }
        int dsId = disabilityStudentDto.getId();

        Map<String, Object> dsInfo = barrierfreeRegisterService.getDsInfo(dsId);
        model.addAttribute("dsInfo", dsInfo);

        List<Map<String, Object>> detailInfo = barrierfreeRegisterService.forDsInfo(dsId);
        model.addAttribute("detailInfo", detailInfo);

        Map<String, Object> nowInfo = barrierfreeRegisterService.getNowDsInfo(dsId);
        model.addAttribute("nowInfo", nowInfo);

        List<Map<String, Object>> beforeList = barrierfreeRegisterService.getBeforeDsInfoList(dsId);

        for (Map<String, Object> map : beforeList) {
        Integer eachMatchingId = (Integer) map.get("matching_id");
        boolean reviewExist = false;
        if (eachMatchingId != null) {
            reviewExist = barrierfreeRegisterService.doesReviewExist(eachMatchingId);
        }
        map.put("reviewExist", reviewExist);
    }
        model.addAttribute("beforeList", beforeList);

        return "barrierfree/register/barrierFreeMyMatchingPage";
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

        return "barrierfree/register/barrierFreeAdminDsDetailPage";
    }

    @RequestMapping("barrierFreeHelperMyPage")
    public String barrierFreeHelperMyPage(Model model, HttpSession session) {

        StudentDto studentLoginInfo = (StudentDto) session.getAttribute("studentLoginInfo");
        if (studentLoginInfo == null) {
            // 1. 로그인 정보가 없으면 바로 로그인 알림 페이지로 이동
            return "redirect:/portal/studentLoginPage?redirectUrl=%2FbarrierFree";
        }

        model.addAttribute("studentLoginInfo", studentLoginInfo);

        // 2. 장애학생 여부 확인: 장애 학생은 도우미 마이페이지에 접근 불가
        BfRegisterDisabilityStudentDto disabilityStudentDto =
            barrierfreeRegisterService.getDisabilityStudentByFindStdId(studentLoginInfo.getId());
        if (disabilityStudentDto != null) {
            
            return "barrierfree/register/barrierFreeRegisterDsAlert"; // defense 스크립트가 있는 페이지를 반환
        }

        // 3. 도우미 여부 확인: 도우미가 아니면 접근 불가
        BfRegisterHelperStudentDto helperStudentDto =
            barrierfreeRegisterService.getHelperStudent(studentLoginInfo.getId());
        if (helperStudentDto == null) {
            
            return "barrierfree/register/barrierFreeRegisterDsAlert"; // defense 스크립트가 있는 페이지를 반환
        }

        // --- 여기까지 왔다면, 로그인되어 있고, 장애학생이 아니며, 도우미로 등록된 사용자임이 확실합니다. ---
        // 이제 안전하게 도우미 관련 정보를 불러와 모델에 추가합니다.
        int hsId = helperStudentDto.getId();

        Map<String, Object> helperInfo = barrierfreeRegisterService.getHsInfo(hsId);
        // getHsInfo가 null을 반환할 가능성이 있다면 여기서도 null 체크 필요
        if (helperInfo != null) {
            model.addAttribute("helperInfo", helperInfo);
        } else {
            // 이 경우는 거의 없겠지만, helperInfo가 null인 예외 상황도 처리할 수 있습니다.
            // 예를 들어, defense를 true로 다시 설정하거나, 다른 오류 메시지를 표시합니다.
            
            return "barrierfree/register/barrierFreeRegisterDsAlert";
        }


        Map<String, Object> nowInfo = barrierfreeRegisterService.getNowHelperInfo(hsId);
        model.addAttribute("nowInfo", nowInfo);

        List<Map<String, Object>> beforeList = barrierfreeRegisterService.getBeforeHelperInfoList(hsId);
        model.addAttribute("beforeList", beforeList);

        // 모든 조건 통과 및 데이터 로딩 완료
        return "barrierfree/register/barrierFreeHelperMyPage";
    }

    @RequestMapping("barrierFreeAdminHelperDetailPage")
    public String barrierFreeAdminHelperDetailPage(Model model, @RequestParam("id") int id){
        Map<String, Object> helperInfo = barrierfreeRegisterService.getHsInfo(id);
        model.addAttribute("helperInfo", helperInfo);

        Map<String, Object> nowInfo = barrierfreeRegisterService.getNowHelperInfo(id);
        model.addAttribute("nowInfo", nowInfo);
        
        List<Map<String, Object>> beforeList = barrierfreeRegisterService.getBeforeHelperInfoList(id);
        for (Map<String, Object> map : beforeList) {
        Integer eachMatchingId = (Integer) map.get("matching_id");
        boolean reviewExist = false;
        if (eachMatchingId != null) {
            reviewExist = barrierfreeRegisterService.doesReviewExist(eachMatchingId);
        }
        map.put("reviewExist", reviewExist);
        }
        model.addAttribute("beforeList", beforeList);

        return "barrierfree/register/barrierFreeAdminHelperDetailPage";
    }

    @RequestMapping("barrierFreeAdminAllHelperPage")
    public String barrierFreeAdminAllHelperPage(Model model){
        List<Map<String, Object>> helperList = barrierfreeRegisterService.getNowHelperList();
        model.addAttribute("helperList", helperList);

        return "barrierfree/register/barrierFreeAdminAllHelperPage";
    }

    @RequestMapping("barrierFreeAdminHelperBlackPage")
    public String barrierFreeAdminHelperBlackPage(Model model){
        List<Map<String, Object>> blackList = barrierfreeRegisterService.getBlackHelperList();
        model.addAttribute("blackList", blackList);

        return "barrierfree/register/barrierFreeAdminHelperBlackPage";
    }

    @RequestMapping("barrierFreeHelperInfoPage")
    public String barrierFreeHelperInfoPage(){
        return "barrierfree/register/barrierFreeHelperInfoPage";
    }

    @RequestMapping("copyCopyRoomRoom")
    public String copyCopyRoomRoom(){
        return "barrierfree/register/copyCopyRoomRoom";
    }

// @RequestMapping("barrierFreeAdminRegisterWeekSchedulePage")
// public String barrierFreeAdminRegisterWeekSchedulePage(Model model) {
//     SemesterDto nextSemester = barrierfreeRegisterService.getNextSemester();

//     int existingWeekCount = barrierfreeRegisterService.countWeekSchedules(nextSemester.getId());

//     if (existingWeekCount > 0) {
//         model.addAttribute("message", "이미 해당 학기의 주차가 등록되어 있습니다.");
//     } else {
//         // 주차가 등록되어 있지 않으면 새로 등록
//         barrierfreeRegisterService.registerAllWeekSchedules(nextSemester.getId());
//         model.addAttribute("message", "주차 등록 완료!");
//     }

//     return "barrierFree/register/barrierFreeAdminRegisterWeekSchedulePage"; // 이 HTML 만들어두면 됨
// }



}
