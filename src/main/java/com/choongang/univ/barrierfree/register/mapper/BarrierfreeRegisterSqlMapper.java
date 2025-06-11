package com.choongang.univ.barrierfree.register.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityInfoDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;

@Mapper
public interface BarrierfreeRegisterSqlMapper {

    public void createDisabilityStudent(BfRegisterDisabilityStudentDto disabilityStudentDto);

    public void createDisabilityInfo(BfRegisterDisabilityInfoDto disabilityInfoDto);

    public BfRegisterDisabilityStudentDto findDisabilityStudentByFindStdId(int findStdId);




}
