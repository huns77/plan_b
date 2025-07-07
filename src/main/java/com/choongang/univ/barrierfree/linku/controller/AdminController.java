package com.choongang.univ.barrierfree.linku.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.linku.dto.LinkuNoticeDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.auth.service.MemberAuthService;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("admin/barrierFree")
public class AdminController {

    @Autowired
    private LinkuServiceImpl linkuService;

    @Autowired
    private MemberAuthService memberAuthService;

    @RequestMapping("linkuMainBoardtManagement")
    public String linkuMainBoardtManagement(HttpSession session, Model model, 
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

        List<Map<String, Object>> dataList = linkuService.getArticleListByPaging(page, pageSize, sort, searchOption, searchWord);

        // 페이징
        // List<Map<String, Object>> dataListP = linkuService.getArticleListBySort(sort, searchOption, searchWord);

        // prepare popularList with student nickname
        List<Map<String, Object>> popularList = linkuService.getTop3PopularArticlesByLikes();

        model.addAttribute("dataList", dataList);
        // model.addAttribute("dataListP", dataListP);
        model.addAttribute("popularList", popularList);

        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);


        return "barrierfree/linku/admin/linkuMainBoardtManagement";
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


        return "barrierfree/linku/admin/linkuReadArticleManagement";
    }

    @RequestMapping("linkuNoticeRegistration")
    public String linkuNoticeRegistration(HttpSession session) {

        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        System.out.println("관리자 세션: " + administrationDto);

        return "barrierfree/linku/admin/linkuNoticeRegistration";
    }

    @RequestMapping("linkuNoticeRegistrationProcess")
    public String linkuNoticeRegistrationProcess(HttpSession session, LinkuNoticeDto noticeDto, @RequestParam(value = "uploadFile", required = false) MultipartFile uploadFile) {
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        // 세션 들어가는지 확인용
        System.out.println("관리자 세션: " + administrationDto);

        // 관리자 ID 세팅
        noticeDto.setAdminId(administrationDto.getId());

        // 파일 첨부 처리
        if (uploadFile != null && !uploadFile.isEmpty()) {
            Map<String, String> savedPaths = linkuService.saveImageWithThumbnail(uploadFile);
            // LinkuNoticeDto에 setFilePath 메서드가 있다고 가정
            noticeDto.setFilePath(savedPaths.get("original"));
        }

        linkuService.registerLinkuNotice(noticeDto);

        return "redirect:/admin/barrierFree";
    }

    @RequestMapping("linkuNoticeManagement")
    public String linkuNoticeManagement(HttpSession session, @RequestParam(name = "sort", defaultValue = "recent") String sort,
    @RequestParam(name = "page", defaultValue = "1") int page,
    @RequestParam(name = "pageSize", defaultValue = "10") int pageSize,
    Model model) {

        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            return "redirect:/portal/adminLoginPage";
        }
        // 세션 들어가는지 확인용
        System.out.println("관리자 세션: " + administrationDto);

        List<LinkuNoticeDto> allNotices;
        if ("oldest".equals(sort)) {
            allNotices = linkuService.findAllLinkuNoticesAsc();
        } else {
            allNotices = linkuService.getAllLinkuNotices();
        }

        int totalNotices = allNotices.size();
        int totalPages = (int) Math.ceil((double) totalNotices / pageSize);
        int fromIndex = (page - 1) * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, totalNotices);
        List<LinkuNoticeDto> noticeList;
        if (fromIndex >= 0 && fromIndex < totalNotices) {
            noticeList = allNotices.subList(fromIndex, toIndex);
        } else {
            noticeList = java.util.Collections.emptyList();
        }

        model.addAttribute("notice", noticeList);
        model.addAttribute("sort", sort);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPages);


        return "barrierfree/linku/admin/linkuNoticeManagement";
    }

    @RequestMapping("linkuReadNoticeManagement")
    public String linkuReadNoticeManagement(@RequestParam("id") int id, Model model) {

        linkuService.NoticeReadCount(id);
    
        LinkuNoticeDto notice = linkuService.getNoticeById(id);
        model.addAttribute("notice", notice);

        return "barrierfree/linku/admin/linkuReadNoticeManagement";
    }

    @RequestMapping("deleteNoticeProcessManagement")
    public String deleteNoticeProcessManagement(@RequestParam("id") int id) {
        
        linkuService.deleteNotice(id);

        return "redirect:/admin/barrierFree/linkuProgramRegistration";
    }

    @RequestMapping("linkuUpdateNoticeManagement")
    public String linkuUpdateNoticeManagement(@RequestParam("id") int id, Model model) {

        linkuService.NoticeReadCount(id);
    
        LinkuNoticeDto notice = linkuService.getNoticeById(id);
        model.addAttribute("notice", notice);

        return "barrierfree/linku/admin/linkuUpdateNoticeManagement";
    }

    @RequestMapping("updateNoticeProcessManagement")
    public String updateNoticeProcessManagement(LinkuNoticeDto linkuNoticeDto,
                                            @RequestParam(value = "uploadFile", required = false) MultipartFile uploadFile) {

    // 파일이 업로드된 경우만 새 이미지 저장 및 경로 업데이트
    if (uploadFile != null && !uploadFile.isEmpty()) {
        Map<String, String> savedPaths = linkuService.saveImageWithThumbnail(uploadFile);
        linkuNoticeDto.setFilePath(savedPaths.get("original"));
    }

    linkuService.updateNotice(linkuNoticeDto);

    return "redirect:/admin/barrierFree/linkuNoticeManagement";
}

    @RequestMapping("deleteArticleProcessManagement")
    public String deleteArticleProcessManagement(@RequestParam("id") int id) {

        linkuService.deleteArticle(id);

        return "barrierfree/linku/admin/linkuMainBoardtManagement";
    }

    @RequestMapping("deleteCommentProcessManagement")
    public String deleteCommentProcessManagement(@RequestParam("id") int id, 
    @RequestParam("articleId") int articleId) {

        linkuService.deleteComment(id);

        return "redirect:/admin/barrierFree/linkuReadArticleManagement?id=" + articleId;
    }

    

}
