package com.choongang.univ.internship.counsel.administrator.mapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.counsel.dto.InternshipChoiceCounselPlaceDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselChangeReasonDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselPlaceDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselPlaceImageDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselReportDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselResultDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselReviewDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselScheduleDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselTimeDto;
import com.choongang.univ.portal.dto.AdministrationDto;

@Mapper
public interface InternshipCounselAdministratorMapper {

public void resisterCounselSchedule(InternshipCounselScheduleDto internshipCounselScheduleDto);

public List<InternshipCounselScheduleDto> findAdministratorScheduleByAdministratorId(@Param("administratorId")int administratorId,@Param("startDate") LocalDate startDate);

public void deleteCounselSchedule(@Param("administratorId") int administratorId,@Param("startDate") LocalDate startDate);

public List<InternshipCounselScheduleDto> availableAllTime();

public void resisterCounselTime(InternshipCounselTimeDto internshipCounselTimeDto);

public List<InternshipCounselTimeDto> allCounselTime();

public InternshipCounselTimeDto findCounselTimeByCounselTimeId(int counselTimeId);

public InternshipCounselChangeReasonDto findCancelReasonByCancelId(int counselId);

public List<InternshipCounselScheduleDto> findAdministratorScheduleByAdministratorIdAndStartDate(@Param("administratorId") int administratorId,@Param("startDate") LocalDate startDate);

public int registerCounselPlace(InternshipCounselPlaceDto internshipCounselPlaceDto);

public void registerplaceImage(InternshipCounselPlaceImageDto internshipCounselPlaceImageDto);

public List<InternshipCounselPlaceDto> allplace();

public void deletePlaceimageByPlaceId(int placeId);

public void updateCounselPlace(InternshipCounselPlaceDto internshipCounselPlaceDto);
public void updateCounselPlace1(InternshipCounselPlaceDto internshipCounselPlaceDto);
public void deletePlace(int placeId);
public List<InternshipCounselPlaceDto> findCounselPlaceList(int counselTimeId);
public void registerChoicePlace(InternshipChoiceCounselPlaceDto internshipChoiceCounselPlaceDto);
public void updateCounselSuccess(int counselId );
public void registerChoiceReason(InternshipCounselChangeReasonDto internshipCounselChangeReasonDto);
public InternshipCounselPlaceDto findCounselPlaceByCounselId(int counselId);
public List<Map<String,Object>> findSeminar(int studentId);
public List<Map<String,Object>> findIsp(int studentId);
public Integer countExistingCounselTime(InternshipCounselTimeDto dto);

public List<AdministrationDto> findcounselAdminList();
public void updateChoiceCounselPlaceByCounselId(@Param("counselId") int counselId,@Param("placeId") int placeId);
public void updateIspCounselTimeByCounselId(@Param("counselId") int counselId,@Param("administratorId") int administratorId);
public void registerResult(@Param("counselId") int counselId , @Param("content") String content);
public void updateProcessComplete(int counselId);
public InternshipCounselResultDto findCounselResultByCounselId(int counselId);
public List<InternshipCounselReviewDto> reviewListByadministratorId(int administratorId);
public void registerReport(InternshipCounselReportDto internshipCounselReportDto);
public List<InternshipCounselReportDto> allReport();
public List<InternshipCounselScheduleDto> nextMonthSchedule(LocalDate startDay);
public AdministrationDto findAdminInfo(int adminId);
public List<InternshipCounselDto> findSearchCounsel(@Param("administratorId") int administratorId,@Param("counselCategory") String counselCategory,@Param("process")String process,@Param("startTime")LocalDateTime startTime,@Param("endTime")LocalDateTime endTime);
public void updateReport(InternshipCounselReportDto dto);
public void deleteReport(int reportId);
public int waitCounselCount(int adminId);
public int successCounselCount(int adminId);
public int completeCounselCount(int adminId);
public int mondayChart(int adminId);
public int tuesdayChart(int adminId);
public int wednesday(int adminId);
public int thursday(int adminId);
public int fridayChart(int adminId);
public List<InternshipCounselReviewDto> allReviewByAdminId(int adminId);
public Double starScore(int adminId);
}
