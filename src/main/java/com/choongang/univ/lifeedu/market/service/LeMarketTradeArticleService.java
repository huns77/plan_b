package com.choongang.univ.lifeedu.market.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.mapper.LeEduStudentSqlMapper;
import com.choongang.univ.lifeedu.market.dto.LeMarketTradeArticleDto;
import com.choongang.univ.lifeedu.market.mapper.LeMarketTradeArticleSqlMapper;
import com.choongang.univ.portal.dto.ExRelationDto;

@Service
public class LeMarketTradeArticleService {

    // 판매게시글
    @Autowired
    private LeMarketTradeArticleSqlMapper leMarketTradeArticleSqlMapper;

    @Autowired
    private LeEduStudentSqlMapper leEduStudentSqlMapper;

    // 승원님
    // public LeStudentDto getStudent(ExRelationDto exRelationDto) {
    //     LeStudentDto leStudentDto = leEduStudentSqlMapper.findStudentById(exRelationDto.getId());
    //     return leStudentDto;
    // }

    public void createArticle(LeMarketTradeArticleDto leMarketTradeArticleDto){
        leMarketTradeArticleSqlMapper.createTradeArticle(leMarketTradeArticleDto);
    }

    public List<Map<String, Object>> getArticleList(){

        List<Map<String, Object>> articleList = new ArrayList<>();

        List<LeMarketTradeArticleDto> articleDtoList = leMarketTradeArticleSqlMapper.findAllTradeArticles();

        for(LeMarketTradeArticleDto leMarketTradeArticleDto : articleDtoList){
            Map<String, Object> map = new HashMap<>();
            LeStudentDto leStudentDto = leEduStudentSqlMapper.findStudentById(leMarketTradeArticleDto.getStudentId());
            map.put("leStudentDto", leStudentDto);
            map.put("leMarketTradeArticleDto", leMarketTradeArticleDto);
            
            articleList.add(map);
        }
        return articleList;
    }

    public Map<String, Object> getArticle(int id){
        leMarketTradeArticleSqlMapper.increaseReadCount(id);

        Map<String, Object> map = new HashMap<>();
        LeMarketTradeArticleDto leMarketTradeArticleDto = leMarketTradeArticleSqlMapper.findTradeArticleById(id);

        System.out.println("조회수 확인: " + leMarketTradeArticleDto.getReadCount());


        LeStudentDto leStudentDto = leEduStudentSqlMapper.findStudentById(leMarketTradeArticleDto.getStudentId());

        map.put("leMarketTradeArticleDto", leMarketTradeArticleDto);
        map.put("leStudentDto", leStudentDto);
        
        return map;
    }


    public void deleteArticle(int id){
        leMarketTradeArticleSqlMapper.deleteArticleById(id);
    }

    public void updateArticle(LeMarketTradeArticleDto leMarketTradeArticleDto){
        leMarketTradeArticleSqlMapper.updateArticleById(leMarketTradeArticleDto);
    }
    
        // 최신순
        // 가격 높은순
        // 가격 낮은순

    // 판매글 검색
        // 상품명
        // 내용
        // 판매중
        // 판매완료

    // 판매 사진첨부

    // 찜

        // 찜 목록

        // 찜 삭제

    
    // 쪽지

        // 쪽지삭제
}
