package com.choongang.univ.job.consult.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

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
import com.choongang.univ.portal.dto.AdministrationDto;

@Mapper
public interface AdminConsultMapper {
    public List<AdminConsultListDto> selectAllAdminConsultList();
    public CounselRequestSaveDto findById(int id);
    //승인처리
    public void insertProcess(CounselProcessDto dto);
    public void updateState(@Param("requestId") int requestId, @Param("newState") String newState);

    //반려처리
    public CounselProcessDto findLatestProcessByRequestId(int requestId);
    public void updateCounselState(@Param("requestId") int requestId, @Param("newState") String newState);

    //상담 일지
    public List<Map<String, Object>> findAllconsultLogs();

    //세부
    public List<Map<String, Object>> findAllStudentConsultLogs(int request);

    public String findFeedbackByRequestId(int requestId);

    //상담일지상세내역 작성
    public void insertJournal(CounselJournalDto counselJournalDto);

    //상담일지상세내역 뷰
    public void updateJournal(CounselJournalDto dto);

    public CounselJournalDto findJournalByRequestId(int requestId); 

    //링크
    public List<recommendLinkCategoryDto> selectAllRecommendLinkCategories();


    //총 상담 건수
    public int countTotalConsults();
    //승인 완료
    public int countApprovedConsults();
    //대기중
    public int countWaitinngConsults();

    //상담유형별
    public List<Map<String, Object>> getCounselTypeCounts();

    //7일간
    public List<Map<String, Object>> getDailyConsultCounts();

    //오늘 완료된 상담
    public int getWaitingRequestCount();

    //업데이트필요한상담
    public int countEmptyJournals();


    //관리자내역조회
    public List<AdminConsultListDto> searchConsultList(
        @Param("startDate") String startDate,
        @Param("endDate") String endDate,
        @Param("keyword") String keyword,
        @Param("status") List<String> status,
        @Param("size") int size,
        @Param("offset") int offset
    );

    //상담일지
    public List<CounselJournalListDto> getAllJournalList();

    //필터조회
    public List<CounselJournalListDto> getJournalListByType(@Param("counselTypeId") int counselTypeId);

    //페이징
    public List<AdminConsultListDto> getConsultListByState(String state);

    //페이징이 뭐가 진~~짜냐고~~~~~~ ㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠㅠ
    public int searchConsultListCount(
        @Param("startDate") String startDate,
        @Param("endDate") String endDate,
        @Param("keyword") String keyword,
        @Param("status") List<String> status
    );

    //카운슬러
    public int saveCounselor(JobCounselorDto dto);

    //이미지!!!!!!!!
    public void saveImages(JobCounselorProfileImageDto dto);

    public AdministrationDto findAdminInfoByCounselor(@Param("administrationId") int administrationId);

    //상담사 시간
    public List<AvailableTimeDto> selectAllAvailableTimes();

    //상담사 유형
    public List<CounselTypeDto> selectAllCounselTypes();
}   
