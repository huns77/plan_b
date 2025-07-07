package com.choongang.univ.internship.counsel.administrator.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import org.springframework.http.HttpHeaders;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cglib.core.Local;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.MediaType;

import com.choongang.univ.internship.counsel.administrator.mapper.InternshipCounselAdministratorMapper;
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
import com.choongang.univ.internship.counsel.student.mapper.InternshipCounselStudentMapper;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.StudentDto;

import net.coobird.thumbnailator.Thumbnails;


@Service
public class InternshipCounselAdministratorService {
    @Value("${openai.minji-api-key:default_api_key}")
    private String OPENAI_MINJI_KEY;

    @Autowired
    private InternshipCounselAdministratorMapper administratorMapper;
    @Autowired
    private InternshipCounselStudentMapper internshipCounselStudentMapper;

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath; // 준영님이 만들어준 파일 경로
    
    public void resisterCounselScheduleService(InternshipCounselScheduleDto internshipCounselScheduleDto){
    administratorMapper.resisterCounselSchedule(internshipCounselScheduleDto);
  }

  public List<InternshipCounselScheduleDto> findAdministratorScheduleByAdministratorIdService(LocalDate startDate,int administratorId){
   List<InternshipCounselScheduleDto> CounselSchedulList = administratorMapper.findAdministratorScheduleByAdministratorId(administratorId,startDate);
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
  @Scheduled(cron = "0 0 0 5 * *")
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
                        internshipCounselTimeDto.setAdministratorId(e.getAdministratorId());

                        // ⭐ 중복 체크 로직 추가 시작 ⭐
                        Integer existingCount = administratorMapper.countExistingCounselTime(internshipCounselTimeDto);

                        if (existingCount == 0) { // 중복되는 데이터가 없을 경우에만 등록
                            administratorMapper.resisterCounselTime(internshipCounselTimeDto);
                            // System.out.println("상담 시간 등록: " + internshipCounselTimeDto.getCounselDate() + " " + internshipCounselTimeDto.getCounselTime());
                        } else {
                            // System.out.println("중복된 상담 시간: " + internshipCounselTimeDto.getCounselDate() + " " + internshipCounselTimeDto.getCounselTime() + " - 등록 건너김");
                        }
                        // ⭐ 중복 체크 로직 추가 끝 ⭐
                    }
                }
            }
        }
    }


