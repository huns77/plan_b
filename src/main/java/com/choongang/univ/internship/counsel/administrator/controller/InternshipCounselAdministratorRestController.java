package com.choongang.univ.internship.counsel.administrator.controller;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.internship.counsel.administrator.service.InternshipCounselAdministratorService;
import com.choongang.univ.internship.counsel.dto.InternshipChoiceCounselPlaceDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselChangeReasonDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselPlaceDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselPlaceImageDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselReportDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselReviewDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselScheduleDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselTimeDto;
import com.choongang.univ.internship.counsel.student.service.InternshipCounselStudentService;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomDto;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;

// import com.openai.client.OpenAIClient;
// import com.openai.client.okhttp.OpenAIOkHttpClient;
// import com.openai.models.ChatCompletion;
// import com.openai.models.ChatCompletionCreateParams;
// import com.openai.models.ChatModel;




@RestController
@RequestMapping("api/internship/counsel/admin")
public class InternshipCounselAdministratorRestController {
   

    @Autowired
    private InternshipCounselAdministratorService administratorService;
    @Autowired
    private InternshipCounselStudentService internshipCounselStudentService;


    @RequestMapping("findCounselScheduleByAdministratorIdProcess")
    public List<InternshipCounselScheduleDto> findCounselScheduleByAdministratorIdProcess(HttpSession session) {
        LocalDate now = LocalDate.now();
        LocalDate startDate;
        if(now.getDayOfMonth()< 5){
            startDate = now.plusMonths(1).withDayOfMonth(1);
        }else{
            startDate = now.plusMonths(2).withDayOfMonth(1);
        }
        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        List<InternshipCounselScheduleDto> administratorList = administratorService.findAdministratorScheduleByAdministratorIdService(startDate,administrationDto.getId());
        // List<InternshipCounselScheduleDto> administratorList = administratorService.findAdministratorScheduleByAdministratorIdService(3);
        return administratorList;
    }

    @RequestMapping("findWaitCounselByAdministratorIdProcess")
    public List<Map<String,Object>> findWaitCounselByAdministratorIdProcess(HttpSession session) {
        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        List<Map<String,Object>> dataList = internshipCounselStudentService.findWaitCounselByAdministratorIdService(administrationDto.getId());
        //  List<Map<String,Object>> dataList = internshipCounselStudentService.findWaitCounselByAdministratorIdService(3);
        return dataList;
    }

    @PostMapping("registerCounselRoom")
    public Map<String, Object> raegisterCounselRoom(
        @RequestPart("data") InternshipCounselPlaceDto dto,
        @RequestPart("files") List<MultipartFile> image, //이미지를 받아요
        HttpSession session
    ) {
        Map<String, Object> map = new HashMap<>();

        AdministrationDto admin = (AdministrationDto) session.getAttribute("adminLoginInfo"); //교직원 정보를 가져와와

        dto.setAdministratorId(admin.getId()); // 그 게시판의 id 나 저는 뭐 장소데이터안에 필요하니까 교직원 아이디 저장장
        List<InternshipCounselPlaceImageDto> imageList = new ArrayList<>(); //이미지 리스트 만들기 값이 널인

        try { //예외처리

            if (image != null) { //이미지가 널이 아닐경우우
                for (MultipartFile e:image) { //돌리면서서
                    
                    if (e.isEmpty()) { //돌리면서 이미지가 널일경우
                        continue; //for 문 벗어나기..!
                    }
                    InternshipCounselPlaceImageDto internshipCounselPlaceImageDto = administratorService.saveImageProcessService(e.getBytes(),e.getOriginalFilename()); 
                    //이미지를 컴퓨터에 저장 여기서 서비스 갔다가 오기
                    // 후 가져오기(아까 이미지 저장한거..링크)
                    imageList.add(internshipCounselPlaceImageDto); // 이미지 리스트에 이미지 저장
                    
                }
            }
            map.put("result", "success");
        } catch (Exception e) {
            e.printStackTrace();
            map.put("result", "fail");
        }

        dto.setImageLink(imageList.get(0).getImageLink());   //이미지 리스트의 첫번째 이미지를 장소데이터에 저장      
        administratorService.registerplaceService(dto,imageList); // 장소 데이터랑 이미지들 데이터 db 저장장
        return map;
    }   
    
