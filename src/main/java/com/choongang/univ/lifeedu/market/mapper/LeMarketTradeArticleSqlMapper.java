package com.choongang.univ.lifeedu.market.mapper;

import java.util.ArrayList;
import java.util.List;

import com.choongang.univ.internship.group.dto.CommentDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketCommentDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketTradeImageDto;
import jakarta.servlet.http.HttpSession;
import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.lifeedu.market.dto.LeMarketTradeArticleDto;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Mapper
public interface LeMarketTradeArticleSqlMapper {
    // 판매게시글
    public void createTradeArticle(LeMarketTradeArticleDto leMarketTradeArticleDto);
    public List<LeMarketTradeArticleDto> findAllTradeArticles();

    public LeMarketTradeArticleDto findTradeArticleById (int id);

    public void increaseReadCount(int id);

    public void deleteArticleById(int id);

    public void updateArticleById(LeMarketTradeArticleDto leMarketTradeArticleDto);

        // 가격 높은순
    public List<LeMarketTradeArticleDto> findAllTradeArticlesByPriceDesc();
        // 가격 낮은순
    public List<LeMarketTradeArticleDto> findAllTradeArticlesByPriceAsc();

    // 판매글 검색
        // 상품명
        public List<LeMarketTradeArticleDto> searchByTitle(String keyword);
        // 내용
        public List<LeMarketTradeArticleDto> searchByContent(String keyword);
        // 전체
        public List<LeMarketTradeArticleDto> searchByTitleOrContent(String keyword);

    // 판매 사진첨부
    public void createArticleImage(LeMarketTradeImageDto leMarketTradeImageDto);

    public List<LeMarketTradeImageDto> findAllArticleImages(int articleId);

    // 댓글
    public List<LeMarketCommentDto> findCommentByArticleId(int articleId);

    public void writeComment(LeMarketCommentDto leMarketCommentDto);

    public LeMarketCommentDto findCommentById(int id);

    public void deleteCommentById(int id);

    public void updateCommentById(LeMarketCommentDto leMarketCommentDto);

    public int countCommentByArticleId(int articleId);

    // 찜

        // 찜 목록

        // 찜 삭제

    
    // 쪽지

        // 쪽지삭제

}
