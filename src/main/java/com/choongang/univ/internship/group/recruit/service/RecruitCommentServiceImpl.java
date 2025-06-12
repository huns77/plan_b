package com.choongang.univ.internship.group.recruit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.group.dto.CommentDto;
import com.choongang.univ.internship.group.recruit.mapper.RecruitCommentSqlMapper;

@Service
public class RecruitCommentServiceImpl {
    
    @Autowired
    private RecruitCommentSqlMapper recruitCommentSqlMapper;

    public void writeComment(CommentDto commentDto) {
        recruitCommentSqlMapper.createComment(commentDto); 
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
