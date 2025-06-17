package com.choongang.univ.barrierfree.linku.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.barrierfree.linku.dto.LinkuNoticeDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;

@Controller
@RequestMapping("barrierFree/linku")
public class NoticeController {

    @Autowired
    private LinkuServiceImpl linkuService;

    @RequestMapping("noticePage")
    public String noticePage(Model model) {

    List<LinkuNoticeDto> noticeList = linkuService.getAllLinkuNotices();
    model.addAttribute("notice", noticeList);

        return "barrierFree/linku/noticePage";
    }

}
