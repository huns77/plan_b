package com.choongang.univ.barrierfree.linku.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.barrierfree.linku.dto.LinkuNoticeDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;

@Controller
@RequestMapping("barrierFree/linku")
public class NoticeController {

    @Autowired
    private LinkuServiceImpl linkuService;

    @RequestMapping("noticePage")
    public String noticePage(
            @RequestParam(name = "sort", defaultValue = "recent") String sort,
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "pageSize", defaultValue = "10") int pageSize,
            Model model) {

        List<LinkuNoticeDto> allNotices;
        if ("oldest".equals(sort)) {
            allNotices = linkuService.findAllLinkuNoticesAsc();
        } else {
            allNotices = linkuService.getAllLinkuNotices();
        }

        int totalNotices = allNotices.size();
        int totalPages = (int) Math.ceil((double) totalNotices / pageSize);
        int fromIndex = (page - 1) * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, totalNotices);
        List<LinkuNoticeDto> noticeList;
        if (fromIndex >= 0 && fromIndex < totalNotices) {
            noticeList = allNotices.subList(fromIndex, toIndex);
        } else {
            noticeList = java.util.Collections.emptyList();
        }

        model.addAttribute("notice", noticeList);
        model.addAttribute("sort", sort);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPages);

        return "barrierFree/linku/noticePage";
    }

    @RequestMapping("noticeReadArticlePage")
    public String noticeReadArticlePage(@RequestParam("id") int id, Model model) {
    
    linkuService.NoticeReadCount(id);
    
    LinkuNoticeDto notice = linkuService.getNoticeById(id);
    model.addAttribute("notice", notice);
    return "barrierFree/linku/noticeReadArticlePage";
}

}
