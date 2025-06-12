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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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

    // 첨부파일 다운로드
    @RequestMapping("download/{fileId}")
    public ResponseEntity<Resource> downloadFile(@PathVariable int fileId) throws IOException {
        // 첨부파일 정보 가져오기
        NoticeAttachmentDto attachment = noticeServiceImpl.getAttachment(fileId);

        // 파일 경로 설정
        Path filePath = Paths.get(fileRootPath, attachment.getFilePath());

        // 파일이 존재하지 않으면 404 응답
        if (!Files.exists(filePath)) {
            return ResponseEntity.notFound().build();
        }

        // 파일 리소스 생성
        Resource resource = new FileSystemResource(filePath);
        String filename = attachment.getFilePath().substring(attachment.getFilePath().indexOf("_") + 1); // 원본 파일명 추출

        // 다운로드 응답 생성
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + URLEncoder.encode(filename, "UTF-8") + "\"")
                .body(resource);
    }

}
