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
@RequestMapping("lifeEdu/admin")
public class LeNoticeController {

    @Autowired
    private LeNoticeService leNoticeService;

    @RequestMapping("NoticeMainPage")
    public String mainPage(Model model) {

        List<Map<String, Object>> dataList = leNoticeService.getNoticeList();

        model.addAttribute("dataList", dataList);

        return "lifeedu/notice/admin/NoticeMainPage";
        // return "redirect:/aaa";      //test
    }

    @RequestMapping("writeNoticePage")
    public String writeNoticePage() {

        return "lifeedu/notice/admin/writeNoticePage";
    }

    @RequestMapping("writeNoticeProcess")
    public String writeNoticeProcess(HttpSession session, @ModelAttribute LeNoticeDto params) {

        AdministrationDto sessionAdministrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        params.setAdminId(sessionAdministrationDto.getId());

        leNoticeService.writeNotice(params);

        return "redirect:/lifeEdu/admin/NoticeMainPage";
    }

    @RequestMapping("ReadNoticePage")
    public String ReadNoticePage(Model model, @RequestParam("id") int id) {

        Map<String, Object> leNoticeData = leNoticeService.getNotice(id);
        model.addAttribute("leNoticeData", leNoticeData);

        leNoticeService.increaseReadCount(id);

        return "lifeedu/notice/admin/ReadNoticePage";
    }

    @RequestMapping("deleteNoticeProcess")
    public String deleteNoticeProcess(@RequestParam("id") int id) {

        leNoticeService.deleteNotice(id);

        return "redirect:/lifeEdu/admin/NoticeMainPage";
    }

    @RequestMapping("updateNoticePage")
    public String updateNoticeById(Model model, @RequestParam("id") int id) {

        Map<String, Object> leNoticeData = leNoticeService.getNotice(id);
        model.addAttribute("leNoticeData", leNoticeData);

        return "lifeedu/notice/admin/updateNoticePage";
    }

    @RequestMapping("updateNoticeProcess")
    public String updateNoticeProcess(HttpSession session, @ModelAttribute LeNoticeDto params) {

        AdministrationDto sessionAdministrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        params.setAdminId(sessionAdministrationDto.getId());

        leNoticeService.updateNotice(params);

        return "redirect:/lifeEdu/admin/ReadNoticePage?id=" + params.getId();
    }

    

}
