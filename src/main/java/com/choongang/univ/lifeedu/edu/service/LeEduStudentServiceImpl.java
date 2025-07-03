package com.choongang.univ.lifeedu.edu.service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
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

            int examCount = leEduStudentSqlMapper.findExamCountByLectureSectionId(leLectureSectionDto.getId());
            int assignmentCount = leEduStudentSqlMapper.findAssignmentCountByLectureSectionId(leLectureSectionDto.getId());
            int articleCount = leEduStudentSqlMapper.findArticleCountByLectureSectionId(leLectureSectionDto.getId());

            List<Map<String, Object>> leLectureTime = new ArrayList<>();

            for(LeLectureTimeDto leLectureTimeDto : leLectureTimeList) {
                Map<String, Object> map1 = new HashMap<>();

                if(leLectureTimeDto.getDayOfWeek().equals("MON")) {
                    map1.put("day", "월");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("TUE")) {
                    map1.put("day", "화");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("WED")) {
                    map1.put("day", "수");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("THU")) {
                    map1.put("day", "목");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("FRI")) {
                    map1.put("day", "금");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("SAT")) {
                    map1.put("day", "토");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("SUN")) {
                    map1.put("day", "일");
                }

                map1.put("classroomId", leLectureTimeDto.getClassroomId());
                map1.put("startTime", leLectureTimeDto.getStartTime());
                map1.put("endTime", leLectureTimeDto.getEndTime());

                leLectureTime.add(map1);
            }

            map.put("leLectureTime", leLectureTime);

            map.put("examCount", examCount);
            map.put("assignmentCount", assignmentCount);
            map.put("articleCount", articleCount);

            map.put("leEnrollmentDto", leEnrollmentDto);
            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);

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

            List<Map<String, Object>> leLectureTime = new ArrayList<>();

            for(LeLectureTimeDto leLectureTimeDto : leLectureTimeList) {
                Map<String, Object> map1 = new HashMap<>();

                if(leLectureTimeDto.getDayOfWeek().equals("MON")) {
                    map1.put("day", "월");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("TUE")) {
                    map1.put("day", "화");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("WED")) {
                    map1.put("day", "수");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("THU")) {
                    map1.put("day", "목");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("FRI")) {
                    map1.put("day", "금");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("SAT")) {
                    map1.put("day", "토");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("SUN")) {
                    map1.put("day", "일");
                }

                map1.put("classroomId", leLectureTimeDto.getClassroomId());
                map1.put("startTime", leLectureTimeDto.getStartTime());
                map1.put("endTime", leLectureTimeDto.getEndTime());

                leLectureTime.add(map1);
            }

            map.put("leLectureTime", leLectureTime);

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

            int examCount = leEduStudentSqlMapper.findExamCountByLectureSectionId(leLectureSectionDto.getId());
            int assignmentCount = leEduStudentSqlMapper.findAssignmentCountByLectureSectionId(leLectureSectionDto.getId());
            int articleCount = leEduStudentSqlMapper.findArticleCountByLectureSectionId(leLectureSectionDto.getId());

            List<Map<String, Object>> leLectureTime = new ArrayList<>();

            for(LeLectureTimeDto leLectureTimeDto : leLectureTimeList) {
                Map<String, Object> map1 = new HashMap<>();

                if(leLectureTimeDto.getDayOfWeek().equals("MON")) {
                    map1.put("day", "월");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("TUE")) {
                    map1.put("day", "화");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("WED")) {
                    map1.put("day", "수");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("THU")) {
                    map1.put("day", "목");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("FRI")) {
                    map1.put("day", "금");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("SAT")) {
                    map1.put("day", "토");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("SUN")) {
                    map1.put("day", "일");
                }

                map1.put("classroomId", leLectureTimeDto.getClassroomId());
                map1.put("startTime", leLectureTimeDto.getStartTime());
                map1.put("endTime", leLectureTimeDto.getEndTime());

                leLectureTime.add(map1);
            }

            map.put("leLectureTime", leLectureTime);

            map.put("examCount", examCount);
            map.put("assignmentCount", assignmentCount);
            map.put("articleCount", articleCount);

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
    public List<Map<String, Object>> getLectureApplyList(int studentId, String condition, String keyword) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeLectureSectionDto> leLectureSectionDtoList = leEduStudentSqlMapper.findLectureApplyList(condition, keyword);

        for (LeLectureSectionDto leLectureSectionDto : leLectureSectionDtoList) {
            LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

            // 🔍 검색 조건 필터링
            boolean isMatch = true;
            if (condition != null && keyword != null && !keyword.trim().isEmpty()) {
                switch (condition) {
                    case "title":
                        isMatch = leLectureDto.getTitle().toLowerCase().contains(keyword.toLowerCase());
                        break;
                    case "lecturer":
                        isMatch = leLecturerDto.getName().toLowerCase().contains(keyword.toLowerCase());
                        break;
                }
            }

            if (!isMatch) continue;

            Map<String, Object> map = new HashMap<>();
            List<LeLectureTimeDto> leLectureTimeList = leEduStudentSqlMapper.findLectureTimeByLectureSectionId(leLectureSectionDto.getId());

            map.put("leLectureDto", leLectureDto);
            map.put("leLectureSectionDto", leLectureSectionDto);
            map.put("leLecturerDto", leLecturerDto);
            map.put("leLectureTimeList", leLectureTimeList);

            int lectureAppliedPeople = leEduStudentSqlMapper.findLectureApplyCountPeople(leLectureSectionDto.getId());
            map.put("lectureAppliedPeople", lectureAppliedPeople);

            // 신청 여부
            boolean enrollmentLectureStatus = leEduStudentSqlMapper.findCheckLectureApplied(studentId, leLectureSectionDto.getId()) > 0;
            map.put("enrollmentLectureStatus", enrollmentLectureStatus);

            // 정원 마감 여부
            int appliedPeople = leEduStudentSqlMapper.findLectureAppliedCount(leLectureSectionDto.getId());
            boolean lecturePeopleCount = appliedPeople >= leLectureSectionDto.getMaxEnrollment();
            map.put("lecturePeopleCount", lecturePeopleCount);

            // 요일/시간 포맷 추가
            List<Map<String, Object>> leLectureTime = new ArrayList<>();
            for (LeLectureTimeDto leLectureTimeDto : leLectureTimeList) {
                Map<String, Object> map1 = new HashMap<>();
                map1.put("day", convertDayOfWeek(leLectureTimeDto.getDayOfWeek()));
                map1.put("classroomId", leLectureTimeDto.getClassroomId());
                map1.put("startTime", leLectureTimeDto.getStartTime());
                map1.put("endTime", leLectureTimeDto.getEndTime());
                leLectureTime.add(map1);
            }
            map.put("leLectureTime", leLectureTime);

            dataList.add(map);
        }

        return dataList;
    }

    private String convertDayOfWeek(String dayCode) {
        switch (dayCode) {
            case "MON": return "월";
            case "TUE": return "화";
            case "WED": return "수";
            case "THU": return "목";
            case "FRI": return "금";
            case "SAT": return "토";
            case "SUN": return "일";
            default: return "-";
        }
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
            List<LeLectureTimeDto> leLectureTimeList = leEduStudentSqlMapper.findLectureTimeByLectureSectionId(leLectureSectionDto.getId());

            List<Map<String, Object>> leLectureTime = new ArrayList<>();

            for(LeLectureTimeDto leLectureTimeDto : leLectureTimeList) {
                Map<String, Object> map1 = new HashMap<>();

                if(leLectureTimeDto.getDayOfWeek().equals("MON")) {
                    map1.put("day", "월");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("TUE")) {
                    map1.put("day", "화");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("WED")) {
                    map1.put("day", "수");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("THU")) {
                    map1.put("day", "목");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("FRI")) {
                    map1.put("day", "금");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("SAT")) {
                    map1.put("day", "토");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("SUN")) {
                    map1.put("day", "일");
                }

                map1.put("classroomId", leLectureTimeDto.getClassroomId());
                map1.put("startTime", leLectureTimeDto.getStartTime());
                map1.put("endTime", leLectureTimeDto.getEndTime());

                leLectureTime.add(map1);
            }

            map.put("leLectureTime", leLectureTime);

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
            List<LeLectureTimeDto> leLectureTimeList = leEduStudentSqlMapper.findLectureTimeByLectureSectionId(leLectureSectionDto.getId());

            List<Map<String, Object>> leLectureTime = new ArrayList<>();

            for(LeLectureTimeDto leLectureTimeDto : leLectureTimeList) {
                Map<String, Object> map1 = new HashMap<>();

                if(leLectureTimeDto.getDayOfWeek().equals("MON")) {
                    map1.put("day", "월");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("TUE")) {
                    map1.put("day", "화");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("WED")) {
                    map1.put("day", "수");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("THU")) {
                    map1.put("day", "목");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("FRI")) {
                    map1.put("day", "금");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("SAT")) {
                    map1.put("day", "토");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("SUN")) {
                    map1.put("day", "일");
                }

                map1.put("classroomId", leLectureTimeDto.getClassroomId());
                map1.put("startTime", leLectureTimeDto.getStartTime());
                map1.put("endTime", leLectureTimeDto.getEndTime());

                leLectureTime.add(map1);
            }

            map.put("leLectureTime", leLectureTime);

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

            List<LeLectureTimeDto> leLectureTimeList = leEduStudentSqlMapper.findLectureTimeByLectureSectionId(leLectureSectionDto.getId());

            List<Map<String, Object>> leLectureTime = new ArrayList<>();

            for(LeLectureTimeDto leLectureTimeDto : leLectureTimeList) {
                Map<String, Object> map1 = new HashMap<>();

                if(leLectureTimeDto.getDayOfWeek().equals("MON")) {
                    map1.put("day", "월");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("TUE")) {
                    map1.put("day", "화");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("WED")) {
                    map1.put("day", "수");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("THU")) {
                    map1.put("day", "목");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("FRI")) {
                    map1.put("day", "금");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("SAT")) {
                    map1.put("day", "토");
                }
                else if(leLectureTimeDto.getDayOfWeek().equals("SUN")) {
                    map1.put("day", "일");
                }

                map1.put("classroomId", leLectureTimeDto.getClassroomId());
                map1.put("startTime", leLectureTimeDto.getStartTime());
                map1.put("endTime", leLectureTimeDto.getEndTime());

                leLectureTime.add(map1);
            }

            map.put("leLectureTime", leLectureTime);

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

        LeRefundDto leRefundDto = leEduStudentSqlMapper.findRefundByPaymentId(paymentId);

        if(leRefundDto != null) {
            map.put("leRefundDto", leRefundDto);
        }
        else {
            map.put("leRefundDto", null);
        }

        map.put("lePaymentDto", lePaymentDto);
        map.put("leEnrollmentDto", leEnrollmentDto);
        map.put("leLectureSectionDto", leLectureSectionDto);
        map.put("leLectureDto", leLectureDto);
        map.put("leLecturerDto", leLecturerDto);

        return map;
    }

    // 과목별 시험 리스트
    // public List<LeExamDto> getLectureExamList(int enrollmentId) {
    //     return leEduStudentSqlMapper.findLectureExamList(enrollmentId);
    // }

    public List<Map<String, Object>> getExamScoreList(int enrollmentId, int studentId) {
        List<Map<String, Object>> list = leEduStudentSqlMapper.findCalculatedExamScoreList(enrollmentId, studentId);
        // System.out.println("dsfsd - " + list);

        for (Map<String, Object> exam : list) {
            BigDecimal scoreDecimal = (BigDecimal) exam.get("score");
            int score = (scoreDecimal != null) ? scoreDecimal.intValue() : -1;  // -1: 미응시
            exam.put("score", score);
        }

        return list;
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

    // 시험 상태들 확인
    public Map<String, Object> getExamStatus(int examId, int studentId) {
        Map<String, Object> map = new HashMap<>();

        // 시험 정보 조회 (end_time 포함)
        LeExamDto exam = leEduStudentSqlMapper.findExamById(examId);
        if (exam == null) {
            map.put("status", "NOT_FOUND");
            return map;
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime endTime = exam.getEndTime();  // LocalDateTime으로 매핑돼 있어야 함

        // 문제 존재 여부
        int questionExists = leEduStudentSqlMapper.findExamQuestionExists(examId);
        map.put("hasQuestion", questionExists > 0);
        map.put("endTime", endTime);

        // 문제 없으면 바로 리턴
        if (questionExists == 0) {
            map.put("status", "NO_QUESTION");
            return map;
        }

        // 제출 여부
        List<LeAnswerSubmissionDto> submissionList = leEduStudentSqlMapper.findExamQuestionSubmitCheck(examId, studentId);
        boolean isSubmitted = submissionList != null && !submissionList.isEmpty();
        map.put("isSubmitted", isSubmitted);

        // 상태 판단
        if (isSubmitted) {
            map.put("status", "SUBMITTED");
        } else if (endTime.isBefore(now)) {
            map.put("status", "EXPIRED");
        } else {
            map.put("status", "AVAILABLE");
        }

        return map;
    }


    // 시험 id로 수강 정보 가져오기
    public LeEnrollmentDto getEnrollmentDataByExamId(int examId, int studentId) {
        return leEduStudentSqlMapper.findEnrollmentByExamId(examId, studentId);
    }

    // 과목 별 과제 목록 가져오기
    public List<Map<String, Object>> getAssignmentScoreList(int enrollmentId, int studentId) {
        return leEduStudentSqlMapper.findAssignmentScoreMapList(enrollmentId, studentId);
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

    // 분반에서 과제 상태들 확인
    public Map<String, Object> getAssignmentStatus(int studentId, int assignmentId) {
        Map<String, Object> map = new HashMap<>();

        // 과제 전체 정보 조회
        LeAssignmentDto assignment = leEduStudentSqlMapper.findAssignmentById(assignmentId);
        if (assignment == null) {
            map.put("status", "NOT_FOUND");
            return map;
        }

        // 마감시간 및 설명 확인
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime endTime = assignment.getEndTime();
        String description = assignment.getDescription();

        map.put("endTime", endTime);
        map.put("hasQuestion", description != null && !description.trim().isEmpty());

        // 설명이 없으면 상태는 'NO_QUESTION'
        if (description == null || description.trim().isEmpty()) {
            map.put("status", "NO_QUESTION");
            return map;
        }

        // 제출 여부 확인
        List<LeAssignmentSubmissionDto> submissionList = leEduStudentSqlMapper.findAssignmentSubmitCheck(assignmentId, studentId);
        boolean isSubmitted = submissionList != null && !submissionList.isEmpty();
        map.put("isSubmitted", isSubmitted);

        // 상태 결정
        if (isSubmitted) {
            map.put("status", "SUBMITTED");
        } else if (endTime.isBefore(now)) {
            map.put("status", "EXPIRED");
        } else {
            map.put("status", "AVAILABLE");
        }

        return map;
    }


    // 시험 id로 수강 정보 가져오기
    public LeEnrollmentDto getEnrollmentDataByAssignmentId(int assignmentId, int studentId) {
        return leEduStudentSqlMapper.findEnrollmentByAssignmentId(assignmentId, studentId);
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

    // 강의에 대한 과제 점수 리스트 - 성적
    // public List<Map<String, Object>> getScoreAssignmentList(int studentId, int enrollmentId) {
    //     List<Map<String, Object>> dataList = new ArrayList<>();

    //     List<LeAssignmentDto> leAssignmentList = leEduStudentSqlMapper.findAssignmentScoreList(studentId, enrollmentId);

    //     for(LeAssignmentDto leAssignmentDto : leAssignmentList) {
    //         Map<String, Object> map = new HashMap<>();

    //         LeAssignmentSubmissionDto leAssignmentSubmissionDto = leEduStudentSqlMapper.findAssignmentSubmissionByAssignmentIdAndStudentId(studentId, leAssignmentDto.getId());

    //         if(leAssignmentSubmissionDto.getReceivedScore() == null) {
    //             continue;
    //         }

    //         map.put("leAssignmentSubmissionDto", leAssignmentSubmissionDto);
    //         map.put("leAssignmentDto", leAssignmentDto);

    //         dataList.add(map);
    //     }

    //     return dataList;
    // }

    public List<Map<String, Object>> getScoreAssignmentList(int studentId, int enrollmentId) {
        return leEduStudentSqlMapper.findAssignmentScoreList(studentId, enrollmentId);
    }


    // 수강 id로 분반 정보 가져오기
    public LeLectureSectionDto getLectureDataByErollmentId(int enrollmentId) {
        return leEduStudentSqlMapper.findLectureSectionDataByEnrollmentId(enrollmentId);
    }
    
    // 강의에 대한 시험 점수 리스트 - 성적
    // public List<Map<String, Object>> getScoreExamList(int studentId, int enrollmentId) {
    //     List<Map<String, Object>> dataList = new ArrayList<>();

    //     List<LeExamDto> leExamList = leEduStudentSqlMapper.findExamScoreList(enrollmentId);

    //     for (LeExamDto leExamDto : leExamList) {
    //         List<LeQuestionDto> leQuestionList = leEduStudentSqlMapper.findQuestionByExamId(leExamDto.getId());

    //         // ❗ 질문이 아예 없으면 포함하지 않음
    //         if (leQuestionList == null || leQuestionList.isEmpty()) {
    //             continue;
    //         }

    //         List<Map<String, Object>> examQuestionData = new ArrayList<>();

    //         int totalScore = 0;
    //         int receivedScore = 0;
    //         boolean hasAnySubmission = false;

    //         for (LeQuestionDto leQuestionDto : leQuestionList) {
    //             Map<String, Object> map2 = new HashMap<>();

    //             // ✅ 시험 총점은 무조건 누적
    //             totalScore += leQuestionDto.getScore();

    //             LeAnswerSubmissionDto leAnswerSubmissionDto =
    //                 leEduStudentSqlMapper.findExamSubmissionByQuestionIdAndStudentId(studentId, leQuestionDto.getId());

    //             if (leAnswerSubmissionDto != null && leAnswerSubmissionDto.getAnswer() != null) {
    //                 hasAnySubmission = true;

    //                 if (leQuestionDto.getAnswer() != null &&
    //                     leQuestionDto.getAnswer().equals(leAnswerSubmissionDto.getAnswer())) {
    //                     receivedScore += leQuestionDto.getScore();
    //                 }
    //             }

    //             map2.put("leQuestionDto", leQuestionDto);
    //             map2.put("leAnswerSubmissionDto", leAnswerSubmissionDto);
    //             examQuestionData.add(map2);
    //         }

    //         // ❗ 하나라도 제출한 게 없다면 리스트에 포함하지 않음
    //         if (!hasAnySubmission) {
    //             continue;
    //         }

    //         Map<String, Object> map1 = new HashMap<>();
    //         map1.put("examQuestionData", examQuestionData);
    //         map1.put("leExamDto", leExamDto);
    //         map1.put("totalScore", totalScore);
    //         map1.put("receivedScore", receivedScore);

    //         dataList.add(map1);
    //     }

    //     return dataList;
    // }

    public List<Map<String, Object>> getScoreExamList(int studentId, int enrollmentId) {
        return leEduStudentSqlMapper.findExamScoreList(studentId, enrollmentId);
    }


    // 분반별로 게시글 찾기
    public List<Map<String, Object>> getLectureArticleList(int enrollmentId) {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeLectureArticleDto> leLectureArticleList = leEduStudentSqlMapper.findLectureArticleByEnrollmentId(enrollmentId);
        
        for(LeLectureArticleDto leLectureArticleDto : leLectureArticleList) {
            Map<String, Object> map = new HashMap<>();

            LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leLectureArticleDto.getLectureSectionId());
            LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
            LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

            map.put("leLectureArticleDto", leLectureArticleDto);
            map.put("leLectureDto", leLectureDto);
            map.put("leLecturerDto", leLecturerDto);
            map.put("leLectureSectionDto", leLectureSectionDto);

            dataList.add(map);
        }

        return dataList;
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
        

        // ✅ 요일 미리 뽑아서 람다에 전달
        // DayOfWeek currentDayOfWeek = currentDate.getDayOfWeek();
        // Optional<LeLectureTimeDto> matchedTime = leLectureTimeList.stream()
        //     .filter(t -> convertToDayOfWeek(t.getDayOfWeek()) == currentDayOfWeek)
        //     .findFirst();

        // map.put("time", matchedTime
        //     .map(t -> t.getStartTime().format(DateTimeFormatter.ofPattern("HH:mm")))
        //     .orElse(null));
// ✅ 시간 추가
    DayOfWeek currentDayOfWeek = currentDate.getDayOfWeek();
    Optional<LeLectureTimeDto> matchedTime = leLectureTimeList.stream()
        .filter(t -> convertToDayOfWeek(t.getDayOfWeek()) == currentDayOfWeek)
        .findFirst();

    map.put("startTime", matchedTime
        .map(t -> t.getStartTime().format(DateTimeFormatter.ofPattern("HH:mm")))
        .orElse(null));

    map.put("endTime", matchedTime
        .map(t -> t.getEndTime().format(DateTimeFormatter.ofPattern("HH:mm")))
        .orElse(null));
        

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
    
    // 강의 신청에서 과목 이름 클릭하면 나오는 정보들
    public Map<String, Object> getLectureData(int lectureSectionId) {
        Map<String, Object> map = new HashMap<>();

        LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(lectureSectionId);
        List<LeLectureTimeDto> leLectureTimeList = leEduStudentSqlMapper.findLectureTimeByLectureSectionId(lectureSectionId);
        LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
        LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

        List<Map<String, Object>> leLectureTime = new ArrayList<>();

        for(LeLectureTimeDto leLectureTimeDto : leLectureTimeList) {
            Map<String, Object> map1 = new HashMap<>();

            if(leLectureTimeDto.getDayOfWeek().equals("MON")) {
                map1.put("day", "월");
            }
            else if(leLectureTimeDto.getDayOfWeek().equals("TUE")) {
                map1.put("day", "화");
            }
            else if(leLectureTimeDto.getDayOfWeek().equals("WED")) {
                map1.put("day", "수");
            }
            else if(leLectureTimeDto.getDayOfWeek().equals("THU")) {
                map1.put("day", "목");
            }
            else if(leLectureTimeDto.getDayOfWeek().equals("FRI")) {
                map1.put("day", "금");
            }
            else if(leLectureTimeDto.getDayOfWeek().equals("SAT")) {
                map1.put("day", "토");
            }
            else if(leLectureTimeDto.getDayOfWeek().equals("SUN")) {
                map1.put("day", "일");
            }

            map1.put("classroomId", leLectureTimeDto.getClassroomId());
            map1.put("startTime", leLectureTimeDto.getStartTime());
            map1.put("endTime", leLectureTimeDto.getEndTime());

            leLectureTime.add(map1);
        }

        map.put("leLectureTime", leLectureTime);

        map.put("leLectureSectionDto", leLectureSectionDto);
        // map.put("leLectureTimeList", leLectureTimeList);
        map.put("leLectureDto", leLectureDto);
        map.put("leLecturerDto", leLecturerDto);

        return map;
    }

    // 강의 신청에서 과목 이름 클릭하면 나오는 정보들 - 수강 id로
    public Map<String, Object> getLectureData2(int enrollmentId) {
        Map<String, Object> map = new HashMap<>();

        LeEnrollmentDto leEnrollmentDto = leEduStudentSqlMapper.findEnrollmentById(enrollmentId);
        LeLectureSectionDto leLectureSectionDto = leEduStudentSqlMapper.findLectureSectionById(leEnrollmentDto.getLectureSectionId());
        List<LeLectureTimeDto> leLectureTimeList = leEduStudentSqlMapper.findLectureTimeByLectureSectionId(leLectureSectionDto.getId());
        LeLectureDto leLectureDto = leEduStudentSqlMapper.findLectureById(leLectureSectionDto.getLectureId());
        LeLecturerDto leLecturerDto = leEduStudentSqlMapper.findLecturerById(leLectureDto.getLecturerId());

        List<Map<String, Object>> leLectureTime = new ArrayList<>();

        for(LeLectureTimeDto leLectureTimeDto : leLectureTimeList) {
            Map<String, Object> map1 = new HashMap<>();

            if(leLectureTimeDto.getDayOfWeek().equals("MON")) {
                map1.put("day", "월");
            }
            else if(leLectureTimeDto.getDayOfWeek().equals("TUE")) {
                map1.put("day", "화");
            }
            else if(leLectureTimeDto.getDayOfWeek().equals("WED")) {
                map1.put("day", "수");
            }
            else if(leLectureTimeDto.getDayOfWeek().equals("THU")) {
                map1.put("day", "목");
            }
            else if(leLectureTimeDto.getDayOfWeek().equals("FRI")) {
                map1.put("day", "금");
            }
            else if(leLectureTimeDto.getDayOfWeek().equals("SAT")) {
                map1.put("day", "토");
            }
            else if(leLectureTimeDto.getDayOfWeek().equals("SUN")) {
                map1.put("day", "일");
            }

            map1.put("classroomId", leLectureTimeDto.getClassroomId());
            map1.put("startTime", leLectureTimeDto.getStartTime());
            map1.put("endTime", leLectureTimeDto.getEndTime());

            leLectureTime.add(map1);
        }

        map.put("leLectureTime", leLectureTime);

        map.put("leEnrollmentDto", leEnrollmentDto);
        map.put("leLectureSectionDto", leLectureSectionDto);
        // map.put("leLectureTimeList", leLectureTimeList);
        map.put("leLectureDto", leLectureDto);
        map.put("leLecturerDto", leLecturerDto);

        return map;
    }

    // 시험 id로 해당 강의 정보 가져오기
    public LeLectureDto getLectureDataByExamId(int examId, int studentId) {
        return leEduStudentSqlMapper.findLectureDataByExamId(examId, studentId);
    }

    // 과제 id로 해당 강의 정보 가져오기
    public LeLectureDto getLectureDataByAssignmentId(int assignmentId, int studentId) {
        return leEduStudentSqlMapper.findLectureDataByAssignmentId(assignmentId, studentId);
    }

    // 출석 성적 가져오기
    public Map<String, Object> getScoreAttendance(int studentId, int enrollmentId) {
        return leEduStudentSqlMapper.findAttendanceScoreList(studentId, enrollmentId);

    }

    // 조회수 올리는 메소드
    public void updateReadCount(int lectureArticleId) {
        leEduStudentSqlMapper.updateReadCountByArticleId(lectureArticleId);
    }

    // 게시글 정보 찾기
    public LeLectureArticleDto getLectureArticleDto(int lectureArticleI) {
        return leEduStudentSqlMapper.findLectureArticleById(lectureArticleI);
    }

    // 시험 id로 시험 정보 가져오기
    public LeExamDto getExamDto(int examId) {
        return leEduStudentSqlMapper.findExamById(examId);
    } 

    // 수료 여부 확인
    public LeEnrollmentDto getLectureIsPass(int studentId, int enrollmentId) {
        return leEduStudentSqlMapper.findLectureIsPass(studentId, enrollmentId);
    }

}

