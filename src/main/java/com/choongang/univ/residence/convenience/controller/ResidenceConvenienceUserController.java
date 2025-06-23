package com.choongang.univ.residence.convenience.controller;

import java.util.List;
import java.util.Map;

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
    public String residenceConvenienceUserPage1(Model model) {
        //List<Map<String,Object>> listMap = 
        List<Map<String,Object>> lm = service.findAll();
        model.addAttribute("dataList", lm);
        return "residence/convenience/residenceConvenienceUserPage1";
    }

        @RequestMapping("residenceConvenienceUserPage2")
        public String residenceConvenienceUserPage2(
        @RequestParam(value = "cateId", defaultValue = "1") int cateId,
        Model model) {

            model.addAttribute("cateId", cateId);
            return "residence/convenience/residenceConvenienceUserPage2";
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


}
