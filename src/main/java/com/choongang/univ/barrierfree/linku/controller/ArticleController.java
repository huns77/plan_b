package com.choongang.univ.barrierfree.linku.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.linku.dto.LinkuArticleDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuCommentDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuFileArticleDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.portal.auth.service.MemberAuthService;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("barrierFree/linku")
public class ArticleController {

    @Autowired
    private LinkuServiceImpl linkuService;

    @Autowired
    private MemberAuthService memberAuthService;

    @RequestMapping("linkuMainBoardPage")
    public String linkuMainBoardPage(HttpSession session, Model model, 
        @RequestParam(value = "sort", required = false) String sort,
        @RequestParam(value = "page", required = false, defaultValue = "1") int page, 
        @RequestParam(value="searchOption", required=false) String searchOption,
        @RequestParam(value="searchWord", required=false) String searchWord) {
            

            BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto) session
            .getAttribute("bfRegisterDisabilityStudentDto");

            if (studentDto == null) {
                System.out.println("bfRegisterDisabilityStudentDto: " + studentDto);
                return "redirect:/portal/studentLoginPage";
            }
            System.out.println("bfRegisterDisabilityStudentDto: " + studentDto);

        int pageSize = 10; // 한 페이지에 보여줄 일반 게시글 수
        int totalCount = linkuService.getTotalArticleCount(searchOption, searchWord);       

        int totalPage = (int) Math.ceil((double) totalCount / pageSize);


        List<Map<String, Object>> dataList = linkuService.getArticleListByPaging(page, pageSize, sort, searchOption, searchWord);

        // 페이징
        // List<Map<String, Object>> dataListP = linkuService.getArticleListBySort(sort, searchOption, searchWord);

        // prepare popularList with category name and student nickname
        List<Map<String, Object>> popularList = linkuService.getTop3PopularArticlesByLikes();

