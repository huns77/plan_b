package com.choongang.univ.lifeedu.funding.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;

@Mapper
public interface LeFundingMapper {
    // 학생 정보 가져오기
    public LeStudentDto findUserById(int id);


}
