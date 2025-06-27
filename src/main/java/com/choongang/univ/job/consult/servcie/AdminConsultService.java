package com.choongang.univ.job.consult.servcie;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.consult.dto.AdminConsultListDto;
import com.choongang.univ.job.consult.dto.AvailableTimeDto;
import com.choongang.univ.job.consult.dto.CounselJournalDto;
import com.choongang.univ.job.consult.dto.CounselJournalListDto;
import com.choongang.univ.job.consult.dto.CounselProcessDto;
import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;
import com.choongang.univ.job.consult.dto.CounselTypeDto;
import com.choongang.univ.job.consult.dto.JobCounselorDto;
import com.choongang.univ.job.consult.dto.JobCounselorProfileImageDto;
import com.choongang.univ.job.consult.dto.recommendLinkCategoryDto;
import com.choongang.univ.job.consult.mapper.AdminConsultMapper;
import com.choongang.univ.portal.dto.AdministrationDto;

import net.coobird.thumbnailator.Thumbnails;
import net.coobird.thumbnailator.makers.ThumbnailMaker;

@Service
public class AdminConsultService {

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath; //준형님이 만든 파일경로

    @Autowired
    AdminConsultMapper adminConsultMapper;

    public List<AdminConsultListDto> getAllconsultListForAdmin() {
        return adminConsultMapper.selectAllAdminConsultList();
    }

    public CounselRequestSaveDto findById(int id){
        CounselRequestSaveDto dto = adminConsultMapper.findById(id);
        return dto;
    };

    //승인처리
    public void insertProcess(int requestId, String isApproved, String counselorComment){
        CounselProcessDto dto = new CounselProcessDto();
        dto.setCounselRequestId(requestId);
        dto.setIsApproved(isApproved);
        dto.setCounselorComment(counselorComment);
        dto.setCreatedAt(LocalDateTime.now());

        adminConsultMapper.insertProcess(dto);
    }

    public void updateState(int requestId, String newState){
        adminConsultMapper.updateState(requestId, newState);
    }

    public void insertRejectProcess(int requestId, String newState, String comment){
        CounselProcessDto dto = new CounselProcessDto();
        dto.setCounselRequestId(requestId);
        dto.setIsApproved(newState);
        dto.setCounselorComment(comment);
        dto.setCreatedAt(LocalDateTime.now());
        adminConsultMapper.insertProcess(dto);
        adminConsultMapper.updateCounselState(requestId, newState);
    }

    public List<Map<String, Object>> getConsultLogs(){
        return adminConsultMapper.findAllconsultLogs();
    }

    public List<Map<String, Object>> getStudentLogsDetail(int requestId){
        return adminConsultMapper.findAllStudentConsultLogs(requestId);
    }

    public String getStudentFeedback(int requestId){
        return adminConsultMapper.findFeedbackByRequestId(requestId);
    }

    public void writeJournal(CounselJournalDto journalDto){
        // 컨트롤러에서 넘어온 journalDto의 상태를 확인 (이제는 값이 제대로 찍힐 겁니다)
        System.out.println("Service - saveLog로부터 받은 journalDto (before find): " + journalDto);

        // existingJournal을 찾을 때 DTO의 requestId 필드 사용
        CounselJournalDto existingJournal = adminConsultMapper.findJournalByRequestId(journalDto.getRequestId()); // ★★★ 변경: getCounselRequestId() -> getRequestId() ★★★

        if(existingJournal != null){
            // 기존 일지가 있다면 업데이트
            // 업데이트를 위해서는 DB의 고유 ID (PK)가 필요합니다.
            // existingJournal에서 ID를 가져와서 journalDto에 설정해줘야 합니다.
            journalDto.setId(existingJournal.getId()); // ★★★ 이 줄 추가! ★★★
            adminConsultMapper.updateJournal(journalDto);
            System.out.println("Service - 기존 일지 업데이트 완료: " + journalDto);
        }else{
            // 일지가 없다면 새로 삽입
            adminConsultMapper.insertJournal(journalDto);
            System.out.println("Service - 새 일지 삽입 완료: " + journalDto);
        }
    }

    public CounselJournalDto getJournalByRequestId(int requestId){
        // findJournalByRequestId 쿼리에 LIMIT 1이 있으므로 단일 객체 반환이 예상됩니다.
        return adminConsultMapper.findJournalByRequestId(requestId);
    }

