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
    public void addNews(LeFundingNewsDto leFundingNewsDtoNewsDto) {
        leFundingNewsMapper.insertNews(leFundingNewsDtoNewsDto);
    }

    // 특정 펀딩의 새소식 목록 조회
    public List<Map<String, Object>> getNewsListByFundingId(int fundingId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        // ✅ 공통 펀딩 및 학생 정보 한 번만 조회
        LeFundingDto fundingDto = leFundingMapper.selectFundingDetailById(fundingId);
        LeStudentDto studentDto = leFundingMapper.findUserById(fundingDto.getStudentId());

        // ✅ 새소식 목록 가져오기
        List<LeFundingNewsDto> leFundingNewsList = leFundingNewsMapper.selectNewsListByFundingId(fundingId);

        for (LeFundingNewsDto leFundingNewsDto : leFundingNewsList) {
            Map<String, Object> map = new HashMap<>();
            map.put("leFundingNewsDto", leFundingNewsDto);
            map.put("studentDto", studentDto);
            dataList.add(map);
        }

        return dataList;
    }

    // 새소식 수정
    public void updateNews(LeFundingNewsDto leFundingNewsDto) {
        leFundingNewsMapper.updateNews(leFundingNewsDto);
    }

    // 새소식 삭제
    public void deleteNewsById(int id) {
        leFundingNewsMapper.deleteNewsById(id);
    }
}
