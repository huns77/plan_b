package com.choongang.univ.barrierfree.consult.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.barrierfree.consult.dto.CounselorTypeDto;

@Mapper
public interface consultSqlMapper {

    //취미관련
    public List<CounselorTypeDto> selectType();
}
