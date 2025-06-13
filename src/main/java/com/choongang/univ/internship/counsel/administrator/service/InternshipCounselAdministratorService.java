package com.choongang.univ.internship.counsel.administrator.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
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

  public void deleteCounselScheduleService(int administratorId){
    administratorMapper.deleteCounselSchedule(administratorId);
  }

  @Scheduled(cron = "0 0 0 25 * *")
  public void resisterAllTimeService(){
    List<InternshipCounselScheduleDto> adminisrtatorList = administratorMapper.availableAllTime();
    for(InternshipCounselScheduleDto e : adminisrtatorList){
      InternshipCounselTimeDto internshipCounselTimeDto = new InternshipCounselTimeDto();
      internshipCounselTimeDto.setCounselScheduleId(e.getId());
      LocalDate start = e.getStartDay();
      LocalDate end = e.getEndDay();
      String day = e.getRecurrenceDay().toUpperCase(); // "Monday" → "MONDAY"
      DayOfWeek recurrenceDay = DayOfWeek.valueOf(day); // String → Enum

        for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
          if (date.getDayOfWeek() == recurrenceDay) {
            internshipCounselTimeDto.setCounselDate(date);
            internshipCounselTimeDto.setCounselTime(e.getRecurrenceTime());
            administratorMapper.resisterCounselTime(internshipCounselTimeDto);
          }

        
        }

    }
  }

  // 추가기능 만약에 저장을 안했을경우 전달 스케줄이 바뀌는 그런 서비스..?
  // public void updateScheduleService(){
  //  LocalDate now =     
  // }

  public List<InternshipCounselTimeDto> availableAllTimeService(){
    List<InternshipCounselTimeDto> internshipCounselTimeList = administratorMapper.allCounselTime();
    return internshipCounselTimeList;
  }


}
