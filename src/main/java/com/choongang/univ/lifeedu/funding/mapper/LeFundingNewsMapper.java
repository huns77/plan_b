package com.choongang.univ.lifeedu.funding.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.lifeedu.funding.dto.LeFundingNewsDto;


@Mapper
public interface LeFundingNewsMapper {

     // 새소식 등록
    public void insertNews(LeFundingNewsDto newsDto);

    // 특정 펀딩의 새소식 목록 조회
    public List<LeFundingNewsDto> selectNewsListByFundingId(int fundingId);

    // 특정 새소식 상세 조회
    public LeFundingNewsDto selectNewsById(int newsId);

    // 새소식 수정
    public void updateNews(LeFundingNewsDto newsDto);

    // 새소식 삭제
    public void deleteNewsById(int newsId);
}
