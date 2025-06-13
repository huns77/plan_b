package com.choongang.univ.barrierfree.consult.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.barrierfree.consult.dto.CounselorDto;
import com.choongang.univ.barrierfree.consult.dto.CounselorTypeDto;
import com.choongang.univ.barrierfree.consult.dto.EducationDto;
import com.choongang.univ.barrierfree.consult.dto.ExperienceDto;
import com.choongang.univ.barrierfree.consult.dto.RealScheduleDto;

@Mapper
public interface consultSqlMapper {
    // 상담사 관련
    public void createCounselor(CounselorDto counselorDto);

    public void createdCounselorEdu(EducationDto educationDto);

    public void createCounselorExp(ExperienceDto experienceDto);

    public List<CounselorDto> findAllCounselor();

    // 취미관련
    public List<CounselorTypeDto> selectType();

    public CounselorTypeDto findTypeById(int id);

    // 상담사선택
    public List<CounselorDto> selectName();

    public CounselorDto choseCounselor(int id);

    public ExperienceDto findCounselorExperience(int id);

    public EducationDto findCounselorEdu(int id);

    // 시간 등록
    public void createSingle(RealScheduleDto RealScheduleDto);

}
