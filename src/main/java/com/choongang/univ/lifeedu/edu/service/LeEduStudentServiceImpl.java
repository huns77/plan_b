package com.choongang.univ.lifeedu.edu.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
            List<LeLectureTimeDto> leLectureTimeList = leEduStudentSqlMapper.findLectureTimeByLectureSectionId(leLectureSectionDto.getId());

            boolean enrollmentLectureStatus;

            if(leEduStudentSqlMapper.findCheckLectureApplied(studentId, leLectureSectionDto.getId()) > 0) {
                enrollmentLectureStatus = true;
            }
            else {
                enrollmentLectureStatus = false;
            }

            map.put("enrollmentLectureStatus", enrollmentLectureStatus);

            boolean lecturePeopleCount;

            int appliedPeople = leEduStudentSqlMapper.findLectureAppliedCount(leLectureSectionDto.getId());

            if(appliedPeople == leLectureSectionDto.getMaxEnrollment()) {
                lecturePeopleCount = true;
            }
            else {
                lecturePeopleCount = false;
            }
            map.put("lecturePeopleCount", lecturePeopleCount);

            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);
            map.put("lectureAppliedPeople", lectureAppliedPeople);
            map.put("leLectureTimeList", leLectureTimeList);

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
    public Map<String, Object> getEnrollmentLectureData(int lectureSectionId, int studentId) {
        Map<String, Object> map = new HashMap<>();

        LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(lectureSectionId);
        LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
        LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

        boolean enrollmentLectureStatus = true;

        if(leEduStudentSqlMapper.findLectureApplied(studentId, lectureSectionId) != null) {
            enrollmentLectureStatus = true;
        }
        else {
            enrollmentLectureStatus = false;
        }

        map.put("leLectureSectionDto", leLectureSectionDto);
        map.put("leLectureDto", leLectureDto);
        map.put("leLecturerDto", leLecturerDto);
        map.put("enrollmentLectureStatus", enrollmentLectureStatus);

        // System.out.println("enrollmentLectureStatus - " + enrollmentLectureStatus);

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

    // 요일 문자열 "월", "화" 등을 정수로 변환 (1~7)
    // private int getDayIndexKor(String kor) {
    //     switch (kor) {
    //         case "월": return 1;
    //         case "화": return 2;
    //         case "수": return 3;
    //         case "목": return 4;
    //         case "금": return 5;
    //         case "토": return 6;
    //         case "일": return 7;
    //         default: throw new IllegalArgumentException("잘못된 요일: " + kor);
    //     }
    // }

    // java.time.DayOfWeek → 1~7 정수로
    // private int getDayIndex(DayOfWeek dayOfWeek) {
    //     return dayOfWeek.getValue(); // 월:1, ..., 일:7
    // }

    // 강의에 대한 출결 리스트
    // public List<Map<String, Object>> getAttendenceList(int enrollmentId) {
    //     List<Map<String, Object>> result = new ArrayList<>();

    //     List<LeAttendenceDto> attendList = leEduStudentSqlMapper.findAttendenceByEnrollmentId(enrollmentId);
    //     LeEnrollmentDto enrollment = leEduStudentSqlMapper.findEnrollmentById(enrollmentId);
    //     LeLectureSectionDto section = leEduStudentSqlMapper.findLectureSectionById(enrollment.getLectureSectionId());
    //     List<LeLectureTimeDto> timeList = leEduStudentSqlMapper.findLectureTimeByLectureSectionId(section.getId());

    //     if (timeList.isEmpty()) return result;

    //     LocalDate startDate = section.getStartDate();

    //     for (LeAttendenceDto att : attendList) {
    //         int sessionNo = att.getSessionNo();

    //         // 시간표는 주차별 반복되므로 (차시 - 1) % n 개로 매칭
    //         LeLectureTimeDto time = timeList.get((sessionNo - 1) % timeList.size());

    //         // 요일 문자열 그대로 사용 (월, 화, ...)
    //         String dayKor = time.getDayOfWeek();

    //         // 요일을 기준으로 해당 주차의 수업 날짜 계산
    //         int baseWeek = (sessionNo - 1) / timeList.size();
    //         int startDay = getDayIndex(startDate.getDayOfWeek());  // ex. MON → 1
    //         int lectureDay = getDayIndexKor(dayKor);                // ex. "월" → 1

    //         int daysOffset = (lectureDay - startDay + 7) % 7;
    //         LocalDate firstLectureDate = startDate.plusDays(daysOffset);
    //         LocalDate sessionDate = firstLectureDate.plusWeeks(baseWeek);

    //         Map<String, Object> map = new HashMap<>();
    //         map.put("sessionNo", sessionNo);
    //         map.put("date", sessionDate.toString());
    //         map.put("dayOfWeek", dayKor);  // 그대로 월, 화, 수
    //         map.put("startTime", time.getStartTime());
    //         map.put("endTime", time.getEndTime());
    //         map.put("status", att.getStatus());

    //         result.add(map);
    //     }

    //     return result;
    // }

    // 강의에 대한 과제 점수 리스트
    public List<Map<String, Object>> getScoreAssignmentList(int studentId, int lectureSectionId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeAssignmentDto> leAssignmentList = leEduStudentSqlMapper.findAssignmentScoreList(studentId, lectureSectionId);

        for(LeAssignmentDto leAssignmentDto : leAssignmentList) {
            Map<String, Object> map = new HashMap<>();

            LeAssignmentSubmissionDto leAssignmentSubmissionDto = leEduStudentSqlMapper.findAssignmentSubmissionByAssignmentIdAndStudentId(studentId, leAssignmentDto.getId());

            map.put("leAssignmentSubmissionDto", leAssignmentSubmissionDto);
            map.put("leAssignmentDto", leAssignmentDto);

            dataList.add(map);
        }

        return dataList;
    }

    // 수강 id로 분반 정보 가져오기
    public LeLectureSectionDto getLectureDataByErollmentId(int enrollmentId) {
        return leEduStudentSqlMapper.findLectureSectionDataByEnrollmentId(enrollmentId);
    }
    
    // 강의에 대한 시험 점수 리스트
    public List<Map<String, Object>> getScoreExamList(int studentId, int lectureSectionId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeExamDto> leExamList = leEduStudentSqlMapper.findExamScoreList(lectureSectionId);

        for(LeExamDto leExamDto : leExamList) {
            Map<String, Object> map1 = new HashMap<>();

            List<LeQuestionDto> leQuestionList = leEduStudentSqlMapper.findQuestionByExamId(leExamDto.getId());

            List<Map<String, Object>> examQuestionData = new ArrayList<>();

            int totalScore = 0;
            int receivedScore = 0;

            for(LeQuestionDto leQuestionDto : leQuestionList) {
                Map<String, Object> map2 = new HashMap<>();

                LeAnswerSubmissionDto leAnswerSubmissionDto = leEduStudentSqlMapper.findExamSubmissionByQuestionIdAndStudentId(studentId, leQuestionDto.getId());

                totalScore += leQuestionDto.getScore();

                // 정답 비교 및 점수 계산
                if (leQuestionDto.getAnswer().equals(leAnswerSubmissionDto.getAnswer())) {
                    receivedScore += leQuestionDto.getScore();
                }

                map2.put("leQuestionDto", leQuestionDto);
                map2.put("leAnswerSubmissionDto", leAnswerSubmissionDto);

                examQuestionData.add(map2);
            }

            map1.put("examQuestionData", examQuestionData);
            map1.put("leExamDto", leExamDto);
            map1.put("totalScore", totalScore);
            map1.put("receivedScore", receivedScore);

            dataList.add(map1);
        }

        return dataList;
    }

    // 분반별로 게시글 찾기
    public List<LeLectureArticleDto> getLectureArticleList(int enrollmentId) {
        return leEduStudentSqlMapper.findLectureArticleByEnrollmentId(enrollmentId);
    }

    // 분반별 출결들 찾기
    // public List<LeAttendenceDto> getLectureAttendenceList(int studentId, int enrollmentId) {
    //     List<LeAttendenceDto> leAttendenceList = leEduStudentSqlMapper.findLectureAttnedenceCheck(studentId, enrollmentId);

    //     return leAttendenceList;
    // }
    private DayOfWeek convertToDayOfWeek(String day) {
        switch (day.toUpperCase()) {
            case "MON": return DayOfWeek.MONDAY;
            case "TUE": return DayOfWeek.TUESDAY;
            case "WED": return DayOfWeek.WEDNESDAY;
            case "THU": return DayOfWeek.THURSDAY;
            case "FRI": return DayOfWeek.FRIDAY;
            case "SAT": return DayOfWeek.SATURDAY;
            case "SUN": return DayOfWeek.SUNDAY;
            default: throw new IllegalArgumentException("지원하지 않는 요일 코드: " + day);
        }
    }


    // 분반별 출결 찾아서 차시/요일 맞추기
    public List<Map<String, Object>> getLectureAttendenceData(int enrollmentId) {
        List<LeLectureTimeDto> leLectureTimeList = leEduStudentSqlMapper.findLectureTimeByEnrollmentId(enrollmentId);
        LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionDataByEnrollmentId(enrollmentId);
        List<LeAttendenceDto> leAttendenceList = leEduStudentSqlMapper.findAttendenceByEnrollmentId(enrollmentId);
        int leAttendenceCount = leEduStudentSqlMapper.findLectureAttendenceCount(enrollmentId);

        List<Map<String, Object>> dataList = new ArrayList<>();

        // 시작 날짜와 총 차시 
        LocalDate startDate = leLectureSectionDto.getStartDate();

        // 출력할 요일 리스트
        List<DayOfWeek> targetDays = new ArrayList<>();

        for (LeLectureTimeDto leLectureTimeDto : leLectureTimeList) {
            try {
                DayOfWeek dayOfWeek = convertToDayOfWeek(leLectureTimeDto.getDayOfWeek());
                targetDays.add(dayOfWeek);
            } catch (IllegalArgumentException e) {
                System.out.println("잘못된 요일 코드: " + leLectureTimeDto.getDayOfWeek());
            }
        }

        // 날짜 포맷터 (예: "yyyy-MM-dd (E)" -> "2025-06-03 (화)")
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.KOREAN);

        int sequence = 1;
        LocalDate currentDate = startDate;

        while (sequence <= leAttendenceCount) {
            if (targetDays.contains(currentDate.getDayOfWeek())) {
                int currentSession = sequence;
                Map<String, Object> map = new HashMap<>();
                map.put("session", currentSession);
                map.put("date", currentDate.format(formatter));
                map.put("day", currentDate.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.KOREAN));

                Optional<LeAttendenceDto> matched = leAttendenceList.stream()
                    .filter(dto -> dto.getSessionNo() == currentSession)
                    .findFirst();

                map.put("status", matched.map(LeAttendenceDto::getStatus).orElse("미입력"));

                dataList.add(map);
                sequence++;
            }
            currentDate = currentDate.plusDays(1);
        }


        Collections.reverse(dataList);
        return dataList;

    }



    // 분반별 설문 답변 제출 했는지
    public boolean getLectureEvaluationAnswerCheck(int studentId, int enrollmentId) {
        int leLectureEvaluationAnswerCount = leEduStudentSqlMapper.findLectureEvaluationAnswerCheck(studentId, enrollmentId);

        if(leLectureEvaluationAnswerCount > 0) {
            return true;
        }
        else {
            return false;
        }
    }

    // 분반별 설문 있는지 확인
    public boolean getLectureEvaluationQuestionCheck(int enrollmentId) {
        int leLectureEvaluationQuestionCount = leEduStudentSqlMapper.findLectureEvaluationQuestionCheck(enrollmentId);

        if(leLectureEvaluationQuestionCount > 0) {
            return true;
        }
        else {
            return false;
        }
    }
    

}

