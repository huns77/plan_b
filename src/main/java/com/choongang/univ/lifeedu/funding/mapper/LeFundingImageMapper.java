package com.choongang.univ.lifeedu.funding.mapper;

import java.util.List;
import com.choongang.univ.lifeedu.funding.dto.LeFundingImageDto;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LeFundingImageMapper {
    // 1. 이미지 업로드
    public void insertFundingImage(LeFundingImageDto fundingImageDto);

    // 2. 특정 펀딩의 이미지 리스트 조회
    public List<LeFundingImageDto> selectFundingImagesByFundingId(@Param("fundingId") int fundingId);

    // 3. 단일 이미지 조회
    public LeFundingImageDto selectFundingImageById(@Param("imageId") int imageId);

    // 4. 이미지 삭제
    public int deleteFundingImageById(@Param("imageId") int imageId);
}
