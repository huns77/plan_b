package com.choongang.univ.internship.seminar.admin.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.seminar.dto.InternshipDashboardDto;
import com.choongang.univ.internship.seminar.dto.InternshipDashboardResponseDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarRoomImgDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarTempDto;


@Mapper
public interface SeminarAdminSqlMapper {
    
   //세미나실 등록
    public void insertSeminarRoom(InternshipSeminarRoomDto internshipSeminarRoomDto);
    
    //모든 세미나실 조회
    public List<InternshipSeminarRoomDto> selectAllSeminarRooms();

    public List<InternshipSeminarRoomDto> selectSeminarRoomById(int id);
    
    // 세미나실의 이미지 추가 
    public void insertSeminarRoomImage(InternshipSeminarRoomImgDto internshipSeminarRoomImgDto);

    // 해당 세미나실 이미지 목록
    public List<InternshipSeminarRoomImgDto> getImagesBySeminarRoomId(int seminarRoomId);

    // 승인대기 세미나 목록
    public List<InternshipSeminarDto> findSeminarByStatus(String status);

    // 상태 나머지값 세미나 목록
    public List<InternshipSeminarDto> findSeminarByStatusList(@Param("statusList")List<String> statusList);

    // 상태 변경 
    public void updateSeminarStatus(@Param("status") String status, @Param("id")int id);

    // 세미나 수정일 변경
    public void seminarUpdatedAt(@Param("id")int id);

    public int saveRoom(InternshipSeminarRoomDto internshipSeminarRoomDto);

    public void updateRoomImage(@Param("seminarRoomId") int seminarRoomId, @Param("roomImg") String roomImg);
    
    public List<Map<String,Object>> attendedManagerList(@Param("seminarId")Integer seminarId);

    public void updateStudentStatus(@Param("seminarId")int seminarId, @Param("studentId")int studentId, @Param("status")String status);
    
    //attended쪽 세미나 리스트
    public List<InternshipSeminarDto> findSeminarLists();

    public List<InternshipSeminarDto> searchoffSetSeminar(String keyWord);

    //수정 요청 목록
    public List<Map<String,Object>> updateApprovalList();

    public Map<String,Object> selectSeminarComparison(int tempId);

    public void updateSeminarFromTemp(InternshipSeminarTempDto InternshipSeminarTempDto);

    public void updateSeminars(Map<String, Object> paramMap);
    public InternshipSeminarTempDto selectTempSeminarById(int tempId);

    public void updateTempStatus(@Param("tempId")int tempId);
    
    public void updateStatusChange(@Param("tempId")int tempId,@Param("rejectReason")String rejectReason);

    public List<Map<String,Object>> deleteApprovalList();
    public String selectSeminarStatusById(int seminarId);
    public void updateDeleteStatus(int seminarId);
    public void updateSeminarStatusToDelete(int seminarId);

    public void updateSeminarStatusCancel(@Param("seminarId")int seminarId, @Param("rejectReason")String rejectReason);

    public List<InternshipSeminarDto> selectSeminarsByStatusPaged(@Param("status") String status, @Param("offset") int offset, @Param("size") int size);
    public int countSeminarsByStatus(@Param("status") String status);

    public List<InternshipSeminarDto> selectSeminarsByStatusListPaged(@Param("statusList") List<String> statusList, @Param("field") String field, @Param("keyword")String keyword, @Param("offset") int offset, @Param("size") int size);
    public int countSeminarsByStatusList(@Param("statusList") List<String> statusList, @Param("field")String field, @Param("keyword")String keyword);


    // 대시보드
    //세미나 총 수 및 상태체크
    public List<Map<String, Object>> getTotalSeminarCount(InternshipDashboardDto internshipDashboardDto);
    // 월별 등록 현황
    public List<Map<String,Object>> getTotalApplicants(InternshipDashboardDto internshipDashboardDto);
    // 신청자, 출석수 
    public List<Map<String,Object>> getApplicationStatusCounts(InternshipDashboardDto internshipDashboardDto);

    //카테고리, 기관 별 세미나 수
    public List<Map<String,Object>> getCategoryAgencyCount(InternshipDashboardDto internshipDashboardDto);
    //참여 기관 수
    public int getParticipatingAgencyCount(InternshipDashboardDto internshipDashboardDto);
}


