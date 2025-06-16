package com.choongang.univ.internship.group.recruit.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.group.dto.CommentDto;

@Mapper
public interface RecruitCommentSqlMapper {

    public List<CommentDto> findCommentByIdList(int groupId);
    
    public List<CommentDto> findCommentByGroupId(int groupId);

    public void createComment(CommentDto commentDto);
    
    public void deleteCommentById(int id);

    public CommentDto editCommentByDto(CommentDto commentDto);

    public CommentDto findCommentById(int id);

}
