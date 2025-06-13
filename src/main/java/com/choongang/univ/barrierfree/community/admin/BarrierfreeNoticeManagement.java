package com.choongang.univ.barrierfree.community.admin;

import org.springframework.stereotype.Controller;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;
import com.choongang.univ.barrierfree.community.notice.service.BarrierfreeNoticeServiceImpl;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("admin/barrierFree")
public class BarrierfreeNoticeManagement {

    @Autowired
    private BarrierfreeNoticeServiceImpl noticeServiceImpl;

    @RequestMapping("noticeManagement")
    public String notice(Model model,
            @RequestParam(value = "searchOption", required = false) String searchOption,
            @RequestParam(value = "searchWord", required = false) String searchWord,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {
        int pageSize = 10;
        int offset = (page - 1) * pageSize;

        // 검색 적용된 데이터
        List<Map<String,Object>> noticeList = noticeServiceImpl.getNoticeList(offset, pageSize, searchOption,
                searchWord);
        int totalCount = noticeServiceImpl.getNoticeTotalCount(searchOption, searchWord);
        int lastPage = (int) Math.ceil(totalCount / 10.0);

        int startPage = ((page - 1) / 5) * 5 + 1;
        int endPage = startPage + 4;
        if (endPage > lastPage)
            endPage = lastPage;
        if (endPage <= 0)
            endPage = 1;

        // 검색 파라미터 URL 유지용
        String searchQuery = "";
        if (searchOption != null) {
            searchQuery += "&searchOption=" + searchOption;
        }
        if (searchWord != null) {
            searchQuery += "&searchWord=" + URLEncoder.encode(searchWord, StandardCharsets.UTF_8);
        }

        model.addAttribute("noticeList", noticeList);
        model.addAttribute("totalCount", totalCount);

        model.addAttribute("currentPage", page);
        model.addAttribute("startPage", startPage);
        model.addAttribute("endPage", endPage);
        model.addAttribute("lastPage", lastPage);

        model.addAttribute("searchOption", searchOption);
        model.addAttribute("searchWord", searchWord);
        model.addAttribute("searchQuery", searchQuery);

        return "barrierfree/community/admin/noticeManagement";
    }

    @RequestMapping("writeNotice")
    public String writeNotice() {

        return "barrierfree/community/admin/writeNotice";
    }

    @RequestMapping("writeNoticeProcess")
    public String writeNoticeProcess(
            HttpSession session,
            @ModelAttribute BarrierfreeNoticeDto params) {

        AdministrationDto sessionAdminDto = (AdministrationDto) session.getAttribute("sessionAdminInfo");
        params.setAdminId(sessionAdminDto.getId());

        noticeServiceImpl.writeNotice(params);

        return "redirect:/admin/barrierFree/noticeManagement";
    }

    @RequestMapping("readNotice")
    public String readNotice(Model model, 
        @RequestParam("id") int id) {

        BarrierfreeNoticeDto noticeData = noticeServiceImpl.getNotice(id);
        BarrierfreeNoticeDto prevNotice = noticeServiceImpl.getPrevNotice(id);
        BarrierfreeNoticeDto nextNotice = noticeServiceImpl.getNextNotice(id);

        model.addAttribute("noticeData", noticeData);
        model.addAttribute("prevNotice", prevNotice);
        model.addAttribute("nextNotice", nextNotice);

        return "barrierfree/community/admin/readNotice";
    }

}
