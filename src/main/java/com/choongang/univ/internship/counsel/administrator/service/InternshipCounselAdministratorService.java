package com.choongang.univ.internship.counsel.administrator.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.counsel.administrator.mapper.InternshipCounselAdministratorMapper;
import com.choongang.univ.internship.counsel.dto.InternshipCounselScheduleDto;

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

  public List<InternshipCounselScheduleDto> availableAllTimeService(){
    List<InternshipCounselScheduleDto> adminisrtatorList = administratorMapper.availableAllTime();
    return adminisrtatorList;
  }
}
