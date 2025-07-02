package com.choongang.univ.job.idea.controller;

import java.io.File;
import java.util.List;
import java.util.UUID;

import org.checkerframework.common.util.report.qual.ReportUnqualified;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.job.idea.dto.AdminNoticeDto;
import com.choongang.univ.job.idea.dto.CategoryItemDto;
import com.choongang.univ.job.idea.dto.IdeaCommentDto;
import com.choongang.univ.job.idea.dto.IdeaDto;
import com.choongang.univ.job.idea.dto.IdeaParticipationDto;
import com.choongang.univ.job.idea.dto.LikeDto;
import com.choongang.univ.job.idea.dto.MyIdeaDto;
import com.choongang.univ.job.idea.dto.MyIdeaSummaryDto;
import com.choongang.univ.job.idea.dto.MyParticipationIdeaDto;
import com.choongang.univ.job.idea.service.AdminNoticeServiceImpl;
import com.choongang.univ.job.idea.service.CategoryServiceImpl;
import com.choongang.univ.job.idea.service.IdeaServiceImpl;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@RequestMapping("job/idea")
@Controller
public class IdeaItemController {
    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    @Autowired 
    private IdeaServiceImpl ideaService;
    @Autowired 
    private CategoryServiceImpl categoryService;
    @Autowired
    private AdminNoticeServiceImpl adminNoticeService;
   


    

    
    @RequestMapping("ideaMainPage")
    public String ideaMainPage(Model model) {
        //진행중 아이디어 출력하기
        List<IdeaDto> activeIdeaDtos = ideaService.selectActiveIdeas();
        model.addAttribute("activeIdeaList", activeIdeaDtos);
        // 인기 출력하기
        List<IdeaDto> popularIdeaList = ideaService.selectPopularIdeas();
        model.addAttribute("popularIdeaList", popularIdeaList);
        // 예정 출력하기
        List<IdeaDto> upcommingIdeas = ideaService.selectUpcomingIdeas();
        model.addAttribute("upcommingIdeas", upcommingIdeas);

        model.addAttribute("currentMenu", "ideaMainPage");
        // 📌 카테고리 리스트 불러오기
        List<CategoryItemDto> categoryList = categoryService.categoryItems();
        model.addAttribute("categoryList", categoryList);
        
        
        List<AdminNoticeDto> noticeList = adminNoticeService.selectLatestNoticeList();
        model.addAttribute("noticeList", noticeList);


        return "job/idea/ideaMainPage";
    }


    @RequestMapping("ideaInsertPage")
        public String insertIdea(HttpSession session,Model model) {
        // 1. 세션에서 로그인된 학생 정보 가져오기
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        // 2. 로그인 안 되어 있으면 메인 페이지로 리다이렉트
        if (studentDto == null) {
            return "redirect:/"; // 로그인 페이지
        }
        // 3. 카테고리 목록 조회해~서 model에 담기
        List<CategoryItemDto> categoryItemDtoList = categoryService.categoryItems();
        model.addAttribute("categoryItemDtoList", categoryItemDtoList);
        model.addAttribute("currentMenu", "ideaMainPage");
        // 4. 아이디어 등록 페이지로 이동
        return "job/idea/ideaInsertPage";
            }
        

