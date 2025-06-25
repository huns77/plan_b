package com.choongang.univ.lifeedu.funding.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingQnaDto;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingMapper;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingQnaMapper;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;

@Service
public class LeFundingQnaService {

    @Autowired
    public LeFundingQnaMapper leFundingQnaMapper;

    @Autowired
    public LeFundingMapper leFundingMapper;

    /** ✅ Q1. 특정 펀딩의 Q&A 전체 조회 (질문 + 답변 + 작성자 이름 포함) */
   public List<Map<String, Object>> getQnaListByFundingId(int fundingId) {
    List<Map<String, Object>> dataList = new ArrayList<>();
    List<LeFundingQnaDto> qnaList = leFundingQnaMapper.findQnaByFundingId(fundingId);

        for (LeFundingQnaDto leFundingQnaDto : qnaList) {
            Map<String, Object> map = new HashMap<>();
            map.put("qnaId", leFundingQnaDto.getId());
            map.put("fundingId", leFundingQnaDto.getFundingId());
            map.put("studentId", leFundingQnaDto.getStudentId());
            map.put("question", leFundingQnaDto.getQuestion());
            map.put("answer", leFundingQnaDto.getAnswer());
            map.put("createdAt", leFundingQnaDto.getCreatedAt());
            map.put("isAnswerDeleted", leFundingQnaDto.isAnswerDeleted());
             // LeFundingMapper 통해 studentName 가져오기
            LeStudentDto student = leFundingMapper.findUserById(leFundingQnaDto.getStudentId());
            map.put("studentName", student != null ? student.getName() : "알 수 없음");

        dataList.add(map);
        }

        return dataList;
    }

    //내가 작성한 Q&A
     // 마이페이지 댓글 리스트 가져오기
    public List<Map<String, Object>> getMyFundingQna (int relationId){
        List<Map<String, Object>> dataList = new ArrayList<>();
        List<LeFundingQnaDto> qnaList = leFundingQnaMapper.selectMyFundingQna(relationId);

        for(LeFundingQnaDto leFundingQnaDto : qnaList) {
            Map<String, Object> map = new HashMap<>();
            map.put("qnaId", leFundingQnaDto.getId());
            map.put("fundingId", leFundingQnaDto.getFundingId());
            map.put("studentId", leFundingQnaDto.getStudentId());
            map.put("question", leFundingQnaDto.getQuestion());
            map.put("answer", leFundingQnaDto.getAnswer());
            map.put("createdAt", leFundingQnaDto.getCreatedAt());
            map.put("isAnswerDeleted", leFundingQnaDto.isAnswerDeleted());

            LeFundingDto title = leFundingMapper.selectFundingDetailById(leFundingQnaDto.getFundingId());
            map.put("title", title != null ? title.getTitle() : "삭제된 펀딩");
            dataList.add(map);
        }
        return dataList;
    }

    

    /** ✅ Q2. Q&A 질문 작성 */
    public void insertQnaQuestion(LeFundingQnaDto leFundingQnaDto) {
        leFundingQnaMapper.insertQnaQuestion(leFundingQnaDto);
    }

    /** ✅ Q3. Q&A 답변 작성 */
    public void insertQnaAnswer(LeFundingQnaDto leFundingQnaDto) {
        leFundingQnaMapper.insertQnaAnswer(leFundingQnaDto);
    }

    /** ✅ Q4. Q&A 질문 수정 */
    public void updateQnaQuestion(LeFundingQnaDto leFundingQnaDto) {
        leFundingQnaMapper.updateQnaQuestion(leFundingQnaDto);
    }

    /** ✅ Q5. Q&A 답변 수정 */
    public void updateQnaAnswer(LeFundingQnaDto leFundingQnaDto) {
        leFundingQnaMapper.updateQnaAnswer(leFundingQnaDto);
    }

    /** ✅ Q6. Q&A 질문 삭제 */
    public void deleteQnaQuestion(int id) {
        leFundingQnaMapper.deleteQnaQuestion(id);
    }

    /** ✅ Q7. Q&A 답변 삭제 (isAnswerDeleted=true) */
    public void deleteQnaAnswer(int id) {
        leFundingQnaMapper.deleteQnaAnswer(id);
    }

    /** ✅ Q8. 단건 Q&A 조회 */
    public Map<String, Object> getQnaById(int id) {
        return leFundingQnaMapper.selectQnaById(id);
    }
}
