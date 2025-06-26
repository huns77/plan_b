package com.choongang.univ.internship.seminar.admin.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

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
    
    // 세미나실의 이미지 추가 
    public void insertSeminarRoomImage(InternshipSeminarRoomImgDto internshipSeminarRoomImgDto);

    // 해당 세미나실 이미지 목록
    public List<InternshipSeminarRoomImgDto> selectImagesBySeminarRoomId(int seminarRoomId);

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

    public InternshipSeminarTempDto selectTempSeminarById(int tempId);

    public void updateTempStatus(@Param("tempId")int tempId);
    
    public void updateStatusChange(@Param("tempId")int tempId,@Param("rejectReason")String rejectReason);

    public List<Map<String,Object>> deleteApprovalList();

    public void updateDeleteStatus(int seminarId);
    public void updateSeminarStatusToDelete(int seminarId);

    public void updateSeminarStatusCancel(@Param("seminarId")int seminarId, @Param("rejectReason")String rejectReason);

    List<InternshipSeminarDto> selectSeminarsByStatusPaged(@Param("status") String status, @Param("offset") int offset, @Param("size") int size);
    int countSeminarsByStatus(@Param("status") String status);

    List<InternshipSeminarDto> selectSeminarsByStatusListPaged(@Param("statusList") List<String> statusList, @Param("field") String field, @Param("keyword")String keyword, @Param("offset") int offset, @Param("size") int size);
    int countSeminarsByStatusList(@Param("statusList") List<String> statusList, @Param("field")String field, @Param("keyword")String keyword);

}


