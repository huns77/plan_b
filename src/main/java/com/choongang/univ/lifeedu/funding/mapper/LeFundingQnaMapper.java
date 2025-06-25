package com.choongang.univ.lifeedu.funding.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.lifeedu.funding.dto.LeFundingQnaDto;

@Mapper
public interface LeFundingQnaMapper {

    /** ✅ Q1. 펀딩 Q&A 리스트 조회 (펀딩 ID로 전체) */
    public List<LeFundingQnaDto> findQnaByFundingId(int fundingId);

    /** ✅ Q2. 펀딩 Q&A 질문 작성 (insert) */
    public void insertQnaQuestion(LeFundingQnaDto dto);

    /** ✅ Q3. 펀딩 Q&A 답변 등록 (답변 입력) */
    public void insertQnaAnswer(LeFundingQnaDto dto);

    /** ✅ Q4. 펀딩 Q&A 질문 내용 수정 */
    public void updateQnaQuestion(LeFundingQnaDto dto);

    /** ✅ Q5. 펀딩 Q&A 질문 삭제 */
    public void deleteQnaQuestion(int id);

    /** ✅ Q6. 펀딩 Q&A 답변 수정 */
    public void updateQnaAnswer(LeFundingQnaDto dto);

    /** ✅ Q7. 펀딩 Q&A 답변 삭제 처리 (is_answer_deleted = true) */
    public void deleteQnaAnswer(int id);

    /** ✅ Q8. 펀딩 Q&A 단건 조회 (id로) */
    public Map<String, Object> selectQnaById(int id);

    //내가 작성한 Q&A
    public List<LeFundingQnaDto> selectMyFundingQna(int relationId);
}
