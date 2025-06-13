package com.choongang.univ.barrierfree.community.notice.controller;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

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
    private BarrierfreeNoticeServiceImpl noticeServiceImpl;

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

        // 검색 적용된 데이터
        List<BarrierfreeNoticeDto> noticeList = noticeServiceImpl.getNoticeListPage(offset, pageSize, searchOption,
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

        return "barrierfree/community/notice/barrierfreeNotice";
    }

    @RequestMapping("readNotice")
    public String readNotice(Model model, @RequestParam("id") int id) {

        BarrierfreeNoticeDto noticeData = noticeServiceImpl.getNotice(id);
        BarrierfreeNoticeDto prevNotice = noticeServiceImpl.getPrevNotice(id);
        BarrierfreeNoticeDto nextNotice = noticeServiceImpl.getNextNotice(id);

        model.addAttribute("noticeData", noticeData);
        model.addAttribute("prevNotice", prevNotice);
        model.addAttribute("nextNotice", nextNotice);

        return "barrierfree/community/notice/readNotice";
    }

    // @RequestMapping("registerNotice")
    // public String registerNotice(
    //         @ModelAttribute BarrierfreeNoticeDto noticeDto,
    //         @RequestParam("uploadFiles") List<MultipartFile> uploadFiles) {

    //     // 1. 공지사항 저장 (DB에 저장 후 noticeId 반환)
    //     int noticeId = noticeServiceImpl.registerNoticeAndReturnId(noticeDto);

    //     // 2. 첨부파일 저장
    //     if (uploadFiles != null && !uploadFiles.isEmpty()) {
    //         for (MultipartFile file : uploadFiles) {
    //             if (!file.isEmpty()) {
    //                 try {
    //                     noticeServiceImpl.makeFileLocation(file.getBytes(), file.getOriginalFilename(), noticeId);
    //                 } catch (IOException e) {
    //                     e.printStackTrace();
    //                 }
    //             }
    //         }
    //     }

    //     return "redirect:/barrierFree/notice";
    // }

}
