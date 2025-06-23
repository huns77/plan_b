package com.choongang.univ.lifeedu.funding.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.lifeedu.funding.dto.LeFundingNewsDto;


@Mapper
public interface LeFundingNewsMapper {

     // 새소식 등록
    public void insertNews(LeFundingNewsDto leFundingNewsDto);

    // 특정 펀딩의 새소식 조회
    public List<LeFundingNewsDto> selectNewsListByFundingId(int fundingId);

    // 새소식 수정
    public void updateNews(LeFundingNewsDto leFundingNewsDto);

    // 새소식 삭제
    public void deleteNewsById(int id);
}
