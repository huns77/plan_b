package com.choongang.univ.internship.group.recruit.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.group.dto.GroupDto;
import com.choongang.univ.portal.dto.StudentDto;

@Mapper
public interface GroupSqlMapper {

    //모집글 생성
    public int createRecruitArticle(GroupDto groupDto);

    // 페이징된 모집글 목록
    public List<GroupDto> findPaging(@Param("offset") int offset, @Param("pageSize") int pageSize);

    // 전체 글 개수(총 게시글 수)
    public int getTotalCount();

    //정보 다 찾아
    public List<GroupDto> findAll();

    //학생 정보 찾아
    public StudentDto findStudentById(@Param("id") int studentId);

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

    //그룹 정보 가져오기
    public Map<String,Object> findGroupInfoById(int groupId);
}


