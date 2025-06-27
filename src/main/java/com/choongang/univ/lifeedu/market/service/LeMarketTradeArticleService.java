package com.choongang.univ.lifeedu.market.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;

import com.choongang.univ.lifeedu.market.dto.LeMarketCommentDto;
import com.choongang.univ.lifeedu.market.dto.LeMarketTradeImageDto;
import net.coobird.thumbnailator.Thumbnails;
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

    public void createArticle(LeMarketTradeArticleDto leMarketTradeArticleDto, List<LeMarketTradeImageDto> leMarketTradeImageDtoList){
        leMarketTradeArticleSqlMapper.createTradeArticle(leMarketTradeArticleDto);

        for(LeMarketTradeImageDto leMarketTradeImageDto:leMarketTradeImageDtoList){
            leMarketTradeImageDto.setArticleId(leMarketTradeArticleDto.getId());
            leMarketTradeArticleSqlMapper.createArticleImage(leMarketTradeImageDto);
        }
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

    // 글번호로 이미지 찾아오기
    public Map<String, Object> findAllArticleImages(int id){
        leMarketTradeArticleSqlMapper.increaseReadCount(id);

        Map<String, Object> map = new HashMap<>();
        LeMarketTradeArticleDto leMarketTradeArticleDto = leMarketTradeArticleSqlMapper.findTradeArticleById(id);

        LeStudentDto leStudentDto = leEduStudentSqlMapper.findStudentById(leMarketTradeArticleDto.getStudentId());

        List<LeMarketTradeImageDto> imageDtoList = leMarketTradeArticleSqlMapper.findAllArticleImages(id);

        System.out.println("imageDtoList is null? → " + (imageDtoList == null));
        System.out.println("imageDtoList size → " + (imageDtoList != null ? imageDtoList.size() : 0));


        map.put("leMarketTradeImageDtoList", imageDtoList);
        map.put("leStudentDto", leStudentDto);
        map.put("leMarketTradeArticleDto", leMarketTradeArticleDto);

        return map;
    }

    public void deleteArticle(int id){
        leMarketTradeArticleSqlMapper.deleteArticleById(id);
    }

    public void updateArticle(LeMarketTradeArticleDto leMarketTradeArticleDto){
        leMarketTradeArticleSqlMapper.updateArticleById(leMarketTradeArticleDto);
    }

    public LeMarketTradeImageDto saveImage(byte[] buffer, String originalFilename){
        String uploadRootPath = "C:/uploadFiles/";

        String uuid = UUID.randomUUID().toString();
        long currentTime = System.currentTimeMillis();

        String filename = uuid + "_" + currentTime;

        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        filename += ext;

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd/");
        String todayPath = simpleDateFormat.format(new Date());

        File fileTodayPath = new File(uploadRootPath + todayPath);

        if(!fileTodayPath.exists()){
            fileTodayPath.mkdirs();
        }

        ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer);

        try{
            Thumbnails.of(inputStream)
                    .scale(1.0)
                    .toFile(uploadRootPath + todayPath + filename);
        }catch(Exception e){
            e.printStackTrace();
        }

        LeMarketTradeImageDto leMarketTradeImageDto = new LeMarketTradeImageDto();
        leMarketTradeImageDto.setLocation(todayPath + filename);
        leMarketTradeImageDto.setOriginalFilename(originalFilename);

        return leMarketTradeImageDto;
    }


    // 댓글
    public List<Map<String, Object>> getLeMarketCommentList(int articleId){
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeMarketCommentDto> commentDtoList = leMarketTradeArticleSqlMapper.findCommentByArticleId(articleId);

        for(LeMarketCommentDto leMarketCommentDto : commentDtoList){
            LeStudentDto leStudentDto = leEduStudentSqlMapper.findStudentById(leMarketCommentDto.getStudentId());
            Map<String, Object> map = new HashMap<>();

            map.put("leStudentDto", leStudentDto);
            map.put("leMarketCommentDto", leMarketCommentDto);
            dataList.add(map);

        }
        return dataList;
    }

    public void writeComment (LeMarketCommentDto leMarketCommentDto){leMarketTradeArticleSqlMapper.writeComment(leMarketCommentDto);}

    public void deleteCommentById (int id){leMarketTradeArticleSqlMapper.deleteCommentById(id);}

    public void updateCommentById(LeMarketCommentDto leMarketCommentDto){leMarketTradeArticleSqlMapper.updateCommentById(leMarketCommentDto);}

    public LeMarketCommentDto getCommentById(int id){return leMarketTradeArticleSqlMapper.findCommentById(id);}

    //수정할 때 불러오는 댓글
    public Map<String, Object> getComment(int id){

        Map<String, Object> map = new HashMap<>();
        LeMarketCommentDto leMarketCommentDto = leMarketTradeArticleSqlMapper.findCommentById(id);
        LeStudentDto leStudentDto = leEduStudentSqlMapper.findStudentById(leMarketCommentDto.getStudentId());
        LeMarketTradeArticleDto leMarketTradeArticleDto = leMarketTradeArticleSqlMapper.findTradeArticleById(leMarketCommentDto.getArticleId());

        map.put("leMarketTradeArticleDto", leMarketTradeArticleDto);
        map.put("leStudentDto", leStudentDto);
        map.put("leMarketCommentDto", leMarketCommentDto);

        return map;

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
