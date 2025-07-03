package com.choongang.univ.lifeedu.edu.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.lifeedu.edu.dto.LeAnswerSubmissionDto;
import com.choongang.univ.lifeedu.edu.dto.LeAssignmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeAssignmentSubmissionDto;
import com.choongang.univ.lifeedu.edu.dto.LeAttendenceDto;
import com.choongang.univ.lifeedu.edu.dto.LeEnrollmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeExamDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureArticleDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationAnswerDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LePaymentDto;
import com.choongang.univ.lifeedu.edu.dto.LeQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeRefundDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;

@Mapper
public interface LeEduStudentSqlMapper {

    // 학생 id로 학생 정보 찾기
    public LeStudentDto findStudentById(int id);

    // 외부 관계자 id로 학생 정보 찾기
    public LeStudentDto findStudentByRelationId(int relationId);

    // 분반 id로 분반 정보 찾기
    public LeLectureSectionDto findLectureSectionById(int id);

    // 강의 id로 강의 정보 찾기
    public LeLectureDto findLectureById(int id);

    // 강사 id로 강사 정보 찾기
    public LeLecturerDto findLecturerById(int id);

    // 수강 id로 납부 정보 찾기
    public LePaymentDto findPaymentByEnrollmentId(int enrollmentId);

    // 수강 id로 수강 정보 찾기
    public LeEnrollmentDto findEnrollmentById(int id);

    // 납부 id로 납부 정보 찾기
    public LePaymentDto findPaymentById(int id);

    // 시험 id로 시험 정보 찾기
    public LeExamDto findExamById(int id);

    // 과제 id로 과제 정보 찾기
    public LeAssignmentDto findAssignmentById(int id);

    // 질문 id로 질문 정보 찾기
    public LeQuestionDto findQuestionById(int id);

    // 과제 id로 과제 답변 정보 찾기
    public LeAssignmentSubmissionDto findAssignmentSubmissionByAssignmentIdAndStudentId(
        @Param("studentId") int studentId, 
        @Param("assignmentId") int assignmentId
    );

    // 시험 id로 질문 정보 찾기
    public List<LeQuestionDto> findQuestionByExamId(int examId);

    // 학생 id와 질문 id로 정보 확인
    public LeAnswerSubmissionDto findExamSubmissionByQuestionIdAndStudentId(
        @Param("studentId") int studentId, 
        @Param("questionId") int questionId
    );

    // 납부 id로 환부 정보 찾기
    public LeRefundDto findRefundByPaymentId(int paymentId);

    // 게시글 id로 게시글 정보 찾기
    public LeLectureArticleDto findLectureArticleById(int lectureArticleId);

    //////////////

    // 학생이 수강 중인 강의 목록 리스트 찾기
    public List<LeEnrollmentDto> findEnrollmentInProgressListByStudent(int studentId);
    
    // 학생이 수강 대기 중인 강의 목록 리스트 찾기
    public List<LeEnrollmentDto> findEnrollmentWatingListByStudent(int studentId);

    // 학생이 수강 완료 강의 목록 리스트 찾기
    public List<LeEnrollmentDto> findEnrollmentcompletedListByStudent(int studentId);
    
    // 학생별로 수강 중인 강의 개수 찾기
    public int findEnrollmentInProgressCountByStudent(int studentId);

    // 학생별로 수강 대기 중인 강의 개수 찾기
    public int findEnrollmentWaitingCountByStudent(int studentId);

    // 학생 별로 수강 완료 강의 개수 찾기
    public int findEnrollmentCompletedByStudent(int studentId);
    
    // 전체 수강 가능한 강의 목록 찾기
    // public List<LeLectureSectionDto> findLectureApplyList(
    //     @Param("condition") String condition, 
    //     @Param("keyword") String keyword,
    //     @Param("index") int index);

    public List<LeLectureSectionDto> findLectureApplyList(
        @Param("condition") String condition, 
        @Param("keyword") String keyword);

    // public int findLectureApplyListCount(
    //     @Param("condition") String condition, 
    //     @Param("keyword") String keyword
    // );

    // 고지서 출력 정보 찾기
    public LePaymentDto findPaymentInfo();

    // 미납 내역 찾기
    public List<LePaymentDto> findUnpaidList(int studentId);

    // 완납 내역 찾기
    public List<LePaymentDto> findPaidList(int studentId);

    // 수강 신청 인원 수 찾기
    public int findLectureApplyCountPeople(int lectureSectionId);

    // 수강 신청했는지 확인
    public int findCheckLectureApplied(
        @Param("studentId") int studentId, 
        @Param("lectureSectionId") int lectureSectionId);

    // 수강 신청
    public void insertEnrollment(
        LeEnrollmentDto leEnrollmentDto);
    
    // 수강 신청 시 납부 테이블 정보 들어가는 메소드
    public void insertPayment(int enrollmentId);

    // 환불 신청 시 환불 테이블 정보 들어가는 메소드
    public void insertRefund(LeRefundDto leRefundDto);

    // 학생 id로 환불 리스트 가져오기
    public List<LeRefundDto> findRefundData(int studentId);

    // 과목별 시험 리스트 가져오기
    // public List<LeExamDto> findLectureExamList(int enrollmentId);
    List<Map<String, Object>> findCalculatedExamScoreList(
        @Param("enrollmentId") int enrollmentId,
        @Param("studentId") int studentId);

    // 시험별 시험 문제들 가져오기
    public List<LeQuestionDto> findExamQuestionById(int examId);

