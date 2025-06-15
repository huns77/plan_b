package com.choongang.univ.internship.counsel.administrator.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.counsel.administrator.mapper.InternshipCounselAdministratorMapper;
import com.choongang.univ.internship.counsel.dto.InternshipCounselScheduleDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselTimeDto;

@Service
public class InternshipCounselAdministratorService {
    @Autowired
    private InternshipCounselAdministratorMapper administratorMapper;
    
    public void resisterCounselScheduleService(InternshipCounselScheduleDto internshipCounselScheduleDto){
    administratorMapper.resisterCounselSchedule(internshipCounselScheduleDto);
  }

  public List<InternshipCounselScheduleDto> findAdministratorScheduleByAdministratorIdService(int administratorId){
   List<InternshipCounselScheduleDto> CounselSchedulList = administratorMapper.findAdministratorScheduleByAdministratorId(administratorId);
   return CounselSchedulList;
  }

  public List<InternshipCounselScheduleDto> findAdministratorScheduleByAdministratorIdAndStartDateService(int administratorId , LocalDate startDate){
    List<InternshipCounselScheduleDto> counselSchedulList = administratorMapper.findAdministratorScheduleByAdministratorIdAndStartDate(administratorId,startDate);
    return counselSchedulList;
  }
  public void deleteCounselScheduleService(int administratorId , LocalDate startDate){
    administratorMapper.deleteCounselSchedule(administratorId,startDate);
  }

  // @Scheduled(cron = "0 * * * * *")
  @Scheduled(cron = "0 0 0 25 * *")
  public void resisterAllTimeService(){
    List<InternshipCounselScheduleDto> adminisrtatorList = administratorMapper.availableAllTime();
    LocalDate now = LocalDate.now();
    
    for(InternshipCounselScheduleDto e : adminisrtatorList){
      if(now.plusMonths(1).withDayOfMonth(1).isEqual(e.getStartDay())){
    
      LocalDate start = e.getStartDay();
      LocalDate end = e.getEndDay();
      String day = e.getRecurrenceDay().toUpperCase(); // "Monday" → "MONDAY"
      DayOfWeek recurrenceDay = DayOfWeek.valueOf(day); // String → Enum

        for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
          if (date.getDayOfWeek() == recurrenceDay) {
              InternshipCounselTimeDto internshipCounselTimeDto = new InternshipCounselTimeDto();
              internshipCounselTimeDto.setCounselScheduleId(e.getId());
              internshipCounselTimeDto.setCounselDate(date);
              internshipCounselTimeDto.setCounselTime(e.getRecurrenceTime());
              administratorMapper.resisterCounselTime(internshipCounselTimeDto);
          }
        }

    }}
  }


  public List<InternshipCounselTimeDto> availableAllTimeService(){
    List<InternshipCounselTimeDto> internshipCounselTimeList = administratorMapper.allCounselTime();
    return internshipCounselTimeList;
  }


}
