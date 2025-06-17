package com.choongang.univ.lifeedu.edu.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeAnswerSubmissionDto;
import com.choongang.univ.lifeedu.edu.dto.LeAssignmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeAssignmentSubmissionDto;
import com.choongang.univ.lifeedu.edu.dto.LeEnrollmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeExamDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationAnswerDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LePaymentDto;
import com.choongang.univ.lifeedu.edu.dto.LeQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeRefundDto;
import com.choongang.univ.lifeedu.edu.mapper.LeEduStudentSqlMapper;

@Service
public class LeEduStudentServiceImpl {


    @Autowired
    private LeEduStudentSqlMapper leEduStudentSqlMapper;

    // 수강 중인 강의 목록
    public List<Map<String, Object>> getLectureInProgressList(int studentId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeEnrollmentDto> leEnrollmentDtoList = leEduStudentSqlMapper.findEnrollmentInProgressListByStudent(studentId);

        for(LeEnrollmentDto leEnrollmentDto : leEnrollmentDtoList) {
            Map<String, Object> map = new HashMap<>();

            LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
            LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());
            List<LeLectureTimeDto> leLectureTimeList = leEduStudentSqlMapper.findLectureTimeByLectureSectionId(leLectureSectionDto.getId());

            map.put("leEnrollmentDto", leEnrollmentDto);
            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);
            map.put("leLectureTimeList", leLectureTimeList);