@Scheduled(cron = "0 2 0 5 * *")
public void updateCounselSchduleService() {
    LocalDate now = LocalDate.now();

    // 1. 다음 달 1일 날짜
    LocalDate nextMonthStart = now.plusMonths(2).withDayOfMonth(1);

    // 2. 다음 달에 이미 등록된 관리자들의 ID 리스트 조회
    List<InternshipCounselScheduleDto> nextAdminScheduleList =
        administratorMapper.nextMonthSchedule(nextMonthStart);

    // 3. ID만 추출해서 Set으로 저장 (int → Integer 자동 박싱)
    Set<Integer> nextMonthAdminIds = nextAdminScheduleList.stream()
        .map(InternshipCounselScheduleDto::getAdministratorId)
        .collect(Collectors.toSet());

    // 4. 현재 전체 관리자 스케줄 조회
    List<InternshipCounselScheduleDto> allScheduleList = administratorMapper.availableAllTime();

    // 5. 복사 대상 스케줄만 추림
    List<InternshipCounselScheduleDto> counselScheduleDtos = new ArrayList<>();

    for (InternshipCounselScheduleDto e : allScheduleList) {
        boolean isNotDuplicated = !nextMonthAdminIds.contains(e.getAdministratorId());
        boolean isThisMonthSchedule = e.getStartDay().equals(now.plusMonths(1).withDayOfMonth(1));

        if (isNotDuplicated && isThisMonthSchedule) {
            counselScheduleDtos.add(e);
        }
    }

    // 6. 다음 달 일정으로 복사해서 등록
    for (InternshipCounselScheduleDto e : counselScheduleDtos) {
        InternshipCounselScheduleDto newDto = new InternshipCounselScheduleDto();
        newDto.setAdministratorId(e.getAdministratorId());
        newDto.setStartDay(e.getStartDay().plusMonths(1));
        newDto.setEndDay(e.getEndDay().plusMonths(1));
        newDto.setStartTime(e.getStartTime());
        newDto.setEndTime(e.getEndTime());
        newDto.setRecurrenceDay(e.getRecurrenceDay());
        newDto.setRecurrenceTime(e.getRecurrenceTime());

        administratorMapper.resisterCounselSchedule(newDto);
    }
}



  public List<InternshipCounselTimeDto> availableAllTimeService(){
    List<InternshipCounselTimeDto> internshipCounselTimeList = administratorMapper.allCounselTime();
    
    return internshipCounselTimeList;
  }

  public InternshipCounselPlaceImageDto saveImageProcessService(byte[] buffer, String originalFilename){ // 컴퓨터 저장
    // // 저장 경로: fileRootPath/counselRoom
      String saveDir = fileRootPath + "counselRoom/"; // 준영님이 설정해준 저장경로 + 내가 저장할 폴더이름
      String uuid =UUID.randomUUID().toString(); //랜덤 이름 부여..
      long currentTime =System.currentTimeMillis(); //최근 시간 저장..!

      String filename= uuid + "_"+ currentTime; //파일이름 랜덤이름 + 오늘 저장할 시간 
      String ext = originalFilename.substring(originalFilename.lastIndexOf(".")); //이미지 파일에서 만약 aaa.jpg일경우 jpg빼오기 (.뒤에 있는 거 )
      filename += ext; // 파일 이름에 붙이기 

      SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyy/MM/dd/"); //파일 저장 경로 만들기
      String todayPath = simpleDateFormat.format(new Date()); // 오늘 날짜로 위에있는 ("yyy/MM/dd/") 형ㅌ로 저장장

      File fileTodatPath = new File (saveDir + todayPath); // 저장경로 위의준영님 설정해준 저장경로 + 폴더이름 

      if (!fileTodatPath.exists()){ fileTodatPath.mkdirs();} //파일에 저장경로 + 폴더이름 없으면 생성

       ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer); //이건 이미지 저장 설정 이해 못해도 됨. 
         try {
                Thumbnails.of(inputStream) //이미지 컨트롤러..
                // .size(300,300)
                .scale(1.0)
                .toFile(saveDir + todayPath + filename);//아마 여기서 저장?
                
         } catch (Exception e) {
            e.printStackTrace();
         }
         
         InternshipCounselPlaceImageDto imageDto =new InternshipCounselPlaceImageDto(); //이미지 저장 후 이미지 링크 다시 컨트롤러에보내기 위한 설정
         imageDto.setImageLink(todayPath+filename); // 이미지 이름
         
         return imageDto;

  }

  public void registerplaceService(InternshipCounselPlaceDto dto , List<InternshipCounselPlaceImageDto> imageList){
    //이제 추가 여기는 업데이트땜에 넣은 설정..
    if(dto.getId() > 0){
        administratorMapper.deletePlaceimageByPlaceId(dto.getId());
        administratorMapper.updateCounselPlace(dto);
        for(InternshipCounselPlaceImageDto e : imageList){
          e.setCounselPlaceId(dto.getId());
          administratorMapper.registerplaceImage(e);
      }
    }else{
      //여기만 보시오 장소를 저장한후 저장한 아이디를 가져와서서
      int counselplaceId = administratorMapper.registerCounselPlace(dto);
      for(InternshipCounselPlaceImageDto e : imageList){
          e.setCounselPlaceId(counselplaceId); //가져와서 설정후 이미지들 db에 저장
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

  public List<InternshipCounselPlaceDto> findCounselPlaceListService(int counselTimeId){
    List<InternshipCounselPlaceDto> counselPlaceList = administratorMapper.findCounselPlaceList(counselTimeId);
    return counselPlaceList;
  }

  public void registerChoicePlaceService(InternshipChoiceCounselPlaceDto internshipChoiceCounselPlaceDto){
    administratorMapper.registerChoicePlace(internshipChoiceCounselPlaceDto);

  }
  public void updateCounselSuccessService(int counselId){
    administratorMapper.updateCounselSuccess(counselId);
  }

  public void registerChoiceReasonService(InternshipCounselChangeReasonDto internshipCounselChangeReasonDto){
    administratorMapper.registerChoiceReason(internshipCounselChangeReasonDto);
    if(internshipCounselChangeReasonDto.getType().equals("취소")){
      internshipCounselStudentMapper.cancelCounsel(internshipCounselChangeReasonDto.getCounselId());
    }else{
      
    }
  }

  public List<Map<String,Object>> findSeminarService(int studentId){
    List<Map<String,Object>> seminar = administratorMapper.findSeminar(studentId);
    return seminar;
  }

  public List<Map<String,Object>> findIspService(int studentId){
    List<Map<String,Object>> isp = administratorMapper.findIsp(studentId);
    return isp;
  }

  public List<AdministrationDto> findCounselAdminListService(){
    List<AdministrationDto> administrationDtos = administratorMapper.findcounselAdminList();
    return administrationDtos;
  }

  public void updateCounselAdminAndAddressService(int counselId,int administratorId,int placeId){
    administratorMapper.updateChoiceCounselPlaceByCounselId(counselId,placeId);
    administratorMapper.updateIspCounselTimeByCounselId(counselId,administratorId);
  }

  public void registerResultAndUpdateProcessCompleteService(int counselId,String content){
    administratorMapper.registerResult(counselId,content);
    administratorMapper.updateProcessComplete(counselId);
  }

  public List<Map<String,Object>> findCancelCompleteCounselByAdminByAdminIdService(int administratorId){
        List<Map<String,Object>> dataList = new ArrayList<>(); 
        List<InternshipCounselDto> internshipCounselList = internshipCounselStudentMapper.findCounselByAdminId(administratorId);
        
       for(InternshipCounselDto e : internshipCounselList){
        Map<String,Object> map = new HashMap<>();
        AdministrationDto administrationDto = administratorMapper.findAdminInfo(administratorId);
        InternshipCounselChangeReasonDto internshipCounselChangeReasonDto = administratorMapper.findCancelReasonByCancelId(e.getId());
        InternshipCounselTimeDto internshipCounselTimeDto = administratorMapper.findCounselTimeByCounselTimeId(e.getCounselTimeId());
        InternshipCounselPlaceDto internshipChoiceCounselPlaceDto = administratorMapper.findCounselPlaceByCounselId(e.getId());
        StudentDto studentDto = internshipCounselStudentMapper.findStudentDtoByStudentId(e.getStudentId());
        InternshipCounselResultDto internshipCounselResultDto = administratorMapper.findCounselResultByCounselId(e.getId());
        map.put("admin", administrationDto);
        map.put("cancel", internshipCounselChangeReasonDto);
        map.put("time",internshipCounselTimeDto);
        map.put("counsel", e);
        map.put("student", studentDto);
        map.put("place",internshipChoiceCounselPlaceDto);
        map.put("result", internshipCounselResultDto);
        dataList.add(map);

       }
       return dataList;
  }

  public List<InternshipCounselReviewDto> reviewListService(int administratorId){
    return administratorMapper.reviewListByadministratorId(administratorId);
  }
  
  public void registerReportService(InternshipCounselReportDto internshipCounselReportDto){
    administratorMapper.registerReport(internshipCounselReportDto);
  }

  public List<Map<String,Object>> allReportService(){
    List<Map<String,Object>> dataList = new ArrayList<>();
    List<InternshipCounselReportDto> reportDtos =  administratorMapper.allReport();
    for(InternshipCounselReportDto e : reportDtos){
      Map<String,Object> map = new HashMap<>();
      AdministrationDto administrationDto = administratorMapper.findAdminInfo(e.getAdministratorId());
      map.put("report", e);
      map.put("admin", administrationDto);
      dataList.add(map);

    }
    
    return dataList;
  }

  public List<Map<String,Object>> searchService(String findCategory,String findProcess,LocalDateTime findStartTime,LocalDateTime findEndTime,int administratorId){
      List<Map<String,Object>> dataList = new ArrayList<>(); 
        List<InternshipCounselDto> internshipCounselList = administratorMapper.findSearchCounsel(administratorId,findCategory,findProcess,findStartTime,findEndTime);
        
       for(InternshipCounselDto e : internshipCounselList){
        Map<String,Object> map = new HashMap<>();
        AdministrationDto administrationDto = administratorMapper.findAdminInfo(administratorId);
        InternshipCounselChangeReasonDto internshipCounselChangeReasonDto = administratorMapper.findCancelReasonByCancelId(e.getId());
        InternshipCounselTimeDto internshipCounselTimeDto = administratorMapper.findCounselTimeByCounselTimeId(e.getCounselTimeId());
        InternshipCounselPlaceDto internshipChoiceCounselPlaceDto = administratorMapper.findCounselPlaceByCounselId(e.getId());
        StudentDto studentDto = internshipCounselStudentMapper.findStudentDtoByStudentId(e.getStudentId());
        InternshipCounselResultDto internshipCounselResultDto = administratorMapper.findCounselResultByCounselId(e.getId());
        map.put("admin", administrationDto);
        map.put("cancel", internshipCounselChangeReasonDto);
        map.put("time",internshipCounselTimeDto);
        map.put("counsel", e);
        map.put("student", studentDto);
        map.put("place",internshipChoiceCounselPlaceDto);
        map.put("result", internshipCounselResultDto);
        dataList.add(map);

       }
       return dataList;
  }

  public void updateReportService(InternshipCounselReportDto dto){
    administratorMapper.updateReport(dto);
  }

  public void deleteReportService(int reportId){
    administratorMapper.deleteReport(reportId);
  }

  public  Map<String,Object> countService(int adminId){
 
    Map<String,Object> map = new HashMap<>();
    map.put("wait",  administratorMapper.waitCounselCount(adminId));
    map.put("success", administratorMapper.successCounselCount(adminId));
    map.put("complete",administratorMapper.completeCounselCount(adminId));
    return map;
  }

  public Map<String,Object> chartService(int adminId){
 
     Map<String,Object> map = new LinkedHashMap<>();
     map.put("월", administratorMapper.mondayChart(adminId));
     map.put("화", administratorMapper.tuesdayChart(adminId));
     map.put("수", administratorMapper.wednesday(adminId));
     map.put("목", administratorMapper.thursday(adminId));
     map.put("금", administratorMapper.fridayChart(adminId));
    
    return map;
  }

  private final RestTemplate restTemplate = new RestTemplate();
  public String reviewSummary(int adminId){
    // System.out.println("OpenAI KEY하얀: " + OPENAI_MINJI_KEY);
    if(OPENAI_MINJI_KEY == null || OPENAI_MINJI_KEY.equals("default_api_key")){
      return "ai 요약을 불러오지 못했습니다";
    }else{
    List<InternshipCounselReviewDto> reviewDtos = administratorMapper.allReviewByAdminId(adminId);
   
    
    
    List<Map<String,Object>> dataList = new ArrayList<>();
    for(InternshipCounselReviewDto e : reviewDtos){
      Map<String,Object> map = new HashMap<>();
      map.put("review",e.getReview());
      map.put("score", e.getScore());
      dataList.add(map);
    }

    List<String> formattedList = dataList.stream()
    .map(m -> "점수: " + m.get("score") + " / 내용: " + m.get("review"))
    .toList();
  
    String prompt = "내가 보낸 상담후기의 점수와 내용을 참고하여 긍정적/부정적 요소를 모두 반영해 전체적인 평가를 요약해줘 보기 쉽게 문단을 나눠서 요약본을 만들어줘 단,순서 구분하지말고 숫자는 점수도 절대쓰지마 몇번째 후기인지도 절대 쓰지말아줘 그냥 후기중 일부는 이런식으로 써줘 한 500자 이상으로 단락나눠서  :\n\n"
    + String.join("\n", formattedList);

    Map<String, Object> body = new HashMap<>();
    body.put("model", "gpt-3.5-turbo");
    body.put("messages", List.of(
            Map.of("role", "user", "content", prompt)
    ));

      HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(OPENAI_MINJI_KEY);
    
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        String url = "https://api.openai.com/v1/chat/completions";
        ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);

        List<Map<String, Object>> choices = (List<Map<String, Object>>) response.getBody().get("choices");
        Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");

        return message.get("content").toString().trim();}
  }

  public Double starscoreService(int adminId){
    return administratorMapper.starScore(adminId);

}

}
