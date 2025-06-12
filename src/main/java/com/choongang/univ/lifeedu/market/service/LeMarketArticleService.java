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
import com.choongang.univ.lifeedu.market.mapper.LeMarketArticleSqlMapper;

@Service
public class LeMarketArticleService {

    @Autowired
    private LeMarketArticleSqlMapper leMarketArticleSqlMapper;

    @Autowired
    private LeEduStudentSqlMapper leEduStudentSqlMapper;

    public void createArticle(LeMarketArticleDto leMarketArticleDto){
        leMarketArticleSqlMapper.createArticle(leMarketArticleDto);
    }

    public List<Map<String, Object>> getArticleListByBoardCategory(String boardCategory){

        List<Map<String, Object>> articleList = new ArrayList<>();

        List<LeMarketArticleDto> articleDtoList = leMarketArticleSqlMapper.findAllByBoardCategory(boardCategory);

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

    // 일반게시글

        // 게시글 최신순
        
        // 게시글 조회수


    // 일반게시글 댓글

    // 사진첨부

}