    @RequestMapping("allPlaceProcess")
    public List<InternshipCounselPlaceDto> allPlaceProcess() {
        List<InternshipCounselPlaceDto> placeList = administratorService.allplaceService();
        return placeList;
    }
    
    @RequestMapping("updatePlaceProcess")
    public Map<String, Object> updatePlaceProcess(
    @RequestParam("id") int id,
    @RequestParam("name") String name,
    @RequestParam("address") String address,
    @RequestPart(value = "files", required = false) List<MultipartFile> image, // 이미지를 받아와서서
    HttpSession session
    ) {
    Map<String, Object> map = new HashMap<>();
    List<InternshipCounselPlaceImageDto> imageList = new ArrayList<>();

    InternshipCounselPlaceDto dto = new InternshipCounselPlaceDto();
    dto.setId(id);
    dto.setName(name);
    dto.setAddress(address); //이건 그 이미지 dto 설정정

    //다중이미지일때
    try {
        if (image != null && !image.isEmpty()) { //리스트가 널이 아니경우
            for (MultipartFile e : image) { //이미지 리스트를 돌리면서
                if (e.isEmpty()) continue;

                InternshipCounselPlaceImageDto imageDto =
                    administratorService.saveImageProcessService(e.getBytes(), e.getOriginalFilename()); // getByte, 원래 이름 내 컴퓨터 파일에 저장

                imageList.add(imageDto); //이미지리스트에 이미지지 데이터를 저장
            }

            // 대표 이미지 1개 지정
            if (!imageList.isEmpty()) { //이미지 리스트가 비어있지 않으면 
                dto.setImageLink(imageList.get(0).getImageLink()); //첫번째 이미지를 저장
            }

            administratorService.registerplaceService(dto, imageList); // 후 db에 저장..!
        } else { //이미지가 널인경우우
            administratorService.updatePlaceServiceExctionimage(dto); //이건 혹시 변경할때 할려고 만든건 참고 ㄴㄴㄴ
        }

        map.put("result", "success");
    } catch (Exception e) {
        e.printStackTrace();
        map.put("result", "fail");
    } //이건 자바스크립트 보낼려고 무시 해두 되는거거

    return map;
}

@RequestMapping("deletePlaceProcess")
public Map<String, Object> deletePlaceProcess(@RequestParam("id") int placeId) {
    administratorService.deleteplaceService(placeId);
    Map<String, Object> map = new HashMap<>();
     map.put("result", "success");
     return map;
}

@RequestMapping("findCounselPlaceListProcess")
public List<InternshipCounselPlaceDto> findCounselPlaceListProcess(@RequestParam("counselTimeId") int counselTimeId) {
   List<InternshipCounselPlaceDto> dataList = administratorService.findCounselPlaceListService(counselTimeId);
   return dataList;
}

@RequestMapping("registerChoicePlaceProcess")
public Map<String, Object> registerChoicePlaceProcess(@RequestParam("counselId") int counselId,@RequestParam("choiceplaceId") int CounselPlaceId ) {
    Map<String, Object> map = new HashMap<>();
    InternshipChoiceCounselPlaceDto internshipChoiceCounselPlaceDto = new InternshipChoiceCounselPlaceDto();
    internshipChoiceCounselPlaceDto.setCounselId(counselId);
    internshipChoiceCounselPlaceDto.setCounselPlaceId(CounselPlaceId);
    administratorService.registerChoicePlaceService(internshipChoiceCounselPlaceDto);
    map.put("result", "success");
    return map;

}

@RequestMapping("updateCounselSuccessProcess")
    public Map<String, Object>  updateCounselSuccessProcess(@RequestParam("counselId") int counselId) {
       administratorService.updateCounselSuccessService(counselId);
       Map<String, Object> map = new HashMap<>();
       map.put("result", "success");
       return map;
    }

