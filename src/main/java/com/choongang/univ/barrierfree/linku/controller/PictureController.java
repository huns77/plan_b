package com.choongang.univ.barrierfree.linku.controller;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.barrierfree.linku.dto.LinkuFileArticleDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;

import jakarta.servlet.http.HttpSession;

@Controller
public class PictureController {

    @Autowired
    private LinkuServiceImpl linkuService;

    // 🔑 파일 반환 핸들러
    @GetMapping("/upload/{year}/{month}/{day}/{filename:.+}")
    public ResponseEntity<Resource> serveFile(
        @PathVariable("year") String year,
        @PathVariable("month") String month,
        @PathVariable("day") String day,
        @PathVariable("filename") String filename) {

        String basePath = "/Users/ijaejun/uploadFiles/";
        String fullPath = Paths.get(basePath, year, month, day, filename).toString();

        FileSystemResource resource = new FileSystemResource(new File(fullPath));
        if (!resource.exists()) {
            return ResponseEntity.notFound().build();
        }

        // 🔑 Content-Type 자동 감지
        String contentType = "application/octet-stream";
        try {
            contentType = Files.probeContentType(Paths.get(fullPath));
        } catch (Exception ignored) {}

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"");

        return ResponseEntity.ok()
                .headers(headers)
                .header(HttpHeaders.CONTENT_TYPE, contentType)
                .body(resource);
    }


    @RequestMapping("/barrierFree/linku/picturePage")
    public String picturePage(Model model,
        @RequestParam(value = "sort", required = false) String sort,
        @RequestParam(value = "page", required = false, defaultValue = "1") int page) {

        int pageSize = 10;
        int offset = (page - 1) * pageSize;

        List<Map<String, Object>> pictureListWithMeta = linkuService.getLinkuPictureListWithMeta(page, pageSize, sort);
        int totalPictures = linkuService.getTotalLinkuPicturesCount();
        int totalPages = (int) Math.ceil((double) totalPictures / pageSize);

        if (totalPages == 0) totalPages = 1;

        model.addAttribute("pictureList", pictureListWithMeta);
        model.addAttribute("sort", sort);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPage", totalPages);
        return "barrierFree/linku/picturePage";
    }

    
}