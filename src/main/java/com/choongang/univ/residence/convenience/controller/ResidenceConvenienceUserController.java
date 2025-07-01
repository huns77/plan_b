package com.choongang.univ.residence.convenience.controller;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceArticleDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceReviewDto;
import com.choongang.univ.residence.convenience.service.ResidenceConvenienceFileService;
import com.choongang.univ.residence.convenience.service.ResidenceConvenienceService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("residence/convenience")
public class ResidenceConvenienceUserController {

    @Autowired
    private ResidenceConvenienceService service;
    @Autowired
    private ResidenceConvenienceFileService service2;

    @RequestMapping("residenceConvenienceUserPage1")
    public String residenceConvenienceUserPage1(Model model, HttpServletRequest request) {
        int cateId = 1;
        
        List<Map<String,Object>> lm = service.findAll();
        model.addAttribute("dataList", lm);
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/convenience/residenceConvenienceUserPage1";
    }

        @RequestMapping("residenceConvenienceUserPage2")
        public String residenceConvenienceUserPage2(
        @RequestParam(value = "cateId", defaultValue = "1") int cateId,
        Model model,
        HttpServletRequest request) {

            model.addAttribute("cateId", cateId);
            model.addAttribute("currentUri", request.getRequestURI());
            return "residence/convenience/residenceConvenienceUserPage2";
        }

    @RequestMapping("residenceConvenienceUserPage3")
        public String residenceConvenienceUserPage3(
       ) {

           
            return "residence/convenience/residenceConvenienceUserPage3";
        }

    @ResponseBody
    @RequestMapping("getByCategory")
    public List<Map<String, Object>> getConvenienceByCategory(@RequestParam("cateId") int cateId) {
        return service.getConvenienceListByCategory(cateId);
    }

    @RequestMapping("mapView")
    public String mapView(@RequestParam("cateId") int cateId, Model model) {
        model.addAttribute("cateId", cateId);
        return "residence/convenience/residenceConvenienceUserPage2";
    }

    @ResponseBody
    @RequestMapping("getDetail")
    public Map<String, Object> getDetail(@RequestParam("id") int id, HttpSession session) {
        Map<String, Object> data = service.getFacilityDetailById(id);
        boolean isLoggedIn = (StudentDto)session.getAttribute("studentLoginInfo") != null;
        data.put("avgRate", service.getAVG(id));
        data.put("isLoggedIn", isLoggedIn);
        data.put("reviews", service.getReviewListByConvenienceId(id));
        return data;
    }

    @PostMapping("writeReview")
    public String writeReview(
            @RequestParam("convenienceId") int convenienceId,
            @RequestParam("rate") int rate,
            @RequestParam("content") String content,
            @RequestParam(value = "reviewFiles", required = false) MultipartFile[] reviewFiles,
            HttpSession session) {
        StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

        // 1. 리뷰 저장
        int reviewId = service.writeReview(convenienceId, student.getId(), content, rate);

        // 2. 리뷰 이미지 저장
        if (reviewFiles != null) {
            for (MultipartFile file : reviewFiles) {
                if (!file.isEmpty()) {
                    service2.saveReviewImage(reviewId, file);
                }
            }
        }

        // 다시 상세페이지로 리디렉션
        return "redirect:/residence/convenience/residenceConvenienceUserPage2?cateId="
                + service.getCategoryIdByConvenienceId(convenienceId);
    }

    @RequestMapping("article/list")
public String showArticleList(
    @RequestParam(name = "page", defaultValue = "1") int page,
    @RequestParam(name = "size", defaultValue = "10") int size,
    @RequestParam(name = "type", required = false) String type,
    @RequestParam(name = "keyword", required = false) String keyword,
    Model model, HttpServletRequest request) {

    int offset = (page - 1) * size;
    List<ResidenceConvenienceArticleDto> articleList;
    int filteredCount;
    
    // ✅ 항상 전체 게시글 수는 먼저 가져오기
    int totalCount = service.getTotalArticleCount();

    // 검색 조건이 있을 경우
    if (type != null && keyword != null && !type.isBlank() && !keyword.isBlank()) {
        articleList = service.searchArticles(type, keyword, offset, size);
        filteredCount = service.countSearchArticles(type, keyword);
        model.addAttribute("type", type);
        model.addAttribute("keyword", keyword);
    } else {
        // 기본 전체 조회
        articleList = service.getArticlesByPage(offset, size);
        filteredCount = totalCount;
    }

    int totalPages = (int) Math.ceil((double) filteredCount / size);

    // 포맷팅 및 추가 정보 처리
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    for (ResidenceConvenienceArticleDto article : articleList) {
        Duration duration = Duration.between(article.getCreatedAt(), LocalDateTime.now());
        article.setNewArticle(duration.toHours() <= 24);
        article.setFormattedCreatedAt(article.getCreatedAt().format(formatter));
        article.setAdminName(service.getAdminNameById(article.getAdminId()));
        article.setReadCount(service.getReadCount(article.getId()));
    }

    model.addAttribute("articleList", articleList);
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", totalPages);
    model.addAttribute("totalCount", totalCount);       // ✅ 항상 전체 개수
    model.addAttribute("filteredCount", filteredCount); // 🔁 현재 조건에 맞는 결과 개수 (선택)
        model.addAttribute("currentUri", request.getRequestURI());

    return "residence/convenience/residenceConvenienceUserPage3";
}






    @GetMapping("article/detail")
    public String showArticleDetail(@RequestParam("id") int id,
                                    Model model,
                                    HttpServletRequest request,
                                    HttpSession session) {
        Map<String, Object> articleData = service.getArticleDetail(id); // Service에서 구현 필요
        model.addAttribute("article", articleData.get("article"));
        model.addAttribute("comments", articleData.get("comments"));
        service.increaseReadCount(id);
        model.addAttribute("currentUri", request.getRequestURI());
        return "residence/convenience/residenceConvenienceUserPage4";
    }

    @PostMapping("article/comment")
    public String writeComment(@RequestParam("artiId") int articleId,
                               @RequestParam("content") String content,
                               Model model,
                               HttpServletRequest request,
                               HttpSession session) {

    StudentDto student = (StudentDto) session.getAttribute("studentLoginInfo");

    if (student != null) {
        service.writeComment(articleId, student.getId(), content);
    }

        model.addAttribute("currentUri", request.getRequestURI());

    return "redirect:/residence/convenience/article/detail?id=" + articleId;
}

}
