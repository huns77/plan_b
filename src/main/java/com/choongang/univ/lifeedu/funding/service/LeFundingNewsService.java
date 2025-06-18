package com.choongang.univ.lifeedu.funding.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingNewsDto;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingMapper;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingNewsMapper;

@Service
public class LeFundingNewsService {

    @Autowired
    private LeFundingNewsMapper leFundingNewsMapper;
    @Autowired
    private LeFundingMapper leFundingMapper;

    // 새소식 등록
    public void addNews(LeFundingNewsDto newsDto) {
        leFundingNewsMapper.insertNews(newsDto);
    }

    // 특정 펀딩의 새소식 목록 조회
    public List<Map<String, Object>> getNewsListByFundingId(int fundingId) {
        List<Map<String, Object>> dataList = new ArrayList<>();
        List<LeFundingNewsDto> leFundingNewsList = leFundingNewsMapper.selectNewsListByFundingId(fundingId);

        for(LeFundingNewsDto leFundingNewsDto : leFundingNewsList){
            Map<String, Object> map = new HashMap<>();
              // 1. 펀딩 ID로 펀딩 가져오기
            LeFundingDto fundingDto = leFundingMapper.selectFundingDetailById(leFundingNewsDto.getFundingId());
        
            // 2. 펀딩에 연결된 학생 정보 가져오기
            LeStudentDto studentDto = leFundingMapper.findUserById(fundingDto.getStudentId());

            // 3. Map 구성
            map.put("leFundingNewsDto", leFundingNewsDto);
            map.put("studentDto", studentDto);
            dataList.add(map);
        }

        return dataList;
}

    // 특정 새소식 상세 조회
    public LeFundingNewsDto getNewsById(int newsId) {
        return leFundingNewsMapper.selectNewsById(newsId);
    }

    // 새소식 수정
    public void updateNews(LeFundingNewsDto newsDto) {
        leFundingNewsMapper.updateNews(newsDto);
    }

    // 새소식 삭제
    public void deleteNewsById(int newsId) {
        leFundingNewsMapper.deleteNewsById(newsId);
    }
}
