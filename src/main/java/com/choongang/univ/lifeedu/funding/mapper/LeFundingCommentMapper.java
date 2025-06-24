package com.choongang.univ.lifeedu.funding.mapper;

import com.choongang.univ.lifeedu.funding.dto.LeFundingCommentDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface LeFundingCommentMapper {

    // 1. 응원 댓글 등록
    public int insertFundingComment(LeFundingCommentDto dto);

    // 2. 특정 펀딩 응원 댓글 리스트 조회 (이름, 내용, 생성일)
    public List<LeFundingCommentDto> selectFundingCommentsByFundingId(@Param("fundingId") int fundingId);

    // 3. 응원 댓글 수정
    public int updateFundingComment(LeFundingCommentDto dto);

    // 4. 응원 댓글 삭제
    public int deleteFundingComment(@Param("id") int id);

    // 5. 특정 댓글 단건 조회 (수정용 내용 불러오기)
    public LeFundingCommentDto selectFundingCommentById(@Param("id") int id);

    // 6. 마이페이지용 댓글 조회
    public List<LeFundingCommentDto> selectMyFundingComments(@Param("relationId") int relationId);
}
