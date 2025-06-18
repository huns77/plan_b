package com.choongang.univ.barrierfree.linku.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.linku.dto.LinkuFileArticleDto;
import com.choongang.univ.barrierfree.linku.service.LinkuServiceImpl;

@Controller
@RequestMapping("barrierFree/linku")
public class PictureController {

    @Autowired
    private LinkuServiceImpl linkuService;

    @RequestMapping("picturePage")
    public String picturePage() {
    
        return "barrierFree/linku/picturePage";
    }

    @PostMapping("/uploadPicture")
public String uploadPicture(@RequestParam("uploadFile") MultipartFile uploadFile) {

    Map<String, String> resultMap = linkuService.saveImageWithThumbnail(uploadFile);

    String originalLink = resultMap.get("original");
    String thumbLink = resultMap.get("thumb");

    // 예: DTO 만들어서 DB에 insert
    LinkuFileArticleDto fileArticleDto = new LinkuFileArticleDto();
    fileArticleDto.setLinkuImages(originalLink);
    // 추가로 썸네일 필드 있으면 넣기

    // TODO: Mapper 호출해서 DB에 저장
    // linkuSqlMapper.insertLinkuFileArticle(fileArticleDto);

    return "redirect:/barrierFree/linku/picturePage";
}

    



}
