package com.choongang.univ.barrierfree.linku.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.barrierfree.linku.dto.LinkuArticleDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuNoticeDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.auth.service.MemberAuthService;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin/barrierFree")
public class AdminController {

    @Autowired
    private LinkuServiceImpl linkuService;

    @Autowired
    private MemberAuthService memberAuthService;

    @RequestMapping("linkuStudentManagement")
    public String linkuStudentManagement(HttpSession session, Model model, 
    @RequestParam(value = "sort", required = false) String sort,
    @RequestParam(value = "page", required = false, defaultValue = "1") int page,
    @RequestParam(value="searchOption", required=false) String searchOption,
    @RequestParam(value="searchWord", required=false) String searchWord) {

        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        // 세션 들어가는지 확인용
        System.out.println("관리자 세션: " + administrationDto);

        int pageSize = 10; // 한 페이지에 보여줄 일반 게시글 수
        int totalCount = linkuService.getTotalArticleCount(searchOption, searchWord);
        int totalPage = (int) Math.ceil((double) totalCount / pageSize);

        List<Map<String, Object>> dataList = linkuService.getArticleListByPaging(page, pageSize, searchOption, searchWord);

        // 페이징
        // List<Map<String, Object>> dataListP = linkuService.getArticleListBySort(sort, searchOption, searchWord);

        // prepare popularList with student nickname
        List<LinkuArticleDto> top3Articles = linkuService.getTop3PopularArticlesByLikes();
        List<Map<String, Object>> popularList = new ArrayList<>();
        for (LinkuArticleDto article : top3Articles) {
            Map<String, Object> map = new HashMap<>();
            map.put("linkuArticleDto", article);

            LinkuStudentDto student = linkuService.getByDsStudentId(article.getLinkuStudentId());
            map.put("linkuStudentDto", student);

            int commentCount = linkuService.getLinkuCommentListByArticleId(article.getId()).size();
            int articleCount = linkuService.getArticleLikeCount(article.getId());

            map.put("commentCount", commentCount);
            map.put("articleCount", articleCount);   

            popularList.add(map);
        }

        model.addAttribute("dataList", dataList);
        // model.addAttribute("dataListP", dataListP);
        model.addAttribute("popularList", popularList);

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);


        return "barrierFree/linku/admin/linkuStudentManagement";
    }

    @RequestMapping("linkuReadArticleManagement")
    public String linkuReadArticleManagement(
        HttpSession session,
        Model model,
        @RequestParam("id") int id) {

        // === 1) 게시글 데이터 ===
        Map<String, Object> articleData = linkuService.getArticle(id);
        int likeCount = linkuService.getArticleLikeCount(id);
        List<Map<String, Object>> linkuCommentList = linkuService.getLinkuCommentListByArticleId(id);

        model.addAttribute("articleData", articleData);
        model.addAttribute("likeCount", likeCount);
        model.addAttribute("linkuCommentList", linkuCommentList);

        // === 2) 세션에서 studentDto 직접 가져오기 ===
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        System.out.println("세션 studentDto = " + studentDto);

        if (studentDto != null) {
            BfRegisterDisabilityStudentDto bfRegisterDisabilityStudentDto =
                    memberAuthService.bfStdInfoWithStdLogin(studentDto);

            if (bfRegisterDisabilityStudentDto != null) {
                int findStdId = bfRegisterDisabilityStudentDto.getFindStdId();
                LinkuStudentDto linkuStudentInfo = linkuService.getByDsStudentId(findStdId);
                session.setAttribute("linkuStudentInfo", linkuStudentInfo);
            } else {
                session.setAttribute("linkuStudentInfo", null);
            }

            System.out.println("학생세션 bfRegisterDisabilityStudentDto: " + bfRegisterDisabilityStudentDto);
            System.out.println("학생세션 linkuStudentInfo: " + session.getAttribute("linkuStudentInfo"));

        } else {
            System.out.println("포털 로그인 세션 없음!");
            session.setAttribute("linkuStudentInfo", null);
        }


        return "barrierFree/linku/admin/linkuReadArticleManagement";
    }

    @RequestMapping("linkuNoticeRegistration")
    public String linkuNoticeRegistration(HttpSession session) {

        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        System.out.println("관리자 세션: " + administrationDto);

        return "barrierFree/linku/admin/linkuNoticeRegistration";
    }

    @RequestMapping("linkuNoticeRegistrationProcess")
    public String linkuNoticeRegistrationProcess(HttpSession session, LinkuNoticeDto noticeDto) {

        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        // 세션 들어가는지 확인용
        System.out.println("관리자 세션: " + administrationDto);

        // 관리자 ID 세팅
        noticeDto.setAdminId(administrationDto.getId());

        linkuService.registerLinkuNotice(noticeDto);

        return "redirect:/admin/barrierFree";
    }

    @RequestMapping("linkuProgramRegistration")
    public String linkuProgramRegistration(HttpSession session) {

        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        // 세션 들어가는지 확인용
        System.out.println("관리자 세션: " + administrationDto);

        return "barrierFree/linku/admin/linkuProgramRegistration";
    }

    @RequestMapping("deleteArticleProcessManagement")
    public String deleteArticleProcessManagement(@RequestParam("id") int id) {

        linkuService.deleteArticle(id);

        return "barrierFree/linku/admin/linkuReadArticleManagement";
    }

}
