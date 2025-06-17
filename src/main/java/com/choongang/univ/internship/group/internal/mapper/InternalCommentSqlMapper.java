package com.choongang.univ.internship.group.internal.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.group.dto.GroupPrivateCommentDto;

@Mapper
public interface InternalCommentSqlMapper {

        // 그룹 게시글 댓글 찾기
    public List<GroupPrivateCommentDto> findCommentByIdList(int groupId);

    public List<GroupPrivateCommentDto> findCommentByGroupPrivateBoardId(int groupPrivateBoardId);

    public void createComment(GroupPrivateCommentDto groupPrivateCommentDto);

    public void deleteCommentById(int id);

    public void editCommentByDto(GroupPrivateCommentDto groupPrivateCommentDto);

    public GroupPrivateCommentDto findCommentById(int id);

    
}
