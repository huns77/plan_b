package com.choongang.univ.barrierfree.register.mapper;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.barrierfree.register.dto.BfRegisterAskHelperDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityInfoDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterHelperStudentDto;
import com.choongang.univ.portal.dto.SemesterDto;

@Mapper
public interface BarrierfreeRegisterSqlMapper {

    public void createDisabilityStudent(BfRegisterDisabilityStudentDto disabilityStudentDto);

    public void createDisabilityInfo(BfRegisterDisabilityInfoDto disabilityInfoDto);

    public BfRegisterDisabilityStudentDto findDisabilityStudentByFindStdId(int findStdId);

    public void createAskHelper(BfRegisterAskHelperDto askHelperDto);

    public SemesterDto findNextSemester(LocalDateTime now);

    public BfRegisterAskHelperDto findAskHelperByDsId(@Param("dsId") int dsId, @Param("semesterId") int semesterId);

    public void createHelperStudent(BfRegisterHelperStudentDto helperStudentDto);

    public BfRegisterHelperStudentDto findHelperStudentBySemesterId(@Param("findStdId") int findStdId, @Param("semesterId") int semesterId);






}
