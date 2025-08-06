package com.choongang.univ.job.program.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.seminar.dto.InternshipCategoryDto;
import com.choongang.univ.job.program.dto.JobProgramApplicationDto;
import com.choongang.univ.job.program.dto.JobProgramApplyDto;
import com.choongang.univ.job.program.dto.JobProgramCategoryDto;
import com.choongang.univ.job.program.dto.JobProgramDailyLecturePlanDto;
import com.choongang.univ.job.program.dto.JobProgramDto;
import com.choongang.univ.job.program.dto.JobProgramReviewDto;
import com.choongang.univ.job.program.dto.LoginStudentDto;

@Mapper
public interface JobProgramStudentMapper {

    // 로그인
    public LoginStudentDto findByStudentIdAndPassword(String studentNo, String password);



    // // 1. [학생] 프로그램 목록 조회
    // public List<Map<String,Object>> findAllRegisteredProgramList();

    // // 1. [학생] 프로그램 목록 조회 (접수 상태 필터)
    // public List<Map<String, Object>> findProgramListByApplyStatuses(@Param("statusList") List<String> statusList);

    // // 1. [학생] 프로그램 목록 조회 (카테고리 필터)
    // public List<Map<String, Object>> findProgramListByCategory(@Param("category") String category);


    // 1. [학생] 전체 프로그램 목록 조회 (접수 + 카테고리 필터)
    public List<Map<String, Object>> findProgramListByFilter(
                                                    @Param("filter") Map<String, Object> filter,
                                                    @Param("applyStatus") List<String> applyStatus,
                                                    @Param("category") String category,
                                                    @Param("studentId") Integer studentId);




    // 2. [학생] 프로그램 상세 조회
    // 조회 로그 저장
    public void insertProgramViewLog(@Param("programId") int programId, @Param("studentId") Integer studentId);

    // 프로그램 상세 정보 단건
    public Map<String, Object> findProgramDetailByProgramId(@Param("programId") int programId);

    // 상세 이미지 리스트
    public List<String> findDetailImagesByProgramId(int programId);

    // 모집 학과
    List<String> findTargetDepartmentNamesByProgramId(int programId);

    // 모집 학년
    List<String> findTargetGradeLevelNamesByProgramId(int programId);



    // 3. [학생] 프로그램 신청
    // 프로그램 신청
    public void insertProgramApply(JobProgramApplyDto jobProgramApplyDto);

    // 현재 신청 인원 조회
    public int findCurrentApplicantCount(@Param("programId") int programId);

    // 프로그램 정원 조회
    public int findRecruitLimitCount(@Param("programId") int programId);

   // 프로그램 신청 여부 확인 (count > 0 이면 신청한 것)
    int countStudentApplication(@Param("programId") int programId,
                             @Param("studentId") int studentId);




    // 4. [학생] 프로그램 신청 내역
    // 학생 프로그램 신청 내역 조회
    public List<JobProgramApplicationDto> findAppliedProgramListByStudentId(int studentId);


    // 리뷰 저장
    public void registerReview(JobProgramReviewDto jobProgramReviewDto);



    // 후기 미리보기 목록 출력
    public List<Map<String, Object>> findRecentVisibleReviewListByProgramId(@Param("programId") int programId, @Param("limit") int limit);


    // AJAX 후기 더보기 버튼 누르면 뜨는 후기 전체 목록 모달
    public List<Map<String, Object>> getVisibleReviewListInfo(@Param("programId") int programId);


    // 추천 프로그램 3개 가져오기
    public List<Map<String, Object>> findRandomProgramListByCategoryId(@Param("excludeId") int currentProgramId,
                                                                @Param("categoryId") int categoryId);




    // 신청 인원 / 정원 진행바
    public List<JobProgramDto> findAllProgramListWithApplicantCount();





    // 스크랩
    // 스크랩 추가
    public void insertScrap(@Param("programId") int programId, @Param("studentId") int studentId);
    
    // 스크랩 제거
    public void deleteScrap(@Param("programId") int programId, @Param("studentId") int studentId);
    
    // 스크랩 여부
    public int countMyScrap(@Param("programId") int programId, @Param("studentId") int studentId);



    // 조회수
    public void increaseProgramViewCount(@Param("programId") int programId);




    // 세부회차정보
    public List<JobProgramDailyLecturePlanDto> findLecturePlanListByProgramId(@Param("programId") int programId);




    // 달력형 보기
    public List<JobProgramDto> findProgramListForCalendar();




    // 페이징
    // 1. 페이징 적용된 프로그램 목록 조회
    public List<Map<String, Object>> getProgramListPaged(
        @Param("offset") int offset,
        @Param("size") int size,
        @Param("applyStatus") String applyStatusList,
        @Param("category") String category,
        @Param("studentId") Integer studentId,
        @Param("searchKeyword") String searchKeyword
    );

    // 2. 페이징용 전체 프로그램 수 조회
public int getTotalProgramCount(
  @Param("applyStatus") String applyStatusList,
  @Param("category") String category,
  @Param("searchKeyword") String searchKeyword
);
}
