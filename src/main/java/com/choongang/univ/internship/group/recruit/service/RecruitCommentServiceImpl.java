package com.choongang.univ.internship.group.recruit.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.group.dto.CommentDto;
import com.choongang.univ.internship.group.recruit.mapper.RecruitCommentSqlMapper;
import com.choongang.univ.internship.group.recruit.mapper.GroupStudentSqlMapper;
import com.choongang.univ.portal.dto.StudentDto;

@Service
public class RecruitCommentServiceImpl {
    
    @Autowired
    private RecruitCommentSqlMapper recruitCommentSqlMapper;

    @Autowired
    private GroupStudentSqlMapper groupStudentSqlMapper;

    public void writeComment(CommentDto commentDto) {
        recruitCommentSqlMapper.createComment(commentDto); 
    }

    public List<Map<String, Object>> getCommentListWithStudent(int groupId) {
        List<CommentDto> commentList = recruitCommentSqlMapper.findCommentByGroupId(groupId);
        
        List<Map<String, Object>> resultList = new ArrayList<>();

        for (CommentDto comment : commentList) {
            StudentDto student = groupStudentSqlMapper.getStudentInfoById(comment.getStudentId());
            Map<String, Object> map = new HashMap<>();
            map.put("comment", comment);
            map.put("student", student);
            resultList.add(map);
        }
        return resultList;
    } 

    public void deleteComment(int id) {
        recruitCommentSqlMapper.deleteCommentById(id);
    }

    public CommentDto getComment(int id) {
        CommentDto commentDto = recruitCommentSqlMapper.findCommentById(id);
        return commentDto;
    }
    
    public void editComment(CommentDto commentDto) {
        recruitCommentSqlMapper.editCommentByDto(commentDto);
    }

}
