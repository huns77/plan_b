package com.choongang.univ.lifeedu.notice.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.lifeedu.notice.dto.LeNoticeDto;
import com.choongang.univ.lifeedu.notice.service.LeNoticeService;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("admin/lifeEduStudent")
public class LeNoticeController {

    @Autowired
    private LeNoticeService leNoticeService;

    @RequestMapping("adminNotice")
    public String mainPage(Model model) {

        List<Map<String, Object>> dataList = leNoticeService.getNoticeList();

        model.addAttribute("dataList", dataList);

        return "lifeedu/notice/admin/NoticeMainPage";
        // return "redirect:/aaa";      //test
    }

    @RequestMapping("writeNoticePage")
    public String writeNoticePage() {
        
        return "exRelation/lifeEduStudent/admin/writeNoticePage";
    }

//     @RequestMapping("writeNoticeProcess")
//     public String writeNoticeProcess(HttpSession session, @ModelAttribute LeNoticeDto params) {

//         AdministrationDto sessionAdministrationDto = (AdministrationDto)session.getAttribute("sessionAdministrationInfo");
//         params.setAdminId(sessionAdministrationDto.getId());

//         leNoticeService.writeNotice(params);

//         return "redirect:/mainPage";
//     }

//     @RequestMapping("readNoticePage")
//     public String readNoticePage(Model model, @RequestParam("id") int id) {

//         leNoticeService.deleteNotice(id);

//         return "redirect:/mainPage";
//     }

//     @RequestMapping()
//     public String deleteNoticeProcess(@RequestParam("id") int id) {

//         leNoticeService.deleteNotice(id);

//         return "redirect:/mainPage";
//     }

//     @RequestMapping("updateNoticePage")
//     public String updateNoticeById(Model model, @RequestParam("id") int id) {

//         Map<String, Object> noticeData = leNoticeService.getNotice(id);
//         model.addAttribute("noticeData", noticeData);

//         return "/updateNoticePage";
//     }

//     @RequestMapping("updateNoticeProcess")
//     public String updateNoticeProcess(@ModelAttribute LeNoticeDto params) {

//         leNoticeService.updateNotice(params);

//         return "redirect:/readNoticePage?id=" + params.getAdminId(); 
//     }

}
