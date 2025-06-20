package com.choongang.univ.job.program.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.program.dto.JobProgramAttendanceDetailDto;
import com.choongang.univ.job.program.dto.JobProgramAttendanceDto;
import com.choongang.univ.job.program.dto.JobProgramAttendanceStatusCodeDto;
import com.choongang.univ.job.program.dto.JobProgramCategoryDto;
import com.choongang.univ.job.program.dto.JobProgramDailyLecturePlanDto;
import com.choongang.univ.job.program.dto.JobProgramDetailImageDto;
import com.choongang.univ.job.program.dto.JobProgramDto;
import com.choongang.univ.job.program.dto.JobProgramGradeLevelDto;
import com.choongang.univ.portal.dto.DepartmentDto;

@Mapper
public interface JobProgramAdminMapper {

    // 프로그램 분류 카테고리 가져오기
    public List<JobProgramCategoryDto> findAllCategories();

    // 학년상태 가져오기
    public List<JobProgramGradeLevelDto> findAllGradeLevels();

    // 출석상태 가져오기
    public List<JobProgramAttendanceStatusCodeDto> findAllAttendanceStatusCodes();



    // 1.[관리자]프로그램 등록 관련
    // 1.[관리자]프로그램 등록
    public int registerProgramInfo(JobProgramDto jobProgramDto);

    // 1.[관리자]프로그램 등록 - 모집 학과 등록
    public void registerProgramDepartmentInfo(
        @Param("programId") int programId,
        @Param("departmentId") int departmentId);

    // 1. 프로그램 등록 - 모집 학년 등록
    public void registerProgramGradeInfo(@Param("programId") int programId, @Param("gradeLevelId") int gradeLevelId);

    // 1.[관리자]프로그램 등록 - 이미지 1장 등록
    public void registerDetailImage(JobProgramDetailImageDto jobProgramDetailImageDto);

    // 1.[관리자]프로그램 등록 - 해당 프로그램 이미지 리스트 조회
    public List<JobProgramDetailImageDto> findDetailImageListByProgramId(int programId);

    // 1.[관리자]프로그램 등록 - 상세 이미지 단건 삭제
    public void deleteDetailImageByDetailImageIdInfo(List<Integer> detailImageId);


    // 1.[관리자]프로그램 등록 - 회차 등록
    public void registerLecturePlan(JobProgramDailyLecturePlanDto dto);




    // 2.[관리자]프로그램 목록 가져오기 - 검색
    public List<Map<String, Object>> findProgramListByFilters(
        @Param("searchKeyword") String searchKeyword,
        @Param("categoryId") Integer categoryId,
        @Param("applyStatus") String applyStatus,
        @Param("runStatus") String runStatus);

    // 2.[관리자]프로그램 목록 가져오기 - 카테고리 전체 가져오기 (필터링용)
    public List<Map<String, Object>> findAllCategoryList();

    // 2.[관리자]프로그램 삭제
    // 2.[관리자]프로그램 단건 삭제 - 자식테이블: 타겟 학과 삭제
    // 프로그램 선택 항목 삭제용으로도 재사용
    public void deleteTargetDepartmentsByProgramId(int programId);
    // 2.[관리자]프로그램 단건 삭제 - 자식테이블: 상세이미지 삭제
    public void deleteDetailImagesByProgramId(int programId);
    // 2.[관리자]프로그램 단건 삭제
    public void deleteProgramByProgramId(int programId);

    

    // 2.[관리자]프로그램 수정
    // public JobProgramDto findProgramById(int programId);
    public List<Integer> findDepartmentIdsByProgramId(int programId);
    public List<Integer> findGradeCodesByProgramId(int programId);
    public List<JobProgramDailyLecturePlanDto> findLecturePlansByProgramId(int programId);
    public List<DepartmentDto> findAllDepartments();
    public void updateProgramInfo(JobProgramDto jobProgramDto);

    // 기존 모집 학년 삭제
    public void deleteProgramGradesByProgramId(@Param("programId") int programId);

    // 기존 회차 정보 삭제
    public void deleteLecturePlansByProgramId(@Param("programId") int programId);




    // 3.[관리자]출석 관리 목록 페이지
    public List<JobProgramDto> findAllPrograms();




    // 4.[관리자]출석 상세 관리
    // 출석 조회용
    // 출석 상세 관리 페이지 상단의 프로그램 정보 출력 
    public JobProgramDto findProgramById(int programId);

    // 프로그램 ID 로 전체 회차 조회
    public List<JobProgramDailyLecturePlanDto> findLectureListByProgramId(int programId);

    // 특정 회차 ID 로 단일 회차 정보 조회
    public JobProgramDailyLecturePlanDto findLectureByDailyLectureId(int dailyLectureId);

    // 프로그램 ID 와 회차 ID로 출석 상세 정보 조회 (출석상태, 학생정보 포함된 join 결과)
    public List<JobProgramAttendanceDetailDto> findAttendanceDetails(
        @Param("programId") int programId,
        @Param("dailyLectureId") int dailyLectureId
    );

    // 총 회차 수 조회 (해당 프로그램의 전체 강의 수)
    public int getTotalLectureCount(@Param("programId") int programId);

    // 해당 학생의 출석(Present) 회차 수 조회
    public int getAttendedLectureCount(@Param("studentId") int studentId, @Param("programId") int programId);



    // 출석 저장용
    // 단건 출석 저장
    // public void insertAttendance(JobProgramAttendanceDto dto);

    // 기존 출석 있는지 조회 (update 여부 판단용)
    public JobProgramAttendanceDto findExistingAttendance(
        @Param("studentId") int studentId,
        @Param("dailyLectureId") int dailyLectureId);

    // 기존 출석 수정
    public void updateAttendance(JobProgramAttendanceDto dto);






    // 출석
    // public void deleteAttendanceByProgramId(int programId);
    // public void insertAttendance(JobProgramAttendanceDto dto);






    // 신청자 목록 불러오기
    public List<Map<String, Object>> findApplicantsByProgramId(@Param("programId") int programId);

}
