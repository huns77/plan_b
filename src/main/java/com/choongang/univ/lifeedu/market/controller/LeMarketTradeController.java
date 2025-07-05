package com.choongang.univ.lifeedu.market.controller;

import java.io.File;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.choongang.univ.internship.group.dto.CommentDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketCommentDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketTradeImageDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketArticleDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketTradeArticleDto;
import com.choongang.univ.lifeedu.market.service.LeMarketTradeArticleService;
import com.choongang.univ.portal.dto.ExRelationDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("exRelation/lifeEduStudent/market/trade")
public class LeMarketTradeController {

    @Autowired
    private LeMarketTradeArticleService articleService;


    // 판매게시글 목록
    @RequestMapping("")
    public String tradeMainPage(HttpSession session, Model model,
                                @RequestParam(name = "keyword", required = false) String keyword,
                                @RequestParam(name = "searchType", required = false, defaultValue = "all") String searchType) {

        List<Map<String, Object>> articleList = new ArrayList<>();

        // 검색어가 있으면 검색
        if(keyword != null && !keyword.trim().isEmpty()){
            List<LeMarketTradeArticleDto> searchResult = articleService.searchArticles(keyword, searchType);

            // 검색 결과도 getArticleList처럼 댓글 수와 작성자까지 매핑
            for(LeMarketTradeArticleDto articleDto : searchResult){
                Map<String, Object> map = new HashMap<>();
                LeStudentDto studentDto = articleService.findStudentById(articleDto.getStudentId());
                int commentCount = articleService.countCommentByArticleId(articleDto.getId());

                map.put("leMarketTradeArticleDto", articleDto);
                map.put("leStudentDto", studentDto);
                map.put("commentCount", commentCount);

                //가격 포맷팅
                NumberFormat numberFormat = NumberFormat.getInstance();
                map.put("formattedPrice", numberFormat.format(articleDto.getPrice()));

                articleList.add(map);
            }
        }else{
            //전체 리스트 (작성자+댓글수 포함)
            articleList = articleService.getArticleList();

            // 1000단위 콤마표시
            for(Map<String, Object> article : articleList){
                LeMarketTradeArticleDto articleDto = (LeMarketTradeArticleDto) article.get("leMarketTradeArticleDto");
                if(articleDto != null){
                    NumberFormat numberFormat = NumberFormat.getInstance();
                    String formattedPrice = numberFormat.format(articleDto.getPrice());
                    article.put("formattedPrice", formattedPrice);
                }
            }
        }

        model.addAttribute("articleList", articleList);
        model.addAttribute("searchType", searchType);
        model.addAttribute("keyword", keyword);

        ExRelationDto exRelationDto = (ExRelationDto)session.getAttribute("exRelationLoginInfo");
        LeStudentDto leStudentDto = (LeStudentDto) session.getAttribute("leStudentLoginInfo");

        if(leStudentDto!=null){
            model.addAttribute("sessionLeStudentDto", leStudentDto);
        }

        return "lifeedu/market/tradeMainPage";
    }

        // 상세페이지
    @RequestMapping("readTradeArticlePage")
    public String readTradeArticlePage(HttpSession session, Model model, @RequestParam("id") int id){
        Map<String, Object> articleData = articleService.findAllArticleImages(id);

        model.addAttribute("articleData", articleData);

        LeStudentDto sessionLeStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        if(sessionLeStudentDto != null){
            model.addAttribute("sessionLeStudentDto", sessionLeStudentDto);
        }

        // 1000단위 콤마표시
        LeMarketTradeArticleDto articleDto = (LeMarketTradeArticleDto) articleData.get("leMarketTradeArticleDto");
        if(articleDto != null){
            NumberFormat numberFormat = NumberFormat.getInstance();
            String formattedPrice = numberFormat.format(articleDto.getPrice());
            articleData.put("formattedPrice", formattedPrice);
        }

        List<Map<String, Object>> commentList = articleService.getLeMarketCommentList(id);
        model.addAttribute("commentList", commentList);

        return "lifeedu/market/readTradePage";

    }


    @RequestMapping("writeTradeArticlePage")
    public String writeTradeArticlePage(){
        return "lifeedu/market/writeTradePage";
    }

