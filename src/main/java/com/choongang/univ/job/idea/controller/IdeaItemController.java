package com.choongang.univ.job.idea.controller;

import java.io.File;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.job.idea.dto.CategoryItemDto;
import com.choongang.univ.job.idea.dto.IdeaCommentDto;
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
        @RequestParam("mainImageFile") MultipartFile file,Model model) {
        // 1. 세션에서 로그인한 사용자 정보 꺼내기
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        if (studentDto == null) {
            // 로그인 정보가 없으면 로그인 페이지로 리다이렉트
            return "redirect:/login";
        }
        // 1. 파일이름 추출
        String fileName = file.getOriginalFilename();
        // 2. 저장경로 설정
        String savePath = "src/main/resources/static/uploads/" + fileName;
        // 3. 실제로 파일 저장
        try {
            file.transferTo(new File(savePath)); // 실제 파일 저장 시도
            ideaDto.setMainImageUrl("/upload/" + fileName); // DB에는 저장된 이미지 경로만 입력
        } catch (Exception e) {
            e.printStackTrace(); // 에러가 발생했을 때 콘솔에 메시지 출력
            model.addAttribute("errorMessage", "파일 업로드 중 오류가 발생했습니다.");
        }// TODO: handle exception
            
        // 아이디어 작성자 ID 설정 (중앙정보에서 가져온 학생 PK)
        ideaDto.setStudentId(studentDto.getId());
        ideaService.insertIdea(ideaDto);
    
        return "redirect:/job/idea/ideaMainPage";
    }


    // 4. 아이디어 상세페이지 보기
    @RequestMapping("ideaDetailPage")
    public String ideaDetailPage(HttpSession session, Model model,@RequestParam("ideaId") int ideaId) {
        // 1) 해당 ID의 아이디어 하나 가져오기 (Service 호출)
        IdeaDto idea = ideaService.selectIdeaById(ideaId); // 특정 아이디어 조회
        // 3) 댓글목록 추가 
        List<IdeaCommentDto> commentList = ideaService.selectCommentListByIdeaId(ideaId);
        // 4) 세션에서 사용자 정보 꺼내야해 댓글 하는중이야
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        model.addAttribute("sessionUser", studentDto);
        // 2) 모델에 담아서 View로 넘기
        model.addAttribute("idea", idea);
        model.addAttribute("commentList", commentList);
        return "job/idea/ideaDetailPage"; // templates/job/idea/ideaDetailPage.html
    }
    
    @RequestMapping("ideaListPage")
    public String ideaListPage(Model model) {
        List<IdeaDto> ideaList = ideaService.selectIdeaList(); // 아이디어 목록 조회
        List<CategoryItemDto> categoryItemDto = categoryService.categoryItemDtosList(); // 아이디어 목록 조회
        System.out.println(categoryItemDto);
        model.addAttribute("ideaList", ideaList); // 모델에 아이디어 목록 추가
        model.addAttribute("categoryItemDto", categoryItemDto);
        return "job/idea/ideaListPage"; // templates/job/idea/ideaListPage.html
    }

    @RequestMapping("insertComment")
    public String ideaComment(HttpSession session,@ModelAttribute IdeaCommentDto ideaCommentDto) {
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/job/idea/ideaDetailPage?ideaId=" + ideaCommentDto.getIdeaId(); // 로그인페이지로 설정하기 아직 안함
        }
        ideaCommentDto.setStudentId(studentDto.getId()); // 커멘트dto에 학생정보 담음
        ideaService.insertIdeaComment(ideaCommentDto);
        return "redirect:/job/idea/ideaDetailPage?ideaId=" + ideaCommentDto.getIdeaId();
    }

    @RequestMapping("updateComment")
    public String updateComment(HttpSession session,@ModelAttribute IdeaCommentDto ideaCommentDto) {
        // 1. 세션에서 로그인한 사용자 정보 꺼내기
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        // 2. 로그인 정보 없으면 로그인 페이지로 리다이렉트
        if(studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/job/idea/ideaDetailPage?ideaId=" + ideaCommentDto.getIdeaId();
        }
        // 3. 서비스에 수정 요청 (commentId + content 들어 있는 ideaCommentDto 넘김)
        ideaService.updateIdeaComment(ideaCommentDto, studentDto.getId());
        // 4. 다시 해당 아이디어 상세페이지로 리다이렉트
        return "redirect:/job/idea/ideaDetailPage?ideaId=" + ideaCommentDto.getIdeaId();
    }

    @RequestMapping("deleteComment")
    public String deleteComment(HttpSession session,@ModelAttribute IdeaCommentDto ideaCommentDto) {
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/job/idea/ideaDetailPage?ideaId=" + ideaCommentDto.getIdeaId();
        }
        ideaService.deleteIdeaComment(ideaCommentDto, studentDto.getId());
        return "redirect:/job/idea/ideaDetailPage?ideaId=" + ideaCommentDto.getIdeaId();

    }
}