    public List<recommendLinkCategoryDto> getAllRecommendLinkCategories(){
        return adminConsultMapper.selectAllRecommendLinkCategories();
    }

    //총
    public int getTotalConsultCount(){
        return adminConsultMapper.countTotalConsults();
    }

    //승인
    public int getApprovedConsultCount(){
        return adminConsultMapper.countApprovedConsults();
    }

    //대기,
    public int getWaitingConsultCount(){
        return adminConsultMapper.countWaitinngConsults();
    }

    //유형별
    public List<Map<String, Object>> getCounselTypeData() {
        return adminConsultMapper.getCounselTypeCounts();
    }
    //새로운 상담
    public int getNewWaitingConsult(){
        return adminConsultMapper.countWaitinngConsults();
    }

    public int getEmptyJournals(){
        return adminConsultMapper.countEmptyJournals();
    }

    //검색용
    public List<AdminConsultListDto> searchConsultList(String startDate, String endDate, String keyword, List<String> status, int page, int size){
        int offset = (page - 1) * size;
        return adminConsultMapper.searchConsultList(startDate, endDate, keyword, status, size, offset);
    }

    //검색일지
    public List<CounselJournalListDto> getJournalListByFilter(Integer counselTypeId){
        if (counselTypeId == null || counselTypeId == 0){
            return adminConsultMapper.getAllJournalList();
        }else{
            return adminConsultMapper.getJournalListByType(counselTypeId);
        }
    }

    //페이징
    public List<AdminConsultListDto> getConsultListByState(String state){
        return adminConsultMapper.getConsultListByState(state);
    }

    //뭐가진짜그거냐고ㅠㅠ
    public int searchCounsultListCount(String startDate, String endDate, String keyword, List<String> status){
        return adminConsultMapper.searchConsultListCount(startDate, endDate, keyword, status);
    }

    //오버로딩
    public List<AdminConsultListDto> searchConsultList(
    String startDate, String endDate, String keyword, List<String> status) {
    // 기존처럼 전체 조회는 페이징 없이 다 불러오면 됨
    return adminConsultMapper.searchConsultList(startDate, endDate, keyword, status, 999999, 0);
    }

    //이미지 민지최고!!!!!!!!!!!!!!!1
    
    public JobCounselorProfileImageDto saveImageService(byte[] buffer, String originalFilename){
        //저장경로
        String save = fileRootPath + "consultImage/"; //저장루트
        String uuid = UUID.randomUUID().toString(); //랜덤이름.. 파일이름
        long currentTime = System.currentTimeMillis(); //지금만드는시간 부여해서

        String filename = uuid + "_" + currentTime; //이름만듦
        String ext = originalFilename.substring(originalFilename.lastIndexOf(".")); //파일저장했을때 png인지 jpg인지 몰라서 .을 기준으로 자르겠다
        filename += ext; //파일이름에붙이기 파일이름.jpg 이런식

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyy/MM/dd/"); //저장루트에 저장파일 만드는거 이름임 ㅇㅇ<-
        String todayPath = simpleDateFormat.format(new Date()); //얘도이름임

        File fileTodatPath = new File(save + todayPath); //여기에서 파일이름을 합친거임

        if(!fileTodatPath.exists()){fileTodatPath.mkdirs();} //이파일업으면 여기에서 파일만들겟다 이런느낌 mkdirs이게 파일만드는거임..
            ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer);
        try{
            Thumbnails.of(inputStream) //이미지
            .scale(1.0)
            .toFile(save + todayPath + filename);
        }catch(Exception e){
            e.printStackTrace();
        }
        JobCounselorProfileImageDto jobCounselorProfileImageDto = new JobCounselorProfileImageDto();
        jobCounselorProfileImageDto.setProfileImageLink(todayPath+filename);
        return jobCounselorProfileImageDto;
    }
    
    public int counselorRegister(JobCounselorDto dto) {
        return adminConsultMapper.saveCounselor(dto);
    }

    public void registerImages(JobCounselorProfileImageDto dto){
        adminConsultMapper.saveImages(dto);
    }

    //상담사등록폼 자동조회
    public AdministrationDto getAdminInfoByCounselor(int administrationId){
        return adminConsultMapper.findAdminInfoByCounselor(administrationId);
    }

    public List<AvailableTimeDto> getAllAvailableTimes(){
        return adminConsultMapper.selectAllAvailableTimes();
    }

    public List<CounselTypeDto> getAllCounselTypes(){
        return adminConsultMapper.selectAllCounselTypes();
    }
}
