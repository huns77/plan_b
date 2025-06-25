package com.choongang.univ.barrierfree.community.notice.controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.util.HtmlUtils;

import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;
import com.choongang.univ.barrierfree.community.notice.dto.NoticeAttachmentDto;
import com.choongang.univ.barrierfree.community.notice.service.BarrierfreeNoticeServiceImpl;

import jakarta.servlet.http.HttpSession;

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
            HttpSession session,
            @RequestParam(value = "searchOption", required = false) String searchOption,
            @RequestParam(value = "searchWord", required = false) String searchWord,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {

        int pageSize = 10;
        int offset = (page - 1) * pageSize;

        // null 문제 해결용
        if (searchWord == null || searchWord.trim().isEmpty()) {
            searchWord = null;
        }

        // 상단 고정 게시글 가져오기
        List<Map<String, Object>> topNotices = noticeService.getTopNotices();

        // 상단 고정 게시글에 첨부파일 정보 추가
        List<Map<String, Object>> topNoticesWithAttachments = new ArrayList<>();
        for (Map<String, Object> notice : topNotices) {
            BarrierfreeNoticeDto noticeDto = (BarrierfreeNoticeDto) notice.get("notice");

            List<NoticeAttachmentDto> attachments = noticeService.getNoticeAttachments(noticeDto.getId());

            Map<String, Object> noticeAttachments = new HashMap<>();
            noticeAttachments.put("notice", noticeDto);
            noticeAttachments.put("attachments", attachments);

            topNoticesWithAttachments.add(noticeAttachments);
        }

        // 일반 게시글 가져오기
        List<BarrierfreeNoticeDto> noticeList = noticeService.getNoticeList(offset, pageSize, searchOption, searchWord);

        // 첨부파일 정보 추가
        List<Map<String, Object>> attachmentsList = new ArrayList<>();
        for (BarrierfreeNoticeDto notice : noticeList) {
            List<NoticeAttachmentDto> attachments = noticeService.getNoticeAttachments(notice.getId());
            Map<String, Object> noticeAttachments = new HashMap<>();
            noticeAttachments.put("notice", notice);
            noticeAttachments.put("attachments", attachments);
            attachmentsList.add(noticeAttachments);
        }

        int totalCount = noticeService.getNoticeTotalCount(searchOption, searchWord);
        int lastPage = (int) Math.ceil(totalCount / 10.0);

        int startPage = ((page - 1) / 5) * 5 + 1;
        int endPage = startPage + 4;
        if (endPage > lastPage)
            endPage = lastPage;
        if (endPage <= 0)
            endPage = 1;

        // 모델에 데이터 추가
        model.addAttribute("topNoticeList", topNoticesWithAttachments); // 상단 고정 게시글 첨부파일 포함
        model.addAttribute("noticeList", noticeList);
        model.addAttribute("attachmentsList", attachmentsList); // 일반 게시글 첨부파일 목록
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

        // ▶ HTML escape 및 줄바꿈 처리
        String content = noticeData.getContent();
        content = HtmlUtils.htmlEscape(content); // 특수문자 이스케이프 (XSS 방지)
        content = content.replaceAll("\n", "<br>"); // 줄바꿈 처리
        noticeData.setContent(content); // 다시 설정

        model.addAttribute("noticeData", noticeData);
        model.addAttribute("prevNotice", prevNotice);
        model.addAttribute("nextNotice", nextNotice);

        model.addAttribute("attachmentList", attachmentList);

        return "barrierfree/community/notice/readNotice";
    }

    @RequestMapping("downloadNoticeFile")
    public ResponseEntity<Resource> downloadNoticeFile(@RequestParam("filePath") String filePath) {
        try {
            // filePath 값에 대한 보안 검토 (상위 디렉토리 접근 방지)
            if (filePath.contains("..")) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build(); // 잘못된 접근은 403
            }

            // fileRootPath 값이 정확한지 확인하고, 경로 합침
            String absolutePath = fileRootPath + "/notice/" + filePath;
            Path path = Paths.get(absolutePath);

            System.out.println("Download file path: " + absolutePath); // 경로 확인용 로그

            // 파일 존재 여부 확인
            if (!Files.exists(path)) {
                System.out.println("File not found: " + absolutePath); // 파일 미존재 로그
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            // Resource 객체로 파일 읽기
            Resource resource = new FileSystemResource(path);

            // 파일 다운로드를 위한 ResponseEntity 반환
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + resource.getFilename())
                    .header(HttpHeaders.CACHE_CONTROL, "no-cache, no-store, must-revalidate") // 캐시 비활성화
                    .body(resource);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}