    @RequestMapping("writeTradeArticleProcess")
    public String writeTradeArticleProcess(HttpSession session, Model model,
                                           @ModelAttribute LeMarketTradeArticleDto params,
                                           @RequestParam("uploadFiles") List<MultipartFile> uploadFiles){

        List<LeMarketTradeImageDto> leMarketTradeImageDtoList = new ArrayList<>();

        try{
            if(uploadFiles != null){
                for(MultipartFile multipartFile : uploadFiles){
                    if(multipartFile.isEmpty()){
                        continue;
                    }

                    LeMarketTradeImageDto imageDto = articleService.saveImage(
                            multipartFile.getBytes(),
                            multipartFile.getOriginalFilename()
                    );


                    leMarketTradeImageDtoList.add(imageDto);
                }
            }
        } catch (Exception e){
            e.printStackTrace();
        }

        LeStudentDto leStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");

        if(leStudentDto!=null){
            model.addAttribute("sessionLeStudentDto", leStudentDto);
        }
        params.setStudentId(leStudentDto.getId());

        // 파일첨부
        if(!leMarketTradeImageDtoList.isEmpty()){
            params.setImageAddress(leMarketTradeImageDtoList.get(0).getLocation());
        }

        articleService.createArticle(params, leMarketTradeImageDtoList);
//      model.addAttribute("sessionLeStudentDto", sessionLeStudentDto); ??????????

        return "redirect:/exRelation/lifeEduStudent/market/trade";
    }

    // 판매/구매 게시글 수정,삭제
    @RequestMapping("updateTradePage")
    public String updateArticlePage(Model model, @RequestParam("id") int id){
        Map<String, Object> articleData = articleService.findAllArticleImages(id);
        model.addAttribute("articleData", articleData);

        return "lifeedu/market/updateTradePage";
    }

    @RequestMapping("updateTradeProcess")
    public String updateTradeProcess(HttpSession session,
                                     @ModelAttribute LeMarketTradeArticleDto params,
                                     @RequestParam(value = "uploadFile", required = false) MultipartFile uploadFiles
    ){
        // 1) 로그인 유저 확인 및 studentId 설정
        LeStudentDto leStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");
        if(leStudentDto != null){
            params.setStudentId(leStudentDto.getId());
        }
        // 2)새 이미지 파일이 업로드됐으면 서버에 저장하고 경로 설정
        if(uploadFiles != null && !uploadFiles.isEmpty()){
            try{
                LeMarketTradeImageDto imageDto = articleService.saveImage(
                        uploadFiles.getBytes(),
                        uploadFiles.getOriginalFilename()
                );
                //imageAdderess 세팅
                params.setImageAddress(imageDto.getLocation());
            }catch (Exception e){
                e.printStackTrace(); ///나중에 로깅처리로 대체해도됨..?????뭔소리임
            }
        }

        // 3) DB에 게시글 수정 반영
        articleService.updateArticle(params);
        return "redirect:/exRelation/lifeEduStudent/market/trade/readTradeArticlePage?id="+params.getId();
    }

    @RequestMapping("deleteArticleProcess")
    public String deleteArticleProcess(@RequestParam("id") int id){
        articleService.deleteArticle(id);
        return "redirect:/exRelation/lifeEduStudent/market/trade";
    }


    // 댓글
    @RequestMapping("writeCommentProcess")
    public String writeCommentProcess(HttpSession session, @ModelAttribute LeMarketCommentDto params){
        LeStudentDto leStudentDto = (LeStudentDto)session.getAttribute("leStudentLoginInfo");

        params.setStudentId(leStudentDto.getId());

        articleService.writeComment(params);
        return "redirect:/exRelation/lifeEduStudent/market/trade/readTradeArticlePage?id="+params.getArticleId();
    }

    @RequestMapping("deleteCommentProcess")
    public String deleteComment(@RequestParam("id") int id){
        LeMarketCommentDto leMarketCommentDto = articleService.getCommentById(id);

        articleService.deleteCommentById(id);

        return "redirect:/exRelation/lifeEduStudent/market/trade/readTradeArticlePage?id="+ leMarketCommentDto.getArticleId();
    }


    @RequestMapping("updateCommentPage")
    public String updateCommentPage(HttpSession session, Model model, @RequestParam("id") int id){
        Map<String, Object> commentData = articleService.getComment(id); // 댓글번호
        model.addAttribute("commentData", commentData); // 댓글 번호 넘겨줌
        model.addAttribute("updateId", id);

        return "lifeedu/market/updateCommentPage";
    }

    @RequestMapping("updateCommentProcess")
    public String updateCommentProcess(Model model, @ModelAttribute LeMarketCommentDto params){
        articleService.updateCommentById(params);

        return "redirect:/exRelation/lifeEduStudent/market/trade/readTradeArticlePage?id="+params.getArticleId();
    }


        // 최신순
        // 가격 높은순
        // 가격 낮은순

    // 판매글 검색

    // 찜

        // 찜 목록

        // 찜 삭제


    // 쪽지

        // 쪽지삭제
}