    @RequestMapping("registerChoiceReasonProcess")
    public Map<String, Object> registerChoiceReasonProcess(@RequestParam("counselId") int counselId,@RequestParam("reason") String reason,@RequestParam("cancelReason") String cancelReason) {
        InternshipCounselChangeReasonDto internshipCounselChangeReasonDto = new InternshipCounselChangeReasonDto();
        internshipCounselChangeReasonDto.setCounselId(counselId);
        internshipCounselChangeReasonDto.setContent(cancelReason);
        internshipCounselChangeReasonDto.setType("취소");
        internshipCounselChangeReasonDto.setReason(reason);
        administratorService.registerChoiceReasonService(internshipCounselChangeReasonDto);
        Map<String, Object> map = new HashMap<>();
        return map;
    }
    
    @RequestMapping("findSuccessCounselByAdministratorIdProcess")
    public List<Map<String,Object>> findSuccessCounselByAdministratorIdProcess(HttpSession session){
        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        List<Map<String,Object>> dataList = internshipCounselStudentService.findSuccessCounselByAdministratorIdService(administrationDto.getId());
        return dataList;
        

    }

    @RequestMapping("findSeminarList")
    public List<Map<String,Object>> findSeminarListProcess(@RequestParam("studentId") int studentId) {
        List<Map<String,Object>> datalist = administratorService.findSeminarService(studentId);
        return datalist;
    }

    @RequestMapping("findIspList")
    public List<Map<String,Object>> findIspProcess(@RequestParam("studentId") int studentId) {
        List<Map<String,Object>> datalist = administratorService.findIspService(studentId);
        return datalist;
    }
    

    @RequestMapping("registerChoiceReasonProcessAlter")
    public Map<String, Object> registerChoiceReasonProcessAlter(@RequestParam("counselId") int counselId,@RequestParam("reason") String reason,@RequestParam("alterReason") String alterReason) {
        InternshipCounselChangeReasonDto internshipCounselChangeReasonDto = new InternshipCounselChangeReasonDto();
        internshipCounselChangeReasonDto.setCounselId(counselId);
        internshipCounselChangeReasonDto.setContent(alterReason);
        internshipCounselChangeReasonDto.setType("수정");
        internshipCounselChangeReasonDto.setReason(reason);
        administratorService.registerChoiceReasonService(internshipCounselChangeReasonDto);
        Map<String, Object> map = new HashMap<>();
        return map;
    }

    @RequestMapping("findCounselAdminListProcess")
    public List<AdministrationDto> findCounselAdminListProcess() {
        List<AdministrationDto> dataList = administratorService.findCounselAdminListService();
        return dataList;
    }

    @RequestMapping("updateCounselAdminAndAddressProcess")
    public Map<String, Object> updateCounselAdminAndAddressProcess(@RequestParam("counselId") int counselId,@RequestParam("adminSelect") int administratorId,@RequestParam("placeSelect") int placeId) {
       administratorService.updateCounselAdminAndAddressService(counselId,administratorId,placeId);
       Map<String, Object> map = new HashMap<>();
        return map;
    }
    
      @RequestMapping("registerCounselProcessAdmin")
        public Map<String,Object> requestMethodName(@RequestParam("studentId") int studentId,@RequestParam("counselCategory") String counselCategory, @RequestParam("counselTimeId") Integer counselTimeId , @RequestParam("content") String content) {
        InternshipCounselDto internshipCounselDto = new InternshipCounselDto();
        internshipCounselDto.setContent(content);
        internshipCounselDto.setCounselCategory(counselCategory);
        internshipCounselDto.setCounselTimeId(counselTimeId);
        internshipCounselDto.setStudentId(studentId);
        // internshipCounselDto.setStudentId(1);
        internshipCounselStudentService.registerCounselService(internshipCounselDto);
        Map<String,Object> map = new HashMap<>();
        map.put("result", "sucess");
        return map;
    }

    @RequestMapping("registerResultProcess")
    public Map<String,Object> registerResultProcess(@RequestParam("counselId") int counselId ,@RequestParam("result") String result) {
        administratorService.registerResultAndUpdateProcessCompleteService(counselId,result);
        Map<String,Object> map = new HashMap<>();
        map.put("result", "sucess");
        return map;
    }

