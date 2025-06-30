package com.choongang.univ.job.career.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.job.career.dto.JobCareerResumeDto;
import com.choongang.univ.portal.dto.StudentDto;

@Mapper
public interface JobCareerStudentMapper {
    // 이력서 등록
    public void registerResume(JobCareerResumeDto jobCareerResumeDto);
    // 학생 정보 불러오기(세션 써도 되는데 일단 만듦)
    public StudentDto findStudentInfo(int studentId);
    // 전공 이름들 가져오기
    public Map<String,Object> findStudentMajorName(int studentId);
    // 성적 평점 가져오기
    public Map<String,Object> findStudentGradeAVG(int studentId);
    // 졸업일 가져오기
    public Map<String,Object> findStudentGraduatedDate(int studentId);


    public void updateResume(JobCareerResumeDto jobCareerResumeDto);


    // 이력서 최종수정일 내림차순+등록일 내림차순으로 목록 불러오기
    public List<JobCareerResumeDto> findResumeListByStudentId(int studentId);

    public JobCareerResumeDto findResumeById(int resumeId);

    public List<Map<String,Object>> findAllRecruitment(@Param("offset") int offset, @Param("selectId") int selectId, @Param("selectOption") String selectOption);

    // 해당 이력서에 대한 지원 내역이 있는지 확인
    public int findApplyCountByResumeId(int resumeId);
    // 채용 공고 아이디로 불러오기
    public JobCareerRecruitmentPostingDto findRecruitmetById(int recruitmentId);
    // 공고 지원하기
    public void registerApplication(@Param("resumeId") int resumeId, @Param("recruitmentId") int recruitmentId);
    // 특정 공고 상세 조회
    public Map<String,Object> findRecruitmentDetailInfoById(int recruitmentId);
    // 조회수 증가
    public void plusReadCount(int recruitmentId);
    // 학생이 지원한 내역 다 끌어오기
    public List<Map<String,Object>> findApplicationByStudentId(int studentId);
    // 지원 취소
    public void cancleApply(int applicationId);

    // 학생이 지원해서 서류합격 됐는데 아직 확인 처리 안한 공고 목록 다 끌고 오기
    public List<Map<String,Object>> findApplyPassDataByStudentId(int applicationId);
    // 학생 지원 서합 확인 업데이트
    public void updateApplication(int applicationId);
    // 이력서 지우기
    public void deleteResume(int resumeId);
    // 학생 쪽 채용 공고 페이지네이션을 위한 공고 수 세기
    public int countAllRecruitment();

    // 공고에 대한 로그인 학생의 지원 내역이 있는지 숫자로 확인
    public int countApplyByStdIdAndResumeId(@Param("recruitmentId") int recruitmentId, @Param("studentId") int studentId);




}