        @RequestMapping("ideaInsertProccess")
        public String ideaInsertProcess(HttpSession session,
                                        @ModelAttribute("ideaDto") IdeaDto ideaDto,
                                        @RequestParam("mainImageFile") MultipartFile file,
                                        Model model) {
            // 1. 세션에서 로그인한 사용자 정보 꺼내기
            StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
            if (studentDto == null) {
                return "redirect:/login";
            }

            // 2. 파일 이름 추출 + 중복 방지 처리 (UUID)
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

            // 3. 저장 경로 설정 (ValueConfig에서 주입된 fileRootPath 사용)
            String savePath = fileRootPath + "student/" + fileName;

            // 4. 파일 저장
            try {
                file.transferTo(new File(savePath));
                // DB에 저장할 경로는 웹 브라우저용 경로
                ideaDto.setMainImageUrl("/uploadFiles/student/" + fileName);
            } catch (Exception e) {
                e.printStackTrace();
                model.addAttribute("errorMessage", "파일 업로드 중 오류가 발생했습니다.");
                return "job/idea/itemInsertPage"; // 실패 시 등록 페이지로 다시
            }

            // 5. 아이디어 작성자 ID 설정
            ideaDto.setStudentId(studentDto.getId());

            // 6. 서비스 호출 → DB 저장
            ideaService.insertIdea(ideaDto);

            // 7. 등록 완료 후 메인으로 이동
            return "redirect:/job/idea/ideaMainPage";
        }
    @RequestMapping("ideaListPage")
    public String ideaListPage(Model model) {
        List<IdeaDto> ideaList = ideaService.selectIdeaList();
        model.addAttribute("ideaList", ideaList);
        model.addAttribute("currentMenu", "ideaMainPage");
        return "job/idea/ideaListPage";
    }
    // 4. 아이디어 상세페이지 보기
    @RequestMapping("ideaDetailPage")
    public String ideaDetailPage(HttpSession session, Model model,@RequestParam("ideaId") int ideaId) {
    // 1) 아이디어 상세 정보 조회 + 조회수 증가
    IdeaDto idea = ideaService.selectIdeaById(ideaId);

    // 2) 댓글 목록 조회
    List<IdeaCommentDto> commentList = ideaService.selectCommentListByIdeaId(ideaId);

    // 3) 세션에서 로그인한 학생 정보 가져오기
    StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
    System.out.println(studentDto);
    System.out.println(ideaId);
    // 4) 좋아요 수 조회 (총 몇 명이 눌렀는지)
    int likeCount = ideaService.getIdeaLikeCount(ideaId);
    model.addAttribute("likeCount", likeCount); // ❤️ 좋아요 수 전달
    model.addAttribute("currentMenu", "ideaMainPage");

    // 5) 로그인한 사용자가 이 아이디어에 좋아요 눌렀는지 확인
    boolean liked = false;
    if (studentDto != null) {
        LikeDto likeDto = new LikeDto();
        likeDto.setIdeaId(ideaId);

        // ❗오류 수정: studentId를 likeCount로 잘못 넣었음
        likeDto.setStudentId(studentDto.getId()); // ✅ 로그인 사용자 ID 넣기

        liked = ideaService.isIdeaLikedByUser(likeDto);
    }
    boolean hasJoined = false;
    if(studentDto != null) {
        hasJoined = ideaService.hasParticipatedIdea(ideaId, studentDto.getId());
    }
    model.addAttribute("hasJoined", hasJoined);
    model.addAttribute("liked", liked); // ❤️ 눌렀는지 여부 전달

    // 6) 뷰에 필요한 데이터 모두 전달
    model.addAttribute("idea", idea);                // 아이디어 정보
    model.addAttribute("commentList", commentList);  // 댓글 목록
    model.addAttribute("sessionUser", studentDto);   // 현재 로그인 사용자
    model.addAttribute("currentMenu", "ideaMainPage");

    return "job/idea/ideaDetailPage";
}
    



