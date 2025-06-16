package com.choongang.univ.internship.counsel.administrator.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cglib.core.Local;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.counsel.administrator.mapper.InternshipCounselAdministratorMapper;
import com.choongang.univ.internship.counsel.dto.InternshipChoiceCounselPlaceDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselPlaceDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselPlaceImageDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselScheduleDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselTimeDto;

import net.coobird.thumbnailator.Thumbnails;

@Service
public class InternshipCounselAdministratorService {
    @Autowired
    private InternshipCounselAdministratorMapper administratorMapper;

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;
    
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

  public InternshipCounselPlaceImageDto saveImageProcessService(byte[] buffer, String originalFilename){
    // // 저장 경로: fileRootPath/counselRoom
      String saveDir = fileRootPath + "counselRoom/";
      String uuid =UUID.randomUUID().toString();
      long currentTime =System.currentTimeMillis();

      String filename= uuid + "_"+ currentTime;
      String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
      filename += ext;

      SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyy/MM/dd/");
      String todayPath = simpleDateFormat.format(new Date());

      File fileTodatPath = new File (saveDir + todayPath);

      if (!fileTodatPath.exists()){ fileTodatPath.mkdirs();}

       ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer);
         try {
                Thumbnails.of(inputStream) //이미지 컨트롤러..
                // .size(300,300)
                .scale(1.0)
                .toFile(saveDir + todayPath + filename);
                
         } catch (Exception e) {
            e.printStackTrace();
         }
         
         InternshipCounselPlaceImageDto imageDto =new InternshipCounselPlaceImageDto();
         imageDto.setImageLink(todayPath+filename);
         
         return imageDto;

  }

  public void registerplaceService(InternshipCounselPlaceDto dto , List<InternshipCounselPlaceImageDto> imageList){
    if(dto.getId() > 0){
        administratorMapper.deletePlaceimageByPlaceId(dto.getId());
        administratorMapper.updateCounselPlace(dto);
        for(InternshipCounselPlaceImageDto e : imageList){
          e.setCounselPlaceId(dto.getId());
          administratorMapper.registerplaceImage(e);
      }
    }else{
      int counselplaceId = administratorMapper.registerCounselPlace(dto);
      for(InternshipCounselPlaceImageDto e : imageList){
          e.setCounselPlaceId(counselplaceId);
          administratorMapper.registerplaceImage(e);
          
      }
     }
  }

  public List<InternshipCounselPlaceDto> allplaceService(){
    List <InternshipCounselPlaceDto> allplaceList =  administratorMapper.allplace();
    return allplaceList;
  }

  public void updatePlaceServiceExctionimage(InternshipCounselPlaceDto dto){
      administratorMapper.updateCounselPlace1(dto);
  }

  public void deleteplaceService(int id){
    administratorMapper.deletePlace(id);
  }
}
