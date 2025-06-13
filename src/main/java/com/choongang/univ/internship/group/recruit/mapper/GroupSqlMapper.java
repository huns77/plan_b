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

    // 모집글 조회수 표기
    public int showCommentCountAtRecruitList (int groupId);

    //특정 유저의 모집글 찾기
    public GroupDto findArticleById (int id);

    //조회수 증가
    public int increaseReadCount (int id);

    //글 삭제해
    public void deleteRecruitArticleById(int id);
    
    //글 수정해
    public void updateRecruitArticleById(GroupDto groupDto);


}
