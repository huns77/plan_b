package com.choongang.univ.job.idea.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.job.idea.dto.CategoryItemDto;
import com.choongang.univ.job.idea.dto.IdeaDto;
import com.choongang.univ.job.idea.service.CategoryServiceImpl;
import com.choongang.univ.job.idea.service.IdeaServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("job/idea")
@Controller
public class IdeaItemController {

    @Autowired 
    private IdeaServiceImpl ideaService;
    @Autowired 
    private CategoryServiceImpl categoryService;
    
    @RequestMapping("ideaMainPage")
    public String ideaMainPage() {
        return "job/idea/ideaMainPage";
    }
    // 1. 아이디어 등록 폼 이동
    @RequestMapping("itemInsertPage")
    public String itemInsertPage(HttpSession session, Model model) {
        

        List<CategoryItemDto> categoryItemDtoList = categoryService.categoryItemDtosList();
        System.out.println(categoryItemDtoList);
        model.addAttribute("categoryItemDtoList", categoryItemDtoList);
        
        return "job/idea/ideaInsertPage"; // templates/job/idea/itemInsertPage.html
    }
    // 2. 아이디어 등록 처리
    @RequestMapping("ideaInsertProcess")
        public String ideaInsertProcess(HttpSession session, @ModelAttribute("ideaDto") IdeaDto ideaDto,
        Model model) {
        // 1. 세션에서 로그인한 사용자 정보 꺼내기
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (studentDto == null) {
            // 로그인 정보가 없으면 로그인 페이지로 리다이렉트
            return "redirect:/login";
        }
        // 아이디어 작성자 ID 설정 (중앙정보에서 가져온 학생 PK)
        ideaDto.setStudentId(studentDto.getId());
        ideaService.insertIdea(ideaDto);
    
        return "redirect:/job/idea/ideaMainPage";
    }

    // 4. 아이디어 상세페이지 보기
    @RequestMapping("ideaDetailPage")
    public String ideaDetailPage(Model model,@RequestParam("ideaId") int ideaId) {
        // 1) 해당 ID의 아이디어 하나 가져오기 (Service 호출)
        IdeaDto idea = ideaService.selectIdeaById(ideaId); // 특정 아이디어 조회
        // 2) 모델에 담아서 View로 넘기
        model.addAttribute("idea", idea);
        return "job/idea/ideaDetailPage"; // templates/job/idea/ideaDetailPage.html
    }
    
    @RequestMapping("ideaListPage")
    public String ideaListPage(Model model) {
        List<IdeaDto> ideaList = ideaService.selectIdeaList(); // 아이디어 목록 조회
        List<CategoryItemDto> categoryItemDto = categoryService.categoryItemDtosList(); // 아이디어 목록 조회
        System.out.println(categoryItemDto);
        model.addAttribute("ideaList", ideaList); // 모델에 아이디어 목록 추가
        return "job/idea/ideaListPage"; // templates/job/idea/ideaListPage.html
    }

    

    
}
