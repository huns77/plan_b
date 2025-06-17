package com.choongang.univ.lifeedu.market.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.lifeedu.market.dto.LeMarketArticleDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketCommentDto;

@Mapper
public interface LeMarketSupportArticleSqlMapper {
    // 문의/신고 게시글
    
    public void createArticle(LeMarketArticleDto leMarketArticleDto);

    // 게시글 최신순 정렬
    public List<LeMarketArticleDto> findAll();

    public LeMarketArticleDto findArticleById (int id);
    
    // 조회수 증가
    public void increaseReadCount(int id);

    public void deleteArticleById(int id);

    public void updateArticleById(LeMarketArticleDto leMarketArticleDto);


    // 일반게시글 댓글
    public List<LeMarketCommentDto>findCommentByArticleId(int articleId);

    public void writeComment(LeMarketCommentDto leMarketCommentDto);

    public LeMarketCommentDto findCommentById(int id);

    public void deleteCommentById(int id);

    public void updateCommentById(LeMarketCommentDto leMarketCommentDto);


    // 사진첨부
}
