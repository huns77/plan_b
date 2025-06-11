package com.choongang.univ.internship.group.recruit.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.group.dto.GroupDto;

@Mapper
public interface GroupSqlMapper {

    //모집글 생성
    public GroupDto createRecruitArticle(GroupDto groupDto);

    //정보 다 찾아
    public List<GroupDto> findAll();

    public int showCommentCountAtRecruitList (int groupId);


}
