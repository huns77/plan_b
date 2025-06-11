package com.choongang.univ.internship.group.recruit.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.group.dto.CommentDto;
import com.choongang.univ.internship.group.dto.GroupDto;
import com.choongang.univ.internship.group.recruit.mapper.GroupSqlMapper;
import com.choongang.univ.internship.group.recruit.mapper.PracticeCategorySqlMapper;
import com.choongang.univ.internship.group.recruit.mapper.RecruitCommentSqlMapper;

@Service
public class GroupServiceImpl {
    
    @Autowired
    private GroupSqlMapper groupSqlMapper;
    @Autowired
    private PracticeCategorySqlMapper practiceCategoryMapper;
    @Autowired
    private RecruitCommentSqlMapper recruitCommentMapper;

    // 모집글 작성
    public void writeRecruitArticle(GroupDto groupDto) {
        groupSqlMapper.createRecruitArticle(groupDto);
    }

    // 모집글 리스트 가져오기 (student 때문에 미완)
    public List<Map<String,Object>>getRecruitArticleList() {
        List<Map<String,Object>> recruitArticleList = new ArrayList<>();
        List<GroupDto> groupDtoList = groupSqlMapper.findAll();
        
        for(GroupDto groupDto:groupDtoList) {
            Map<String,Object> map = new HashMap<>();
            int commentCount = groupSqlMapper.showCommentCountAtRecruitList(groupDto.getId());
            map.put("groupDto", groupDto);
            map.put("commentCountValue", commentCount);
            recruitArticleList.add(map);
        }
        return recruitArticleList;

    }    

    // 모집글 정보 가져오는 베이스(student 때문에 미완)
    public Map<String,Object> getRecruitArticle(int id) {
        groupSqlMapper.increaseReadCount(id);
        Map<String,Object> map = new HashMap<>();
        GroupDto groupDto = groupSqlMapper.findArticleById(id);
        
        List<CommentDto> commentDto = recruitCommentMapper.findCommentById(id);
        map.put("groupDto", groupDto);

        map.put("commentDto" , commentDto);
        return map;
    }


}