    @RequestMapping("insertComment")
    public String ideaComment(HttpSession session,@ModelAttribute IdeaCommentDto ideaCommentDto) {
        StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
        if(studentDto == null) {
            return "redirect:/portal/studentLoginPage?redirectUrl=/job/idea/ideaInsertPage?ideaId=" + ideaCommentDto.getIdeaId(); // 로그인페이지로 설정하기 아직 안함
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

    @RequestMapping("likeIdea") // ✅ 좋아요 버튼 누르면 이 메서드 실행됨
    public String likeIdea(HttpSession session,@ModelAttribute LikeDto likeDto) {
        // ✅ 로그인한 학생 정보 세션에서 가져오기
        StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        // ✅ 로그인 안 되어 있으면 로그인 페이지로 리다이렉트
        if (studentDto == null) {
        return "redirect:/portal/studentLoginPage?redirectUrl=/job/idea/ideaDetailPage?ideaId=" + likeDto.getIdeaId();
    }
        // ✅ DTO에 현재 로그인한 학생의 ID 넣어줌 (누가 눌렀는지 기록)
        likeDto.setStudentId(studentDto.getId());
        // ✅ 좋아요 토글 처리 (이미 눌렀으면 삭제, 안 눌렀으면 추가)
        ideaService.toggleIdeaLike(likeDto);
        // ✅ 다시 상세페이지로 돌아가기 (좋아요 수 갱신 확인용)
        return "redirect:/job/idea/ideaDetailPage?ideaId=" + likeDto.getIdeaId();
    }
    
    @RequestMapping("participation")
    public String participation(HttpSession session, @ModelAttribute IdeaParticipationDto participationDto) {
    StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");

    // 로그인 안 되어 있으면 로그인 페이지로 리다이렉트
    if (studentDto == null) {
        return "redirect:/portal/studentLoginPage?redirectUrl=/job/idea/ideaDetailPage?ideaId=" + participationDto.getIdeaId();
    }

    // 로그인한 학생 ID 설정
    participationDto.setStudentId(studentDto.getId());

    // 참여 토글 처리 (이미 참여했으면 삭제, 아니면 추가)
    ideaService.applyIdeaParticipation(participationDto);

    // 다시 상세페이지로 리다이렉트
    return "redirect:/job/idea/ideaDetailPage?ideaId=" + participationDto.getIdeaId();
}
    
    @RequestMapping("popularListPage")
    public String selectPopularIdeas(Model model) {
        List<IdeaDto> popularIdeas = ideaService.selectPopularIdeas();
        model.addAttribute("popularIdeas", popularIdeas);
        return "job/idea/popularListPage";
    }
    @RequestMapping("upcomingListPage")
    public String selectUpcomingIdeas(Model model) {
        List<IdeaDto> upcomingIdeas = ideaService.selectUpcomingIdeas();
        model.addAttribute("upcomingIdeas", upcomingIdeas);
        return "job/idea/upcomingListPage";
    }

    @RequestMapping("myIdeaListPage")
    public String selectMyIdeas(HttpSession session,Model model) {
        StudentDto loginInfo = (StudentDto) session.getAttribute("studentLoginInfo");
        if(loginInfo == null) {
            return "redirect:/loginPage";
        }
        // 로그인한 학생의 ID를 변수에 저장
        int studentId =  loginInfo.getId();
        // 승인된 아이디어
        List<MyIdeaDto> myIdeas = ideaService.selectMyIdeas(studentId);
        MyIdeaSummaryDto summary = ideaService.selectMySummary(studentId);

        List<MyParticipationIdeaDto> myParticipationIdeas = ideaService.selectMyParticipatedIdeas(studentId);
        model.addAttribute("myIdeas", myIdeas);
        model.addAttribute("summary", summary);
        model.addAttribute("myParticipationIdeas", myParticipationIdeas);
        return "job/idea/myIdeaListPage";

    }

    @RequestMapping("noticeList")
    public String studentNoticeList(Model model){
        List<AdminNoticeDto> noticeList = ideaService.selectStudentNoticeList();
        model.addAttribute("noticeList", noticeList);
        return "job/idea/studentNoticeListPage";
    }
    @RequestMapping("noticeDetail")
    public String studentNoticeDetail(@RequestParam("noticeId")int noticeId,Model model) {
        AdminNoticeDto notice = ideaService.selectStudentNoticeDetail(noticeId);
        model.addAttribute("notice", notice);
        return "job/idea/studentNoticeDetailPage"; 
    }

}











//     @RequestMapping("ideaMainPage")
//     public String ideaMainPage(Model model) {
//          // 🔥 인기 아이디어 TOP3 (좋아요 수 기준)
//     List<IdeaDto> popularIdeaList = ideaService.selectPopularIdeaTop3();
//     model.addAttribute("popularIdeaList", popularIdeaList);

//     // ⏳ 오픈예정 (오늘 이후 시작하는 아이디어)
//     List<IdeaDto> upcomingIdeaList = ideaService.selectUpcomingIdeas();
//     model.addAttribute("upcomingIdeaList", upcomingIdeaList);

//     // 🚀 진행중 아이디어 (오늘 기준 시작 ~ 마감 사이)
//     List<IdeaDto> activeIdeaList = ideaService.selectActiveIdeas();
//     model.addAttribute("activeIdeaList", activeIdeaList);

//     // 📢 공지사항 리스트 (상위 3개)
//     List<AdminNoticeDto> noticeList = ideaServic민e.selectRecentNoticeList();  // 또는 adminNoticeService.selectRecent()
//     model.addAttribute("noticeList", noticeList);

//         return "job/idea/ideaMainPage";
//     }
//     // 1. 아이디어 등록 폼 이동
//     @RequestMapping("itemInsertPage")
//     public String itemInsertPage(HttpSession session, Model model) {
        

//         List<CategoryItemDto> categoryItemDtoList = categoryService.categoryItemDtosList();
//         System.out.println(categoryItemDtoList);
//         model.addAttribute("categoryItemDtoList", categoryItemDtoList);
        
//         return "job/idea/ideaInsertPage"; // templates/job/idea/itemInsertPage.html
//     }
//     // 2. 아이디어 등록 처리
//     @RequestMapping("ideaInsertProcess")
//         public String ideaInsertProcess(HttpSession session, @ModelAttribute("ideaDto") IdeaDto ideaDto,
//         @RequestParam("mainImageFile") MultipartFile file,Model model) {
//         // 1. 세션에서 로그인한 사용자 정보 꺼내기
//         StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
//         if (studentDto == null) {
//             // 로그인 정보가 없으면 로그인 페이지로 리다이렉트
//             return "redirect:/login";
//         }
//         // 1. 파일이름 추출
//         String fileName = file.getOriginalFilename();
//         // 2. 저장경로 설정
//         String savePath = "src/main/resources/static/uploads/" + fileName;
//         // 3. 실제로 파일 저장
//         try {
//             file.transferTo(new File(savePath)); // 실제 파일 저장 시도
//             ideaDto.setMainImageUrl("/upload/" + fileName); // DB에는 저장된 이미지 경로만 입력
//         } catch (Exception e) {
//             e.printStackTrace(); // 에러가 발생했을 때 콘솔에 메시지 출력
//             model.addAttribute("errorMessage", "파일 업로드 중 오류가 발생했습니다.");
//         }// TODO: handle exception
            
//         // 아이디어 작성자 ID 설정 (중앙정보에서 가져온 학생 PK)
//         ideaDto.setStudentId(studentDto.getId());
//         ideaService.insertIdea(ideaDto);
    
//         return "redirect:/job/idea/ideaMainPage";
//     }


//     // 4. 아이디어 상세페이지 보기
//     @RequestMapping("ideaDetailPage")
//     public String ideaDetailPage(HttpSession session, Model model,@RequestParam("ideaId") int ideaId) {
//         // 1) 아이디어 조회 + 조회수 증가
//         IdeaDto idea = ideaService.selectIdeaById(ideaId);

//         // 2) 댓글 목록 조회
//         List<IdeaCommentDto> commentList = ideaService.selectCommentListByIdeaId(ideaId);

//         // 3) 세션에서 로그인 사용자 가져오기
//         StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
//         int studentId = studentDto.getId(); // ❤️ 좋아요 위해 ID 필요

//         // ✅ 좋아요 관련 정보 추가
//         int likeCount = ideaService.countIdeaLike(ideaId);             // 총 좋아요 수
//         boolean liked = ideaService.hasUserLiked(ideaId, studentId);   // 내가 눌렀는지

//         // 4) View에 데이터 전달
//         model.addAttribute("idea", idea);
//         model.addAttribute("commentList", commentList);
//         model.addAttribute("sessionUser", studentDto);

//         // ✅ 좋아요 관련 데이터 전달
//         model.addAttribute("likeCount", likeCount);
//         model.addAttribute("liked", liked);

//         return "job/idea/ideaDetailPage";
//     }
    
//     @RequestMapping("ideaListPage")
//     public String ideaListPage(Model model) {
//         List<IdeaDto> ideaList = ideaService.selectIdeaList(); // 아이디어 목록 조회
//         List<CategoryItemDto> categoryItemDto = categoryService.categoryItemDtosList(); // 아이디어 목록 조회
//         System.out.println(categoryItemDto);
//         model.addAttribute("ideaList", ideaList); // 모델에 아이디어 목록 추가
//         model.addAttribute("categoryItemDto", categoryItemDto);
//         return "job/idea/ideaListPage"; // templates/job/idea/ideaListPage.html
//     }

//     @RequestMapping("insertComment")
//     public String ideaComment(HttpSession session,@ModelAttribute IdeaCommentDto ideaCommentDto) {
//         StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
//         if(studentDto == null) {
//             return "redirect:/portal/studentLoginPage?redirectUrl=/job/idea/ideaDetailPage?ideaId=" + ideaCommentDto.getIdeaId(); // 로그인페이지로 설정하기 아직 안함
//         }
//         ideaCommentDto.setStudentId(studentDto.getId()); // 커멘트dto에 학생정보 담음
//         ideaService.insertIdeaComment(ideaCommentDto);
//         return "redirect:/job/idea/ideaDetailPage?ideaId=" + ideaCommentDto.getIdeaId();
//     }



//     @PostMapping("/registerIdea")
//     public String registerIdea(@ModelAttribute IdeaDto ideaDto,
//                            @RequestParam("image") MultipartFile image,
//                            HttpSession session) {

//     try {
//         StudentDto loginInfo = (StudentDto) session.getAttribute("studentLoginInfo");

//         if (!image.isEmpty()) {
//             byte[] buffer = image.getBytes();
//             String savedPath = ideaService.saveIdeaImage(buffer, image.getOriginalFilename(), String.valueOf(loginInfo.getId()));

//             ideaDto.setMainImageUrl(savedPath); // DTO에 저장 경로 넣기
//         }

//         ideaDto.setStudentId(loginInfo.getId());
//         ideaService.insertIdea(ideaDto); // insert 처리

//     } catch (Exception e) {
//         e.printStackTrace();
//         return "redirect:/error";
//     }

//     return "redirect:/job/idea/ideaListPage";
// }

//     @RequestMapping("likeIdea")
//     public String likeIdea(@RequestParam("ideaId")int ideaId, HttpSession session) {
//         StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
//         // 로그인안했으면 로그인으로
//         if(studentDto == null) {
//             return "redirect:/portal/studentLoginPage?redirectUrl=/job/idea/ideaDetailPage?ideaId=" + ideaId;
//         }
//         int stduentId = studentDto.getId();
//         ideaService.toggleLike(ideaId, stduentId);
//         return "redirect:/job/idea/ideaDetailPage?ideaId=" + ideaId;
//     }
// }