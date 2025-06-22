package com.choongang.univ.internship.group.internal.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.group.dto.GroupPrivateBoardDto;
import com.choongang.univ.portal.dto.StudentDto;

@Mapper
public interface InternalBoardSqlMapper {


    //
    public List<GroupPrivateBoardDto> findArticleByGroupId(int groupId);

    public List<GroupPrivateBoardDto> findAll();

    public List<GroupPrivateBoardDto> findPagingByGroupId(
        @Param("groupId") int groupId,
        @Param("offset") int offset,
        @Param("pageSize") int pageSize
    );

    public int countArticleByGroupId(@Param("groupId") int groupId);

    public int createGroupArticle(GroupPrivateBoardDto groupPrivateBoardDto);

    public int showCommentCountAtGroupList (int groupId);

    public StudentDto findStudentById(@Param("id") int studentId);

    public int increaseReadCount (int id);

    public GroupPrivateBoardDto findArticleById (int id);

    public void deleteGroupArticleById(int id);

    public void updateGroupArticleById (GroupPrivateBoardDto groupPrivateBoardDto);

    public List<Map<String, Object>> findLatestPostsByGroupId(int groupId);

    




}
