package com.choongang.univ.barrierfree.community.admin;

import org.springframework.stereotype.Controller;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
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
            // 관리자 로그인 정보가 없다면 로그인 페이지로 리다이렉트
            return "redirect:/portal/adminLoginPage"; // 관리자 로그인 페이지로 리다이렉트
        }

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
        @RequestParam(value = "isTopNotice", defaultValue = "0") int isTopNotice) { // defaultValue를 사용하여 체크되지 않았을 때
                                                                                    // 0으로 설정

    // 관리자 정보 가져오기
    AdministrationDto administrationDto = (AdministrationDto) session.getAttribute("adminLoginInfo");
    params.setAdminId(administrationDto.getId());

    // isTopNotice 값 설정 (1 또는 0)
    params.setIsTopNotice(isTopNotice);

    try {
        List<String> filePaths = new ArrayList<>(); // 첨부파일 경로 저장 리스트

        // 여러 파일 처리
        if (uploadFiles != null && !uploadFiles.isEmpty()) {
            for (MultipartFile multipartFile : uploadFiles) {
                if (multipartFile.isEmpty())
                    continue;

                // 1. 파일 저장
                String savedFileName = noticeService.makeFileLocation(multipartFile.getBytes(),
                        multipartFile.getOriginalFilename());

                // 2. 경로를 리스트에 추가
                filePaths.add(savedFileName);
            }
        }

        // 4. 공지사항 등록 (이제 여기서 ID가 생성됨)
        noticeService.writeNotice(params);

        System.out.println("공지사항 ID: " + params.getId()); // ID 값 확인

        // 3. 첨부파일 경로들을 DB에 저장
        for (String filePath : filePaths) {
            NoticeAttachmentDto attachmentDto = new NoticeAttachmentDto();
            attachmentDto.setNoticeId(params.getId()); // 공지사항 ID
            attachmentDto.setFilePath(filePath); // 파일 경로
            attachmentDto.setFileName(filePath.substring(filePath.lastIndexOf("/") + 1)); // 파일명만 저장

            noticeService.saveAttachment(attachmentDto);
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
        model.addAttribute("noticeData", noticeData);

        return "barrierFree/community/admin/updateNotice";
    }

    @RequestMapping("updateNoticeProcess")
    public String updateNoticeProcess(@ModelAttribute BarrierfreeNoticeDto params) {
        // 서버에서 `params.getIsTopNotice()` 값 확인
        System.out.println("isTopNotice value: " + params.getIsTopNotice());

        noticeService.updateNotice(params);
        return "redirect:/admin/barrierFree/readNotice?id=" + params.getId();
    }

    @GetMapping("downloadNoticeFile")
    public ResponseEntity<Resource> downloadNoticeFile(
            @RequestParam("filePath") String filePath,
            @RequestParam("fileName") String fileName) throws IOException {

        Path path = Paths.get(fileRootPath + "/" + filePath);
        Resource resource = new FileSystemResource(path);

        String encodedName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + encodedName + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }

}