    // 시험 문제 제출
    public void insertExamAnswer(@Param("list") List<LeAnswerSubmissionDto> leAssignmentSubmissionDto);

    // 과목별 과제 리스트 가져오기
    // public List<LeAssignmentDto> findLectureAssignmenList(int enrollmentId);
    List<Map<String, Object>> findAssignmentScoreMapList(
        @Param("enrollmentId") int enrollmentId,
        @Param("studentId") int studentId);


    // 시험 id로 해당 수강 정보 가져오기
    public LeEnrollmentDto findEnrollmentByExamId(
        @Param("examId") int examId,
        @Param("studentId") int studentId);

    // 과제 제출
    public void insertAssignmentAnswer(LeAssignmentSubmissionDto leAssignmentSubmissionDto);

    // 과제 id로 해당 수강 정보 가져오기
    public LeEnrollmentDto findEnrollmentByAssignmentId(
        @Param("assignmentId") int assignmentId,
        @Param("studentId") int studentId);

    // 강의 id로 해당 설문 리스트 가져오기
    public List<LeLectureEvaluationQuestionDto> findLectureEvaluationQuestionByEnrollmentId(int enrollmentId);

    // 강의 id로 해당 설문 리스트 중 텍스트 입력 가져오기
    public LeLectureEvaluationQuestionDto findLectureEvaluationQuestionTextByEnrollmentId(int enrollmentId);

    // 설문 제출
    public void insertLectureEvaluationAnswers(@Param("list") List<LeLectureEvaluationAnswerDto> leLectureEvaluationAnswerDto);

    // 분반 테이블 id로 강의 시간 조회
    public List<LeLectureTimeDto> findLectureTimeByLectureSectionId(int lectureSectionId);

    // 강의에 대한 출결 리스트 가져오기
    public List<LeAttendenceDto> findAttendenceByEnrollmentId(int enrollmentId);

    // 강의에 대한 과제 성적 리스트 출력
    // public List<LeAssignmentDto> findAssignmentScoreList(
    //     @Param("studentId") int studentId,
    //     @Param("enrollmentId") int enrollmentId);

    public List<Map<String, Object>> findAssignmentScoreList(
        @Param("studentId") int studentId,
        @Param("enrollmentId") int enrollmentId
    );

    // 수강 id로 분반 정보 가져오기
    public LeLectureSectionDto findLectureSectionDataByEnrollmentId(int enrollmentId);

    // 강의에서 시험 성적 리스트 출력
    // public List<LeExamDto> findExamScoreList(@Param("enrollmentId") int enrollmentId);
    public List<Map<String, Object>> findExamScoreList(
        @Param("studentId") int studentId,
        @Param("enrollmentId") int enrollmentId
    );

    // 분반 id로 게시글 리스트 가져오기
    public List<LeLectureArticleDto> findLectureArticleByEnrollmentId(int enrollmentId);

    // 강의 신청했는지 확인
    public LeEnrollmentDto findLectureApplied(
        @Param("studentId") int studentId,
        @Param("lectureSectionId") int lectureSectionId
    );

    // 강의 설문했는지 확인
    public int findLectureEvaluationAnswerCheck(
        @Param("studentId") int studentId,
        @Param("enrollmentId") int enrollmentId
    );

    // 강의 설문 질문있는지 확인
    public int findLectureEvaluationQuestionCheck(int enrollmentId);

    // 강의 출결 점수들 확인
    public List<LeAttendenceDto> findLectureAttnedenceCheck(int enrollmentId);

    // 강의 출결 언제까지 했는지
    public int findLectureAttendenceCount(int enrollmentId);

    // 강의 신청한 사람 수 확인
    public int findLectureAppliedCount(int lectureSectionId);

    // 강의 시간 찾는 쿼리 - 수강 id로
    public List<LeLectureTimeDto> findLectureTimeByEnrollmentId(int enrollmentId);

    // 분반에서 시험 제출했는지 확인
    public List<LeAnswerSubmissionDto> findExamQuestionSubmitCheck(
        @Param("examId") int examId,
        @Param("studentId") int studentId
    );

    // 분반에서 시험 질문 있는지 확인
    public int findExamQuestionExists(int examId);

    // 분반에서 과제 제출했는지 확인
    public List<LeAssignmentSubmissionDto> findAssignmentSubmitCheck (
        @Param("assignmentId") int assignmentId,
        @Param("studentId") int studentId
    );

    // 시험 id로 강의 정보 가져오기
    public LeLectureDto findLectureDataByExamId(
        @Param("examId") int examId,
        @Param("studentId") int studentId
    );

    // 과제 id로 강의 정보 가져오기
    public LeLectureDto findLectureDataByAssignmentId(
        @Param("assignmentId") int assignmentId,
        @Param("studentId") int studentId
    );

    // 분반 id로 시험 개수 가져오기
    public int findExamCountByLectureSectionId(int lectureSectionId);

    // 분반 id로 과제 개수 가져오기
    public int findAssignmentCountByLectureSectionId(int lectureSectionId);

    // 분반 id로 게시글 개수 가져오기
    public int findArticleCountByLectureSectionId(int lectureSectionId);

    // 출석 성적 점수 가져오기
    public Map<String, Object> findAttendanceScoreList(
        @Param("studentId") int studentId,
        @Param("enrollmentId") int enrollmentId
    );

    // 게시글에서 조회수 올리는 메소드
    public void updateReadCountByArticleId(int lectureArticleId);

    // 수료 여부 확인
    public LeEnrollmentDto findLectureIsPass(
        @Param("studentId") int studentId,
        @Param("enrollmentId") int enrollmentId
    );
}
