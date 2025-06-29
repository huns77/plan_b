package com.choongang.univ.barrierfree.linku.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.linku.dto.LinkuArticleDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuFileArticleDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("barrierFree/linku/")
public class WriteArticleController {
    
    @Autowired
    private LinkuServiceImpl linkuService;

    @RequestMapping("linkuWriteArticlePage")
    public String linkuWriteArticlePage(HttpSession session, Model model) {

        BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto) session
            .getAttribute("bfRegisterDisabilityStudentDto");

            if (studentDto == null) {
                System.out.println("bfRegisterDisabilityStudentDto: " + studentDto);
                return "redirect:/barrierFree";
            }
        
        model.addAttribute("categoryList", linkuService.getAllCategories());

        return "barrierFree/linku/linkuWriteArticlePage";
    }


    @RequestMapping("writeArticleProcess")
    public String writeArticleProcess(HttpSession session, 
        @ModelAttribute LinkuArticleDto params, 
        @RequestParam(value = "uploadFiles", required = false) MultipartFile uploadFile) {

        // 로그인한 사용자 가져오기
        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");

        // 글 작성자 ID 설정
        params.setLinkuStudentId(sessionStudentDto.getId());

        // 게시글 저장
        linkuService.writeArticle(params);

        // 파일 업로드 처리
        if (uploadFile != null && !uploadFile.isEmpty()) {
            java.util.Map<String, String> resultMap = linkuService.saveImageWithThumbnail(uploadFile);

            String originalLink = resultMap.get("original");
            String thumbLink = resultMap.get("thumb");

            // 파일 정보 객체 생성
            LinkuFileArticleDto fileArticleDto = new LinkuFileArticleDto();
            fileArticleDto.setArticleId(params.getId()); // FK로 연결
            fileArticleDto.setLinkuImages(originalLink); // 원본 이미지 경로 저장
            // 썸네일은 필요하다면 컬럼 추가 후 처리

            // DB에 파일 정보 저장
            linkuService.saveLinkuFileArticle(fileArticleDto);
        }

        return "redirect:/barrierFree/linku/linkuMainBoardPage";
    }

}
