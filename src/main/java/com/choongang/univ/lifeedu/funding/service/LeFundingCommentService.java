package com.choongang.univ.lifeedu.funding.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingCommentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingCommentMapper;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingMapper;

@Service
public class LeFundingCommentService {

    @Autowired
    private LeFundingCommentMapper leFundingCommentMapper;
    @Autowired
    private LeFundingMapper leFundingMapper;


    // 응원 댓글 등록
    public int insertFundingComment(LeFundingCommentDto leFundingCommentDto){
        return leFundingCommentMapper.insertFundingComment(leFundingCommentDto);
    }

    // 특정 펀딩의 응원 댓글 리스트 가져오기
    public List<Map<String, Object>> getFundingComments(int fundingId) {
        List<Map<String, Object>> dataList = new ArrayList<>();
        List<LeFundingCommentDto> commentList = leFundingCommentMapper.selectFundingCommentsByFundingId(fundingId);

        for(LeFundingCommentDto leFundingCommentDto : commentList) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", leFundingCommentDto.getId());
            map.put("fundingId", leFundingCommentDto.getFundingId());
            map.put("studentId", leFundingCommentDto.getStudentId());
            map.put("content", leFundingCommentDto.getContent());
            map.put("createdAt", leFundingCommentDto.getCreatedAt());
            
             // LeFundingMapper 통해 studentName 가져오기
            LeStudentDto student = leFundingMapper.findUserById(leFundingCommentDto.getStudentId());
            map.put("studentName", student != null ? student.getName() : "알 수 없음");

            dataList.add(map);
        }
        return dataList;
    }

    // 마이페이지 댓글 리스트 가져오기
    public List<Map<String, Object>> getMyFundingComments (int relationId){
        List<Map<String, Object>> dataList = new ArrayList<>();
        List<LeFundingCommentDto> commentList = leFundingCommentMapper.selectMyFundingComments(relationId);
        
        for(LeFundingCommentDto leFundingCommentDto : commentList) {
            System.out.println("🟡 댓글 ID: " + leFundingCommentDto.getId());
            System.out.println("🔵 댓글의 fundingId: " + leFundingCommentDto.getFundingId());
            Map<String, Object> map = new HashMap<>();
            map.put("id", leFundingCommentDto.getId());
            map.put("fundingId", leFundingCommentDto.getFundingId());
            map.put("studentId", leFundingCommentDto.getStudentId());
            map.put("content", leFundingCommentDto.getContent());
            map.put("createdAt", leFundingCommentDto.getCreatedAt());

            LeFundingDto title = leFundingMapper.selectFundingDetailById(leFundingCommentDto.getFundingId());
            System.out.println("🟢 selectFundingDetailById 결과: " + (title != null ? title.getTitle() : "null"));
            map.put("title", title != null ? title.getTitle() : "삭제된 펀딩");
            dataList.add(map);
        }
        return dataList;
    }

    // 응원 댓글 수정
    public int updateFundingComment(LeFundingCommentDto leFundingCommentDto){
        return leFundingCommentMapper.updateFundingComment(leFundingCommentDto);
    }

    // 응원 댓글 삭제
    public int deleteFundingComment(int id){
        return leFundingCommentMapper.deleteFundingComment(id);
    }

    // 댓글 수정용 불러오기
    public LeFundingCommentDto getFundingCommentById(int id) {
        return leFundingCommentMapper.selectFundingCommentById(id);
    }
}
