package com.choongang.univ.barrierfree.community.admin;

import org.springframework.stereotype.Controller;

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
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;
import com.choongang.univ.barrierfree.community.notice.dto.NoticeAttachmentDto;
import com.choongang.univ.barrierfree.community.notice.service.BarrierfreeNoticeServiceImpl;
import com.choongang.univ.portal.dto.AdministrationDto;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("admin/barrierFree")
public class BarrierfreeNoticeManagement {

    @Autowired
    private BarrierfreeNoticeServiceImpl noticeService;
    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    @RequestMapping("noticeManagement")
    public String notice(Model model,
            HttpSession session,
            @RequestParam(value = "searchOption", required = false) String searchOption,
            @RequestParam(value = "searchWord", required = false) String searchWord,
            @RequestParam(value = "page", required = false, defaultValue = "1") int page) {

        // 관리자 로그인 정보 확인
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (administrationDto == null) {
            return "redirect:/portal/adminLoginPage"; // 관리자 로그인 페이지로 리다이렉트
        }

        int pageSize = 10;
        if (page < 1) {
            page = 1;
        }
        int offset = (page - 1) * pageSize;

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
        if (startPage < 1) {
            startPage = 1;
        }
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

        return "barrierfree/community/admin/noticeManagement";
    }

    @RequestMapping("writeNotice")
    public String writeNotice(HttpSession session) {

        // 관리자 로그인 정보 확인
        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (administrationDto == null) {
            // 관리자 로그인 정보가 없다면 로그인 페이지로 리다이렉트
            return "redirect:/portal/adminLoginPage"; // 관리자 로그인 페이지로 리다이렉트
        }

        return "barrierfree/community/admin/writeNotice";
    }

    @RequestMapping("writeNoticeProcess")
    public String writeNoticeProcess(
            HttpSession session,
            @ModelAttribute BarrierfreeNoticeDto params,
            @RequestParam("uploadFiles") List<MultipartFile> uploadFiles,
            @RequestParam(value = "isTopNotice", defaultValue = "0") int isTopNotice) {

        AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
        params.setAdminId(administrationDto.getId());
        params.setIsTopNotice(isTopNotice);

        try {
            // 1. 공지사항 먼저 등록 → ID 생성
            noticeService.writeNotice(params); // 이 시점에서 params.getId()가 세팅됨

            // 2. 파일 처리
            if (uploadFiles != null && !uploadFiles.isEmpty()) {
                for (MultipartFile multipartFile : uploadFiles) {
                    if (multipartFile.isEmpty())
                        continue;

                    String originalFileName = multipartFile.getOriginalFilename();
                    String savedFilePath = noticeService.makeFileLocation(multipartFile.getBytes(), originalFileName);

                    NoticeAttachmentDto attachmentDto = new NoticeAttachmentDto();
                    attachmentDto.setNoticeId(params.getId()); // ✅ 공지사항 ID 할당
                    attachmentDto.setFilePath(savedFilePath);
                    attachmentDto.setFileName(originalFileName);

                    noticeService.saveAttachment(attachmentDto);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "redirect:/admin/barrierFree/noticeManagement";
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

        return "barrierfree/community/admin/readNotice";
    }

    @RequestMapping("deleteNoticeProcess")
    public String deleteArticleProcess(@RequestParam("id") int id) {

        noticeService.deleteNotice(id);

        return "redirect:/admin/barrierFree/noticeManagement";
    }

    @RequestMapping("updateNotice")
    public String updateArticlePage(Model model, @RequestParam("id") int id) {

        BarrierfreeNoticeDto noticeData = noticeService.getNotice(id);
        List<NoticeAttachmentDto> attachmentList = noticeService.getAttachmentsByNoticeId(id);

        model.addAttribute("noticeData", noticeData);
        model.addAttribute("attachmentList", attachmentList);

        return "barrierFree/community/admin/updateNotice";
    }

    @RequestMapping("updateNoticeProcess")
    public String updateNoticeProcess(
            HttpSession session,
            @ModelAttribute BarrierfreeNoticeDto params,
            @RequestParam(value = "files", required = false) List<MultipartFile> uploadFiles,
            @RequestParam(value = "deleteFileIds", required = false) List<Integer> deleteFileIds,
            @RequestParam(value = "isTopNotice", defaultValue = "0") int isTopNotice) {

        // 로그인 여부 확인
        AdministrationDto adminInfo = (AdministrationDto) session.getAttribute("adminLoginInfo");
        if (adminInfo == null) {
            return "redirect:/portal/adminLoginPage"; // 로그인 안 되어 있으면 로그인 페이지로 이동
        }

        params.setAdminId(adminInfo.getId());
        params.setIsTopNotice(isTopNotice);

        try {
            // 파일 삭제
            if (deleteFileIds != null) {
                for (Integer fileId : deleteFileIds) {
                    noticeService.deleteAttachmentById(fileId);
                }
            }

            // 파일 추가
            if (uploadFiles != null) {
                for (MultipartFile file : uploadFiles) {
                    if (file.isEmpty())
                        continue;

                    String originalFileName = file.getOriginalFilename();
                    String savedFilePath = noticeService.makeFileLocation(file.getBytes(), originalFileName);

                    NoticeAttachmentDto attachmentDto = new NoticeAttachmentDto();
                    attachmentDto.setNoticeId(params.getId());
                    attachmentDto.setFilePath(savedFilePath);
                    attachmentDto.setFileName(originalFileName);

                    noticeService.saveAttachment(attachmentDto);
                }
            }

            // 본문 수정
            noticeService.updateNotice(params);

        } catch (Exception e) {
            e.printStackTrace(); // 나중에 로그로 교체하면 좋음
        }

        return "redirect:/admin/barrierFree/readNotice?id=" + params.getId();
    }

    @RequestMapping("downloadNoticeFile")
    public ResponseEntity<Resource> downloadNoticeFile(
            @RequestParam("filePath") String filePath,
            @RequestParam("fileName") String fileName) {
        try {
            // 보안 검토
            if (filePath.contains("..")) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }

            // 실제 경로
            String absolutePath = fileRootPath + "/notice/" + filePath;
            Path path = Paths.get(absolutePath);

            if (!Files.exists(path)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            // 파일 이름 인코딩 (한글 등 깨짐 방지)
            String encodedFileName = java.net.URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");

            Resource resource = new FileSystemResource(path);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + encodedFileName + "\"")
                    .header(HttpHeaders.CACHE_CONTROL, "no-cache, no-store, must-revalidate")
                    .body(resource);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}