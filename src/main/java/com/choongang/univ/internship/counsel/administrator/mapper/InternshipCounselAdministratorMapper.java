package com.choongang.univ.internship.counsel.administrator.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.counsel.dto.InternshipCounselScheduleDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselTimeDto;

@Mapper
public interface InternshipCounselAdministratorMapper {

public void resisterCounselSchedule(InternshipCounselScheduleDto internshipCounselScheduleDto);

public List<InternshipCounselScheduleDto> findAdministratorScheduleByAdministratorId(int administratorId);

public void deleteCounselSchedule(int administratorId);

public List<InternshipCounselScheduleDto> availableAllTime();

public void resisterCounselTime(InternshipCounselTimeDto internshipCounselTimeDto);

public List<InternshipCounselTimeDto> allCounselTime();

public InternshipCounselTimeDto findCounselTimeByCounselTimeId(int counselTimeId);
}