    @RequestMapping("findCancelCompleteCounselByAdminByAdminId")
    public List<Map<String,Object>> findCancelCompleteCounselByAdminByAdminId(HttpSession session) {
         AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
         List<Map<String,Object>> dataList = administratorService.findCancelCompleteCounselByAdminByAdminIdService(administrationDto.getId());
        return  dataList;
    }

    @RequestMapping("reviewListProcess")
    public List<InternshipCounselReviewDto> reviewListProcess(HttpSession session) {
         AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        List<InternshipCounselReviewDto> reviewList = administratorService.reviewListService(administrationDto.getId());
        return reviewList;
    }
    
    
    @RequestMapping("allReportProcess")
    public  List<Map<String,Object>> allReportProcess() {
       List<Map<String,Object>> dataList = administratorService.allReportService();
        return dataList;
    }
    
    @RequestMapping("searchProcess")
    public List<Map<String,Object>> searchProcess(HttpSession session, @RequestParam("findCategory") String findCategory, @RequestParam("findProcess") String findProcess,
    @RequestParam("findStartTime")LocalDateTime findStartTime,@RequestParam("findEndTime") LocalDateTime findEndTime) {
        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        int adminId = administrationDto.getId();
        List<Map<String,Object>> datalList = administratorService.searchService(findCategory,findProcess,findStartTime,findEndTime,adminId);
        return datalList;
    }
    
     @RequestMapping("login")
    public Map<String,Object> login(HttpSession session) {
        Map<String,Object> map = new HashMap<>();
        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        if(administrationDto == null){
            map.put("loginFail", "loginFail");
        }else{map.put("adminId", administrationDto.getId());}

        return map;
    }

    @RequestMapping("updateReportProcess")
    public Map<String,Object> updateReportProcess(@RequestBody InternshipCounselReportDto dto) {
        administratorService.updateReportService(dto);
        Map<String,Object> map = new HashMap<>();
        map.put("result", "sucess");
        return map;
    }

    @RequestMapping("deleteReportProcess")
    public Map<String,Object> deleteReportProcess(@RequestParam("reportId") int reportId) {
        administratorService.deleteReportService(reportId);
         Map<String,Object> map = new HashMap<>();
        map.put("result", "sucess");
        return map;
    }

    @RequestMapping("countProcess")
    public Map<String,Object> countProcess(HttpSession session) {
        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        Map<String,Object> map = administratorService.countService(administrationDto.getId());
        return map;
    }

    @RequestMapping("chartProcess")
    public Map<String,Object> chartProcess(HttpSession session) {
        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
       Map<String,Object> map = administratorService.chartService(administrationDto.getId());
        return map;
    }
    
    
    @RequestMapping("summary")
    public String summary(HttpSession session) {
        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        String result = administratorService.reviewSummary(administrationDto.getId());
        return result;
    }

    @RequestMapping("findCounselByStudentIdProcess")
    public List<Map<String,Object>> findCounselByStudentIdProcess(@RequestParam("studentId") int studentId) {
        List<Map<String,Object>> dataList = internshipCounselStudentService.findCounselByStudentIdService(studentId);
        return dataList;
    }

    @RequestMapping("studentProcess")
    public  Map<String,Object> studentProcess(@RequestParam("studentId") int studentId) {
       Map<String,Object> map = internshipCounselStudentService.findStudentByStudentId(studentId);
       return map;
    }

    @RequestMapping("starscoreProcess")
    public Map<String,Object> starscoreProcess(HttpSession session) {
        AdministrationDto administrationDto = (AdministrationDto)session.getAttribute("adminLoginInfo");
        Double starScore =administratorService.starscoreService(administrationDto.getId());
        Double starScore1 = Math.round(starScore * 10.0) / 10.0;
        Map<String,Object> map = new HashMap<>();
        map.put("starScore", starScore1);
        return map;
    }
    
    
    
        
    
    
    

}
