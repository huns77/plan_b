package com.choongang.univ.lifeedu.market.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.mapper.LeEduStudentSqlMapper;
import com.choongang.univ.lifeedu.market.dto.LeMarketArticleDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketCommentDto;
import com.choongang.univ.lifeedu.market.mapper.LeMarketNoticeArticleSqlMapper;

@Service
public class LeMarketNoticeArticleService {
    // 공지 게시판
    @Autowired
    private LeMarketNoticeArticleSqlMapper leMarketArticleSqlMapper;

    @Autowired
    private LeEduStudentSqlMapper leEduStudentSqlMapper;

    public void createArticle(LeMarketArticleDto leMarketArticleDto){
        leMarketArticleSqlMapper.createArticle(leMarketArticleDto);
    }

    public List<Map<String, Object>> getArticleList(){

        List<Map<String, Object>> articleList = new ArrayList<>();

        List<LeMarketArticleDto> articleDtoList = leMarketArticleSqlMapper.findAll();

        for(LeMarketArticleDto leMarketArticleDto : articleDtoList){
            Map<String, Object> map = new HashMap<>();
            LeStudentDto leStudentDto = leEduStudentSqlMapper.findStudentById(leMarketArticleDto.getStudentId());
            map.put("leStudentDto", leStudentDto);
            map.put("leMarketArticleDto", leMarketArticleDto);
            
            articleList.add(map);
        }
        return articleList;
    }

    public Map<String, Object> getArticle(int id){
        leMarketArticleSqlMapper.increaseReadCount(id);

        Map<String, Object> map = new HashMap<>();
        LeMarketArticleDto leMarketArticleDto = leMarketArticleSqlMapper.findArticleById(id);
        LeStudentDto leStudentDto = leEduStudentSqlMapper.findStudentById(leMarketArticleDto.getStudentId());

        map.put("leMarketArticleDto", leMarketArticleDto);
        map.put("leStudentDto", leStudentDto);
        
        return map;
    }


    public void deleteArticle(int id){
        leMarketArticleSqlMapper.deleteArticleById(id);
    }

    public void updateArticle(LeMarketArticleDto leMarketArticleDto){
        leMarketArticleSqlMapper.updateArticleById(leMarketArticleDto);
    }

    // 일반게시글 댓글
    public List<Map<String, Object>> getCommentList(int articleId){
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeMarketCommentDto> leMarketCommentDtoList = leMarketArticleSqlMapper.findCommentByArticleId(articleId);

        for(LeMarketCommentDto leMarketCommentDto : leMarketCommentDtoList){
            LeStudentDto leStudentDto = leEduStudentSqlMapper.findStudentById(leMarketCommentDto.getStudentId());
            Map<String, Object> map = new HashMap<>();

            map.put("leMarketCommentDto", leMarketCommentDto);
            map.put("leStudentDto", leStudentDto);
            dataList.add(map);
        }
        return dataList;
    }

    public void writeComment(LeMarketCommentDto leMarketCommentDto){
        leMarketArticleSqlMapper.writeComment(leMarketCommentDto);
    }

    public void deleteCommentById(int id){
        leMarketArticleSqlMapper.deleteCommentById(id);
    }

    public void updateCommentById(LeMarketCommentDto leMarketCommentDto){
        leMarketArticleSqlMapper.updateCommentById(leMarketCommentDto);
    }

    public LeMarketCommentDto findCommentById(int id){
        return leMarketArticleSqlMapper.findCommentById(id);
    }

    public Map<String, Object> getComment(int id){
        Map<String, Object> map = new HashMap<>();
        LeMarketCommentDto leMarketCommentDto = leMarketArticleSqlMapper.findCommentById(id);
        LeStudentDto leStudentDto = leEduStudentSqlMapper.findStudentById(leMarketCommentDto.getStudentId());
        LeMarketArticleDto leMarketArticleDto = leMarketArticleSqlMapper.findArticleById(leMarketCommentDto.getArticleId());

        map.put("leMarketArticleDto", leMarketArticleDto);
        map.put("leMarketCommentDto", leMarketCommentDto);
        map.put("leStudentDto", leStudentDto);

        return map;
    }

    // // session
    // public LeStudentDto getStudent getStudentByExRelationId(int exRelationId){
    //     return leEduStudentSqlMapper.
    // }

    // 사진첨부n

}
