package com.choongang.univ.barrierfree.community.notice.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;
import com.choongang.univ.barrierfree.community.notice.service.BarrierfreeNoticeServiceImpl;

@Controller
@RequestMapping("barrierFree")
public class BarrierfreeNoticeController {

    @Autowired
    private BarrierfreeNoticeServiceImpl noticeServiceImpl;

    @RequestMapping("notice")
    public String notice(Model model){

        List<BarrierfreeNoticeDto> noticeList = noticeServiceImpl.getNoticeList();

        model.addAttribute("noticeList", noticeList);

        return "barrierfree/community/notice/barrierfreeNoticePage";
    }

}