        model.addAttribute("dataList", dataList);
        // model.addAttribute("dataListP", dataListP);
        model.addAttribute("popularList", popularList);
        model.addAttribute("sort", sort);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);


        return "barrierfree/linku/linkuMainBoardPage";
    }

    @RequestMapping("linkuReadArticlePage")
    public String linkuReadArticlePage(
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

        return "barrierfree/linku/linkuReadArticlePage";
    }

    @RequestMapping("linkuFreeBoardPage")
    public String linkuFreeBoardPage() {

        return "barrierfree/linku/linkuFreeBoardPage";
    }

    @RequestMapping("linkuInformationBoardPage")
    public String linkuInformationBoardPage() {

        return "barrierfree/linku/linkuInformationBoardPage";
    }

    @RequestMapping("deleteArticleProcess")
    public String deleteArticleProcess(@RequestParam("id") int id) {

        linkuService.deleteArticle(id);

        return "redirect:/barrierFree/linku/linkuMainBoardPage";
    }

    @RequestMapping("linkuUpdateArticlePage")
    public String linkuUpdateArticlePage(Model model, @RequestParam("id") int id) {

        Map<String, Object> articleData = linkuService.getArticle(id);
        model.addAttribute("articleData", articleData);

        return "barrierfree/linku/linkuUpdateArticlePage";
    }

    @RequestMapping("updateArticleProcess")
    public String updateArticleProcess(
        @ModelAttribute LinkuArticleDto params,
        @RequestParam(value = "files", required = false) List<MultipartFile> files) {

        linkuService.updateArticle(params);

        if (files != null && !files.isEmpty()) {
            // 기존 파일 삭제 (선택적으로 처리)
            linkuService.deleteFilesByArticleId(params.getId());

            for (MultipartFile file : files) {
                Map<String, String> paths = linkuService.saveImageWithThumbnail(file);
                LinkuFileArticleDto fileDto = new LinkuFileArticleDto();
                fileDto.setArticleId(params.getId());
                fileDto.setLinkuImages(paths.get("original"));
                linkuService.saveLinkuFileArticle(fileDto);
            }
        }
        return "redirect:/barrierFree/linku/linkuReadArticlePage?id=" + params.getId();
    }

    @RequestMapping("linkuArticleLikeProcess")
    public String linkuArticleLikeProcess(
        @RequestParam("linkuStudentId") int linkuStudentId, 
        @RequestParam("articleId") int articleId) {

        // linkuService.getInsertArticleLike(linkuStudentId, articleId);

        boolean success = linkuService.insertArticleLikeIfNotExists(linkuStudentId, articleId);

        return "redirect:/barrierFree/linku/linkuReadArticlePage?id=" + articleId;
    }

    @RequestMapping("writeArticleComment")
    public String writeArticleComment(HttpSession session,
        @ModelAttribute LinkuCommentDto params,
        @RequestParam("articleId") int articleId) {

        LinkuStudentDto linkuStudentInfo = (LinkuStudentDto) session.getAttribute("linkuStudentInfo");
        if (linkuStudentInfo == null) {
            System.out.println("linkuStudentInfo 세션 없음");
            return "redirect:/barrierFree/linku/linkuMainBoardPage";
        }

        // dsStudentId 추가 세팅
        params.setDsStudentId(linkuStudentInfo.getDsStudentId());
        params.setLinkuStudentId(linkuStudentInfo.getId());
        params.setArticleId(articleId);

        linkuService.writeComment(params);

        return "redirect:/barrierFree/linku/linkuReadArticlePage?id=" + articleId;
    }

    @RequestMapping("deleteCommentProcess")
    public String deleteCommentProcess(HttpSession session, @ModelAttribute LinkuCommentDto params,
        @RequestParam("articleId") int articleId,
        @RequestParam("id") int id) {
        
        LinkuStudentDto linkuStudentInfo = (LinkuStudentDto)session.getAttribute("linkuStudentInfo");
        if (linkuStudentInfo == null) {
            System.out.println("linkuStudentInfo 세션 없음");
            return "redirect:/barrierFree/linku/linkuReadArticlePage?id=" + articleId;
        } 

        LinkuCommentDto deleteComment = linkuService.getCommentById(params.getId());
        Map<String, Object> articleData = linkuService.getArticle(articleId);
        LinkuArticleDto article = (LinkuArticleDto) articleData.get("linkuArticleDto");

        if (deleteComment != null &&
            (deleteComment.getDsStudentId() == linkuStudentInfo.getDsStudentId() ||
             article.getLinkuStudentId() == linkuStudentInfo.getDsStudentId())) {
            linkuService.deleteComment(id);
            return "redirect:/barrierFree/linku/linkuReadArticlePage?id=" + articleId;
        } else {
            System.out.println("본인이 작성한 댓글이거나, 본인이 작성한 게시글의 댓글만 삭제 가능합니다.");
            return "redirect:/barrierFree/linku/linkuReadArticlePage?id=" + articleId + "&deleteAlert=true";
        }
    }

    @RequestMapping("updateCommentProcess")
    public String updateCommentProcess(HttpSession session, @ModelAttribute LinkuCommentDto params, @RequestParam("articleId") int articleId) {
        LinkuStudentDto linkuStudentInfo = (LinkuStudentDto) session.getAttribute("linkuStudentInfo");
        if (linkuStudentInfo == null) {
            System.out.println("linkuStudentInfo 세션 없음");
            return "redirect:/barrierFree/linku/linkuReadArticlePage?id=" + articleId;
        }

        LinkuCommentDto existingComment = linkuService.getCommentById(params.getId());
        if (existingComment != null && existingComment.getDsStudentId() == linkuStudentInfo.getDsStudentId()) {
            linkuService.updateComment(params);
        } else {
            System.out.println("본인이 작성한 댓글만 수정 가능합니다.");
        }

        return "redirect:/barrierFree/linku/linkuReadArticlePage?id=" + articleId;
    }

    @RequestMapping("categoryPage")
    public String categoryPage(
        @RequestParam("categoryId") int categoryId,
        @RequestParam(value = "sort", required = false) String sort,
        @RequestParam(value = "page", required = false, defaultValue = "1") int page,
        Model model) {

        int pageSize = 10;

        // 1) 카테고리별 총 게시글 수
        int totalCount = linkuService.getTotalArticleCountByCategory(categoryId);
        int totalPage = (int) Math.ceil((double) totalCount / pageSize);

        // 2) 카테고리별 게시글 목록 (페이징+정렬)
        List<Map<String, Object>> articles = linkuService.getArticlesByCategoryPaging(categoryId, page, pageSize, sort);

        // 3) 카테고리별 인기글 Top3
        List<Map<String, Object>> popularList = linkuService.getTop3PopularArticlesByCategory(categoryId);

        model.addAttribute("dataList", articles);         // 일반 게시글
        model.addAttribute("popularList", popularList);   // 인기글
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPage);
        model.addAttribute("categoryId", categoryId);     // 정렬 링크에 categoryId 유지
        model.addAttribute("sort", sort);

        return "barrierfree/linku/categoryPage";
    }

    @RequestMapping("linkuIntroPage")
    public String linkuIntroPage() {

        return "barrierfree/linku/linkuIntroPage";
    }

    

}