            dataList.add(map);
        }

        return dataList;
    }

    // 수강 대기 목록
    public List<Map<String, Object>> getLectureWaitingList(int studentId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeEnrollmentDto> leEnrollmentDtoList = leEduStudentSqlMapper.findEnrollmentWatingListByStudent(studentId);

        for(LeEnrollmentDto leEnrollmentDto : leEnrollmentDtoList) {
            Map<String, Object> map = new HashMap<>();

            LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
            LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());
            LePaymentDto lePaymentDto = leEduStudentSqlMapper.findPaymentByEnrollmentId(leEnrollmentDto.getId());
            List<LeLectureTimeDto> leLectureTimeList = leEduStudentSqlMapper.findLectureTimeByLectureSectionId(leLectureSectionDto.getId());

            map.put("leEnrollmentDto", leEnrollmentDto);
            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);
            map.put("lePaymentDto", lePaymentDto);
            map.put("leLectureTimeList", leLectureTimeList);

            dataList.add(map);
        }

        return dataList;
    }

    // 수강 완료 목록
    public List<Map<String, Object>> getLectureCompletedList(int studentId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeEnrollmentDto> leEnrollmentDtoList = leEduStudentSqlMapper.findEnrollmentcompletedListByStudent(studentId);

        for(LeEnrollmentDto leEnrollmentDto : leEnrollmentDtoList) {
            Map<String, Object> map = new HashMap<>();

            LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
            LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());
            List<LeLectureTimeDto> leLectureTimeList = leEduStudentSqlMapper.findLectureTimeByLectureSectionId(leLectureSectionDto.getId());

            map.put("leEnrollmentDto", leEnrollmentDto);
            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);
            map.put("leLectureTimeList", leLectureTimeList);

            dataList.add(map);
        }

        return dataList;
    }

    // 수강 관련 수 데이터
    public Map<String, Object> getEnrollmentCountData(int id) {
        Map<String, Object> map = new HashMap<>();

        int enrollmentInProgressCount = leEduStudentSqlMapper.findEnrollmentInProgressCountByStudent(id);
        int enrollmentWaitingCount = leEduStudentSqlMapper.findEnrollmentWaitingCountByStudent(id);
        int enrollmentCompletedCount = leEduStudentSqlMapper.findEnrollmentCompletedByStudent(id);

        map.put("enrollmentInProgressCount", enrollmentInProgressCount);
        map.put("enrollmentWaitingCount", enrollmentWaitingCount);
        map.put("enrollmentCompletedCount", enrollmentCompletedCount);

        return map;
    }

    // 수강 신청 강의 목록 불러오기
    public List<Map<String, Object>> getLectureApplyList(int studentId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeLectureSectionDto> leLectureSectionDtoList = leEduStudentSqlMapper.findLectureApplyList();

        for(LeLectureSectionDto leLectureSectionDto : leLectureSectionDtoList) {
            Map<String, Object> map = new HashMap<>();

            LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());
            int lectureAppliedPeople = leEduStudentSqlMapper.findLectureApplyCountPeople(leLectureSectionDto.getId());

            boolean enrollmentLectureStatus;


            if(leEduStudentSqlMapper.findCheckLectureApplied(studentId, leLectureSectionDto.getId()) > 0) {
                enrollmentLectureStatus = true;
            }
            else {
                enrollmentLectureStatus = false;
            }

            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);
            map.put("lectureAppliedPeople", lectureAppliedPeople);
            map.put("enrollmentLectureStatus", enrollmentLectureStatus);

            dataList.add(map);
        }

        return dataList;
    }

    // 신청한 강의 결제 정보 가져오기
    public Map<String, Object> getPaymentData(int paymentId) {
        Map<String, Object> map = new HashMap<>();

        LePaymentDto lePaymentDto = leEduStudentSqlMapper.findPaymentByEnrollmentId(paymentId);
        LeEnrollmentDto leEnrollmentDto = leEduStudentSqlMapper.findEnrollmentById(lePaymentDto.getEnrollmentId());
        LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
        LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());

        map.put("lePaymentDto", lePaymentDto);
        map.put("leEnrollmentDto", leEnrollmentDto);
        map.put("leLectureSectionDto", leLectureSectionDto);
        map.put("leLectureDto", leLectureDto);

        return map;
    }

    // 학생 id로 미납 내역 가져오기
    public List<Map<String, Object>> getUnpaidListByStudentId(int studentId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LePaymentDto> lePaymentDtoList = leEduStudentSqlMapper.findUnpaidList(studentId);

        for(LePaymentDto lePaymentDto : lePaymentDtoList) {
            Map<String, Object> map = new HashMap<>();

            LeEnrollmentDto leEnrollmentDto = leEduStudentSqlMapper.findEnrollmentById(lePaymentDto.getEnrollmentId());
            LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
            LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

            map.put("lePaymentDto", lePaymentDto);
            map.put("leEnrollmentDto", leEnrollmentDto);
            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);

            dataList.add(map);
        }

        return dataList;
    }

    // 학생 id로 완납 내역 가져오기
    public List<Map<String, Object>> getPaidListByStudentId(int studentId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LePaymentDto> lePaymentDtoList = leEduStudentSqlMapper.findPaidList(studentId);

        for(LePaymentDto lePaymentDto : lePaymentDtoList) {
            Map<String, Object> map = new HashMap<>();

            LeEnrollmentDto leEnrollmentDto = leEduStudentSqlMapper.findEnrollmentById(lePaymentDto.getEnrollmentId());
            LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
            LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

            map.put("lePaymentDto", lePaymentDto);
            map.put("leEnrollmentDto", leEnrollmentDto);
            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);

            dataList.add(map);
        }

        return dataList;
    }

    // 수강 id로 관련 정보 가져오기
    public Map<String, Object> getClassRoomData(int enrollmentId) {
        Map<String, Object> map = new HashMap<>();

        LeEnrollmentDto leEnrollmentDto = leEduStudentSqlMapper.findEnrollmentById(enrollmentId);
        LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
        LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());

        map.put("leEnrollmentDto", leEnrollmentDto);
        map.put("leLectureSectionDto", leLectureSectionDto);
        map.put("leLectureDto", leLectureDto);

        return map;
    }

    // 신청할 강의 정보 가져오기
    public Map<String, Object> getEnrollmentLectureData(int lectureSectionId) {
        Map<String, Object> map = new HashMap<>();

        LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(lectureSectionId);
        LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
        LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

        map.put("leLectureSectionDto", leLectureSectionDto);
        map.put("leLectureDto", leLectureDto);
        map.put("leLecturerDto", leLecturerDto);

        return map;
    }

    // 수강 신청
    public void enrollmentInLecture(LeEnrollmentDto leEnrollmentDto) {
        leEduStudentSqlMapper.insertEnrollment(leEnrollmentDto);

        // LeEnrollmentDto leEnrollmentDto = leEduStudentSqlMapper.findEnrollmentById(enrollmentId);
        // System.out.println(leEnrollmentDto);

        leEduStudentSqlMapper.insertPayment(leEnrollmentDto.getId());
    }

    // 환불 신청
    public void refundLecture(LeRefundDto leRefundDto) {
        leEduStudentSqlMapper.insertRefund(leRefundDto);

        
    }

    // 환불 신청 페이지 정보 보여주기
    public Map<String, Object> getRefundLectureData(int paymentId) {
        Map<String, Object> map = new HashMap<>();

        LePaymentDto lePaymentDto = leEduStudentSqlMapper.findPaymentById(paymentId);
        LeEnrollmentDto leEnrollmentDto = leEduStudentSqlMapper.findEnrollmentById(lePaymentDto.getEnrollmentId());
        LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
        LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
        LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

        map.put("lePaymentDto", lePaymentDto);
        map.put("leEnrollmentDto", leEnrollmentDto);
        map.put("leLectureSectionDto", leLectureSectionDto);
        map.put("leLectureDto", leLectureDto);
        map.put("leLecturerDto", leLecturerDto);

        return map;
    }

    // 학생 id로 환불 리스트 가져오기
    public List<Map<String, Object>> getRefundListByStudentId(int studentId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeRefundDto> leRefundDtoList = leEduStudentSqlMapper.findRefundData(studentId);

        for(LeRefundDto leRefundDto : leRefundDtoList) {
            Map<String, Object> map = new HashMap<>();

            LePaymentDto lePaymentDto = leEduStudentSqlMapper.findPaymentById(leRefundDto.getPaymentId());
            LeEnrollmentDto leEnrollmentDto = leEduStudentSqlMapper.findEnrollmentById(lePaymentDto.getEnrollmentId());
            LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
            LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

            map.put("leRefundDto", leRefundDto);
            map.put("lePaymentDto", lePaymentDto);
            map.put("leEnrollmentDto", leEnrollmentDto);
            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);

            dataList.add(map);
        }

        return dataList;
    }

    // 환불 클릭시 보일 데이터
    public Map<String, Object> getRefundModalInfoData(int paymentId) {
        Map<String, Object> map = new HashMap<>();

        LePaymentDto lePaymentDto = leEduStudentSqlMapper.findPaymentById(paymentId);
        LeEnrollmentDto leEnrollmentDto = leEduStudentSqlMapper.findEnrollmentById(lePaymentDto.getEnrollmentId());
        LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
        LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
        LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

        map.put("lePaymentDto", lePaymentDto);
        map.put("leEnrollmentDto", leEnrollmentDto);
        map.put("leLectureSectionDto", leLectureSectionDto);
        map.put("leLectureDto", leLectureDto);
        map.put("leLecturerDto", leLecturerDto);

        return map;
    }

    // 과목별 시험 리스트
    public List<LeExamDto> getLectureExamList(int enrollmentId) {
        return leEduStudentSqlMapper.findLectureExamList(enrollmentId);
    }

    // 시험 페이지에서의 과목 정보 가져오기
    public Map<String, Object> getExamLectureData(int id) {
        Map<String, Object> map = new HashMap<>();
        
        LeExamDto leExamDto = leEduStudentSqlMapper.findExamById(id);
        LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leExamDto.getLectureSectionId());
        LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
        LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

        map.put("leExamDto", leExamDto);
        map.put("leLectureSectionDto", leLectureSectionDto);
        map.put("leLectureDto", leLectureDto);
        map.put("leLecturerDto", leLecturerDto);

        return map;
    }

    // 시험별 시험 문제들 가져오기
    public List<LeQuestionDto> getExamQuestionList(int examId) {
        return leEduStudentSqlMapper.findExamQuestionById(examId);
    }

    // 시험 답안 제출
    public void insertExamAnswer(List<LeAnswerSubmissionDto> list) {
        leEduStudentSqlMapper.insertExamAnswer(list);
    }

    // 시험 id로 수강 정보 가져오기
    public LeEnrollmentDto getEnrollmentDataByExamId(int examId) {
        return leEduStudentSqlMapper.findEnrollmentByExamId(examId);
    }

    // 과목 별 과제 목록 가져오기
    public List<LeAssignmentDto> getLectureAssignmentList(int enrollmentId) {
        return leEduStudentSqlMapper.findLectureAssignmenList(enrollmentId);
    }

    // 과제 페이지에서의 과목 정보 가져오기
    public Map<String, Object> getAssignmentLectureData(int id) {
        Map<String, Object> map = new HashMap<>();
        
        LeAssignmentDto leAssignmentDto = leEduStudentSqlMapper.findAssignmentById(id);
        LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leAssignmentDto.getLectureSectionId());
        LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
        LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

        map.put("leAssignmentDto", leAssignmentDto);
        map.put("leLectureSectionDto", leLectureSectionDto);
        map.put("leLectureDto", leLectureDto);
        map.put("leLecturerDto", leLecturerDto);

        return map;
    }

    // 과제 제출
    public void insertAssignmentAnswer(LeAssignmentSubmissionDto leAssignmentSubmissionDto) {
        leEduStudentSqlMapper.insertAssignmentAnswer(leAssignmentSubmissionDto);
    }

    // 시험 id로 수강 정보 가져오기
    public LeEnrollmentDto getEnrollmentDataByAssignmentId(int assignmentId) {
        return leEduStudentSqlMapper.findEnrollmentByAssignmentId(assignmentId);
    }

    // 강의 id로 해당 설문 리스트 가져오기
    public List<LeLectureEvaluationQuestionDto> getLectureEvaluationQuestionList(int enrollmentId) {
        return leEduStudentSqlMapper.findLectureEvaluationQuestionByEnrollmentId(enrollmentId);
    }

    // 강의 id로 해당 설문 리스트 중 텍스트 부분 가져오기
    public LeLectureEvaluationQuestionDto getLectureEvaluationQuestionText(int enrollmentId) {
        return leEduStudentSqlMapper.findLectureEvaluationQuestionTextByEnrollmentId(enrollmentId);
    }

    // 설문 제출
    public void insertLectureEvaluationAnswers(List<LeLectureEvaluationAnswerDto> list) {
        leEduStudentSqlMapper.insertLectureEvaluationAnswers(list);
    }
    
}
