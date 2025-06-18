package com.choongang.univ.barrierfree.community.notice.controller;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;
import com.choongang.univ.barrierfree.community.notice.dto.NoticeAttachmentDto;
import com.choongang.univ.barrierfree.community.notice.service.BarrierfreeNoticeServiceImpl;

@Controller
@RequestMapping("barrierFree")
public class BarrierfreeNoticeController {

    @Autowired
    private BarrierfreeNoticeServiceImpl noticeService;

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    @RequestMapping("notice")
    public String notice(Model model,
            @RequestParam(value = "searchOption", required = false) String searchOption,
            @RequestParam(value = "searchWord", required = false) String searchWord,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {

        int pageSize = 10;
        int offset = (page - 1) * pageSize;

        // 상단 고정 게시글 5개 가져오기
        List<BarrierfreeNoticeDto> topNotices = noticeService.getTopNotices();

        // 상단 고정 게시글 5개만 추출
        List<BarrierfreeNoticeDto> topNoticesLimit5 = topNotices.stream()

                .collect(Collectors.toList());

        // 나머지 상단 고정 게시글 (5개를 제외한 나머지)
        List<BarrierfreeNoticeDto> remainingTopNotices = topNotices.stream()
                .skip(5)
                .collect(Collectors.toList());

        // 일반 게시글 가져오기
        List<BarrierfreeNoticeDto> noticeList = noticeService.getNoticeList(offset, pageSize, searchOption, searchWord);

        int totalCount = noticeService.getNoticeTotalCount(searchOption, searchWord);
        int lastPage = (int) Math.ceil(totalCount / 10.0);

        int startPage = ((page - 1) / 5) * 5 + 1;
        int endPage = startPage + 4;
        if (endPage > lastPage)
            endPage = lastPage;
        if (endPage <= 0)
            endPage = 1;

        // 모델에 데이터 추가
        model.addAttribute("topNoticeList", topNoticesLimit5); // 상단 고정 5개 게시글
        model.addAttribute("remainingTopNotices", remainingTopNotices); // 나머지 상단 고정 게시글
        model.addAttribute("noticeList", noticeList); // 일반 게시글

        model.addAttribute("totalCount", totalCount);
        model.addAttribute("currentPage", page);
        model.addAttribute("startPage", startPage);
        model.addAttribute("endPage", endPage);
        model.addAttribute("lastPage", lastPage);
        model.addAttribute("searchOption", searchOption);
        model.addAttribute("searchWord", searchWord);

        return "barrierfree/community/notice/barrierfreeNotice";
    }

    @RequestMapping("readNotice")
    public String readNotice(Model model, @RequestParam("id") int id) {

        List<NoticeAttachmentDto> attachmentList = noticeService.getAttachmentsByNoticeId(id);

        BarrierfreeNoticeDto noticeData = noticeService.getNotice(id);
        BarrierfreeNoticeDto prevNotice = noticeService.getPrevNotice(id);
        BarrierfreeNoticeDto nextNotice = noticeService.getNextNotice(id);

        model.addAttribute("noticeData", noticeData);
        model.addAttribute("prevNotice", prevNotice);
        model.addAttribute("nextNotice", nextNotice);

        model.addAttribute("attachmentList", attachmentList);

        return "barrierfree/community/notice/readNotice";
    }

}
