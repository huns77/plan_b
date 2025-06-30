package com.choongang.univ.internship.isp.admin.mapper;

import java.util.List;

import com.choongang.univ.internship.isp.dto.IspApplicationDto;
import com.choongang.univ.internship.isp.dto.IspStudentApplicationDto;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.ProfessorDto;
import com.choongang.univ.portal.dto.StudentDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.dto.IspRecruitDto;
import org.springframework.web.bind.annotation.RequestParam;

@Mapper
public interface IspAdminSqlMapper {

    // 기관목록 가져오기
    public List<InternshipExRelationDto> getExRelationInfoList();

    // 승인대기중인 모집글
    public List<IspRecruitDto> getWaitingRequestsList();

    // 승인 모집글
    public List<IspRecruitDto> getAgreeRequestsList();

    // 반려 모집글
    public List<IspRecruitDto> getExceptRequestsList();

    // 지도교수 선택 및 승인
    public void updateStateAndProfByRecruitId(
        @Param("professorId") int professorId,
        @Param("recruitId") int recruitId
    );

    // 실습모집글 상태변경
    public void changeRecruitState(
        @Param("state") String state,
        @Param("recruitId") int recruitId
    );

    // 실습모집글 진행상태변경
    public void changeRecruitProgress(
        @Param("progress") String progress,
        @Param("recruitId") int recruitId
    );

    // 실습모집글 승인 변경 시 지도교수 선택
    public void selectProfLeader(
        @Param("professorId") int professorId,
        @Param("recruitId") int recruitId
    );





    // 지도교수 전공값 가져오기
    public List<DepartmentDto> getProfDepartmentDto();

    // 전공별 지도교수 리스트
    public List<ProfessorDto> getProfListByDepartmentId(@Param("departmentId") int departmentId);







    // 한번에!!!!!!!!!!
    // 실습모집글 번호로 신청dto 리스트 가져오기 (리스트)
    public List<IspApplicationDto> getApplicationListByRecruitId(@Param("recruitId") int recruitId);
    // 신청번호로 학생정보 가져오기(Dto)
    public StudentDto getStudentDtoByApplicationId(@Param("applicationId") int applicationId);
    // 신청번호로 학생신청서 정보 가져오기(Dto)
    public IspStudentApplicationDto getStudentApplicationDtoByApplicationId(@Param("applicationId") int applicationId);

    // (관리자) 전체 실습모집글 보기
    public List<IspRecruitDto> getRecruitList();

    // 신청상태 '선발완료'으로
    public void updateApplicationStateToComplete(@Param("id") int id);

    // 신청상태 '선발완료' 시 실습생 추가
    public void createInternshipStudentByRecruitIdAndStudentId(@Param("recruitId") long recruitId, @Param("studentId") int studentId);
    // 이미 있는지 확인
    public boolean isInternshipStudentExist(@Param("recruitId") long recruitId, @Param("studentId") int studentId);

    // 신청상태 '신청중'으로
    public void updateApplicationStateToWaiting(@Param("id") int id);

    // 신청상태 '신청중' 시 실습생 삭제
    public void deleteInternshipStudentByRecruitIdAndStudentId(@Param("recruitId") long recruitId, @Param("studentId") int studentId);

    // 해당 모집글(recruitId)에 속한 모든 신청 ID 조회
    List<Integer> getApplicationIdsByRecruitId(long recruitId);

    // 해당 신청(applicationId)에 연결된 학생 ID 조회
    public int getStudentIdByApplicationId(int applicationId);

    // 모집글(recruitId) 기준 전체 applicationId 목록 조회
    List<Integer> getApplicationIdsByRecruitId(@Param("recruitId") int recruitId);

    // 신청글 반려 시 코멘트 기입
    public void updateToRejectComment(@Param("comment") String comment, @Param("recruitId") int recruitId);

    // applcationId로 applicationDto
    public IspApplicationDto getApplicationDtoByApplicationId(@Param("applicationId") int applicationId);


    // //////////////////////////////////////////////// 진행상태 변경 ////////////////////////////////////////////////////////////
    // 실습예정으로
    public void updateProgressUpcoming(@Param("recruitId") int recruitId);




    // ////////////////////////////////////////// 실습 현황 체크 ////////////////////////////////////////////
    // 실습글에 신청한 학생 리스트
    public List<StudentDto> getStudentListByRecruitId(@Param("recruitId") int recruitId);

    // 학생아이디로 학생정보
    public StudentDto getStudentDtoByStudentId(@Param("studentId") int studentId);
    // 학생아이디로 전공이름
    public String getDepartmentNameByStudentId(@Param("studentId") int studentId);
    // 학생아이디와 실습번호로 신청서정보
    public IspStudentApplicationDto getStudentApplicationDtoByStudentIdAndRecruitId(@Param("studentId") int studentId, @Param("recruitId") int recruitId);
    // studentApplicationId로 신청서 정보 오프캔버스에 띄우기 용
    public IspStudentApplicationDto getStudentApplicationDtoById(@Param("studentApplicationId") int studentApplicationId);



    // 실습글 번호로 dto
    public IspRecruitDto getRecruitDtoById(@Param("recruitId") int recruitId);



}

