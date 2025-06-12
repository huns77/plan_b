package com.choongang.univ.barrierfree.linku.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;

@Mapper
public interface LinkuSqlMapper {

    public void createNickname(LinkuStudentDto linkuStudentDto);

    // 1. 학생 ID로 장애학생 ID 가져오기
    Integer selectDisabledStudentIdByStudentId(int findStdId);

    // 2. 닉네임 등록
    public void insertLinkuNickname(LinkuStudentDto linkuStudentDto);



}
