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
    public String noticePage(@RequestParam(name = "sort", defaultValue = "recent") 
    String sort, Model model) {

        List<LinkuNoticeDto> noticeList;
        if ("oldest".equals(sort)) {
            noticeList = linkuService.findAllLinkuNoticesAsc();
        } else {
            noticeList = linkuService.getAllLinkuNotices();
        }

        model.addAttribute("notice", noticeList);
        model.addAttribute("sort", sort);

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
