    package com.choongang.univ.job.idea.controller;

    import java.util.List;

    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.stereotype.Controller;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RequestParam;

    import com.choongang.univ.job.idea.dto.IdeaDto;
    import com.choongang.univ.job.idea.service.IdeaAdminServiceImpl;
    import com.choongang.univ.job.idea.service.IdeaServiceImpl;

    @RequestMapping("job/idea/admin")
    @Controller
    public class ideaAdminController {


        @Autowired
        private IdeaAdminServiceImpl ideaAdminService;

    



        // 아이디어 승인
        @RequestMapping("adminApproveIdea")
        public String adminApproveIdea(@RequestParam("ideaId") int ideaId) {
            ideaAdminService.approveIdea(ideaId);
            return "redirect:/job/idea/admin/adminIdeaListPage";
        }

        // 아이디어 반려
        @RequestMapping("adminRejectIdea")
        public String adminRejectIdea(@RequestParam("ideaId") int ideaId, @RequestParam("rejectReason") String rejectReason) {
            
            ideaAdminService.rejectIdea(ideaId, rejectReason);
            return "redirect:/job/idea/admin/adminIdeaListPage";
        }
        // 관리자목록
        @RequestMapping("adminIdeaListPage")
        public String adminIdeaList(Model model) {
            List<IdeaDto> ideaList = ideaAdminService.adminSelectIdeaList();
            model.addAttribute("ideaList", ideaList);
            model.addAttribute("currentMenu", "adminIdeaListPage");
            return "job/idea/adminPage/ideaAdminPage"; // 관리자 아아디어 리스트
        }

    }

        

