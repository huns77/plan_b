package com.choongang.univ.lifeedu.market.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.lifeedu.market.dto.LeMarketArticleDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketCommentDto;

@Mapper
public interface LeMarketNoticeArticleSqlMapper {
    // 일반게시글
    public void createArticle(LeMarketArticleDto leMarketArticleDto);
    public List<LeMarketArticleDto> findAll();

    public LeMarketArticleDto findArticleById (int id);

    public void increaseReadCount(int id);

    public void deleteArticleById(int id);

    public void updateArticleById(LeMarketArticleDto leMarketArticleDto);

        // 게시글 최신순
        
        // 게시글 조회수


    // 일반게시글 댓글
    public List<LeMarketCommentDto>findCommentByArticleId(int articleId);

    public void writeComment(LeMarketCommentDto leMarketCommentDto);

    public LeMarketCommentDto findCommentById(int id);

    public void deleteCommentById(int id);

    public void updateCommentById(LeMarketCommentDto leMarketCommentDto);


    // 사진첨부
}
