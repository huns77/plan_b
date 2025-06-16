package com.choongang.univ.barrierfree.linku.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.barrierfree.linku.dto.LinkuArticleDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuCategoryDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;

@Mapper
public interface LinkuSqlMapper {

    public void createNickname(LinkuStudentDto linkuStudentDto);

    // 학생 ID로 장애학생 ID 가져오기
    Integer selectDisabledStudentIdByStudentId(int findStdId);

    // 닉네임 등록
    public void insertLinkuNickname(LinkuStudentDto linkuStudentDto);

    // 글쓰기 등록
    public void createArticle(LinkuArticleDto linkuArticleDto);

    // 카테고리 조회
    List<LinkuCategoryDto> selectAllCategory();

    // 글조회
    public List<LinkuArticleDto> findAll();

    // 학생아이디찾기
    public LinkuStudentDto findStudentById(int id);

    // 특정 글찾기
    public LinkuArticleDto findLinkuArticleDto(int id);

    // 특정글 조회수 증가
    public void increaseReadCount(int id);



}
