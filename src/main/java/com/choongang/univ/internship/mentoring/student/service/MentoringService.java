package com.choongang.univ.internship.mentoring.student.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.mentoring.dto.InternshipMentoringDeleteArticleDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringInfoDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringMatchingDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringReviewDto;
import com.choongang.univ.internship.mentoring.student.mapper.MentoringSqlMapper;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;

@Service
public class MentoringService {

    @Autowired
    private MentoringSqlMapper mentoringSqlMapper;

    // 멘티/멘토 구인글 작성
    public void writeArticle(InternshipMentoringDto internshipMentoringDto) {
        mentoringSqlMapper.createArticle(internshipMentoringDto);
    }

    // 멘토링 추가정보 등록하기
    public void registerMentoringInfo(InternshipMentoringInfoDto internshipMentoringInfoDto) {
        mentoringSqlMapper.createMentoringInfo(internshipMentoringInfoDto);
    }

    // 멘토 구하는 글목록 가져오기
    public List<Map<String, Object>> getMentorArticleList(HttpSession session) {

        List<InternshipMentoringDto> articleList = mentoringSqlMapper.findMentorArticleList();

        List<Map<String, Object>> dataList = new ArrayList<>();

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        InternshipMentoringInfoDto loginUser = mentoringSqlMapper
                .getMentoringInfoByStudentId(sessionStudentDto.getId());

        for (InternshipMentoringDto article : articleList) {

            if ("mentor".equals(article.getWriterType())) {
                continue;
            }

            InternshipMentoringInfoDto info = mentoringSqlMapper.findMentoringInfoById(article.getMentoringInfoId());
            if (info == null)
                continue;

            StudentDto thisStudent = mentoringSqlMapper.findStudentDtoById(info.getStudentId());
            if (thisStudent == null)
                continue;

            Map<String, Object> map = new HashMap<>();

            DepartmentDto departmentDto = mentoringSqlMapper.getDepartmentByMajorId(thisStudent.getMajor());
            if (departmentDto == null)
                continue;
            map.put("departmentDto", departmentDto);

            InternshipMentoringMatchingDto match = mentoringSqlMapper
                    .findMatchingByMentoringIdAndInfoId(article.getId(), loginUser.getId());

            map.put("article", article);
            map.put("info", info);
            map.put("thisStudent", thisStudent);
            map.put("match", match);

            dataList.add(map);
        }

        return dataList;
    }

    // 멘티 구하는 글목록 가져오기
    public List<Map<String, Object>> getMenteeArticleList(HttpSession session) {

        List<InternshipMentoringDto> articleList = mentoringSqlMapper.findMenteeArticleList();

        List<Map<String, Object>> dataList = new ArrayList<>();

        StudentDto sessionStudentDto = (StudentDto) session.getAttribute("studentLoginInfo");
        InternshipMentoringInfoDto loginUser = mentoringSqlMapper
                .getMentoringInfoByStudentId(sessionStudentDto.getId());

        for (InternshipMentoringDto article : articleList) {

            if ("mentee".equals(article.getWriterType())) {
                continue;
            }

            InternshipMentoringInfoDto info = mentoringSqlMapper.findMentoringInfoById(article.getMentoringInfoId());
            if (info == null)
                continue;

            StudentDto thisStudent = mentoringSqlMapper.findStudentDtoById(info.getStudentId());
            if (thisStudent == null)
                continue;

            Map<String, Object> map = new HashMap<>();

            DepartmentDto departmentDto = mentoringSqlMapper.getDepartmentByMajorId(thisStudent.getMajor());
            if (departmentDto == null)
                continue;
            map.put("departmentDto", departmentDto);

            InternshipMentoringMatchingDto match = mentoringSqlMapper
                    .findMatchingByMentoringIdAndInfoId(article.getId(), loginUser.getId());

            map.put("article", article);
            map.put("info", info);
            map.put("thisStudent", thisStudent);
            map.put("match", match);

            dataList.add(map);
        }

        return dataList;
    }

    // 학생 ID로 멘토링 추가정보 DTO 가져오기 / 대기..
    public InternshipMentoringInfoDto findMentoringInfoByStudentId(int id) {

        InternshipMentoringInfoDto internshipMentoringInfoDto = mentoringSqlMapper.getMentoringInfoByStudentId(id);

        return internshipMentoringInfoDto;
    }

    // 멘토링 추가정보 ID로 내가 쓴 '멘티구해요' 글목록 가져오기
    public List<InternshipMentoringDto> getMyFindMenteeArticleListByMentoringId(int id) {

        List<InternshipMentoringDto> aaa = mentoringSqlMapper.getMyFindMenteeArticleListByMentoringId(id);

        return aaa;
    }

    // 멘토링 추가정보 ID로 내가 쓴 '멘토구해요' 글목록 가져오기
    public List<InternshipMentoringDto> getMyFindMentorArticleListByMentoringId(int id) {

        List<InternshipMentoringDto> aaa = mentoringSqlMapper.getMyFindMentorArticleListByMentoringId(id);

        return aaa;
    }

    // 내 멘토링 정보 수정할 때 사용
    public void updateMyMentoringInfo(InternshipMentoringInfoDto params) {
        mentoringSqlMapper.updateMyInfo(params);

    }

    // 학생 ID로 멘토링 추가정보 가져오기
    public InternshipMentoringInfoDto getMentoringInfoByStudentId(int id) {
        InternshipMentoringInfoDto aaa = mentoringSqlMapper.getMentoringInfoByStudentId(id);
        return aaa;
    }

    // 학생 ID로 전공 알아내기
    public DepartmentDto getDepartmentByMajorId(int id) {
        DepartmentDto aaa = mentoringSqlMapper.getDepartmentByMajorId(id);
        return aaa;
    }

    // 멘토링 매칭 테이블 만들기(매칭상태는 기본 'N')
    public void sendingRequestToMentoringArticle(InternshipMentoringMatchingDto internshipMentoringMatchingDto) {
        mentoringSqlMapper.sendingRequestToMentoringArticle(internshipMentoringMatchingDto);
    }

    // 보낸 신청 취소하기
    public void cancleMatchingRequest(InternshipMentoringMatchingDto internshipMentoringMatchingDto) {
        mentoringSqlMapper.cancleMatchingRequest(internshipMentoringMatchingDto);
    }

    public List<InternshipMentoringMatchingDto> findMentoringMatchingByInfoId(int id) {

        List<InternshipMentoringMatchingDto> aaa = mentoringSqlMapper.findMentoringMatchingByInfoId(id);

        return aaa;
    }

    public List<Map<String, Object>> getReceivedMentoringRequests(int mentoringInfoId) {

        List<Map<String, Object>> aaa = mentoringSqlMapper.getReceivedMentoringRequests(mentoringInfoId);

        return aaa;
    }

    public void matchConfirm(int matchingId) {
        InternshipMentoringMatchingDto matchDto = mentoringSqlMapper.findMatchingById(matchingId);
        int mentoringId = matchDto.getMentoringId();

        // 승인 처리
        mentoringSqlMapper.updateMatchingStatusToY(matchingId);

        // 나머지 삭제
        mentoringSqlMapper.deleteOtherRequestsForMentoring(mentoringId, matchingId);
    }

    public List<Map<String, Object>> getOngoingMentoringList(int mentoringInfoId) {
        List<Map<String, Object>> rawList = mentoringSqlMapper.getOngoingMentoringList(mentoringInfoId);
        List<Map<String, Object>> result = new ArrayList<>();

        LocalDate today = LocalDate.now();

        for (Map<String, Object> item : rawList) {
            LocalDate startDate = ((java.sql.Date) item.get("start_date")).toLocalDate();
            LocalDate endDate = ((java.sql.Date) item.get("end_date")).toLocalDate();
            int mentoringId = (int) item.get("id");

            int writerId = mentoringInfoId; // 현재 사용자 mentoringInfoId
            int reviewCount = mentoringSqlMapper.countReviewByWriterAndMentoringId(writerId, mentoringId);

            String badgeStatus = "";

            if (today.isBefore(startDate)) {
                badgeStatus = "예정";
            } else if ((today.isEqual(startDate) || today.isAfter(startDate)) && today.isBefore(endDate.plusDays(1))) {
                badgeStatus = "진행중";
            } else {
                // 종료일이 지난 후
                if (reviewCount == 0) {
                    badgeStatus = "리뷰쓰기";
                } else {
                    continue; // 리뷰 작성 완료 → 현재 사용자 화면에서는 제외
                }
            }

            item.put("id_photo_loc", item.get("id_photo_loc"));
            item.put("badgeStatus", badgeStatus);
            result.add(item);
        }

        return result;
    }

    // 관리자_멘토 구하는 글목록 가져오기
    public List<Map<String, Object>> getMentorArticleListForAdmin() {

        List<InternshipMentoringDto> articleList = mentoringSqlMapper.findMentorArticleList();
        List<Map<String, Object>> dataList = new ArrayList<>();

        for (InternshipMentoringDto article : articleList) {

            if ("mentor".equals(article.getWriterType())) {
                continue;
            }

            InternshipMentoringInfoDto info = mentoringSqlMapper.findMentoringInfoById(article.getMentoringInfoId());
            if (info == null)
                continue;

            StudentDto thisStudent = mentoringSqlMapper.findStudentDtoById(info.getStudentId());
            if (thisStudent == null)
                continue;

            DepartmentDto departmentDto = mentoringSqlMapper.getDepartmentByMajorId(thisStudent.getMajor());
            if (departmentDto == null)
                continue;

            Map<String, Object> map = new HashMap<>();

            map.put("article", article);
            map.put("info", info);
            map.put("thisStudent", thisStudent);
            map.put("departmentDto", departmentDto);

            dataList.add(map);
        }

        return dataList;
    }

    // 관리자_멘티 구하는 글목록 가져오기
    public List<Map<String, Object>> getMenteeArticleListForAdmin() {

        List<InternshipMentoringDto> articleList = mentoringSqlMapper.findMenteeArticleList();
        List<Map<String, Object>> dataList = new ArrayList<>();

        for (InternshipMentoringDto article : articleList) {

            if ("mentee".equals(article.getWriterType())) {
                continue;
            }

            InternshipMentoringInfoDto info = mentoringSqlMapper.findMentoringInfoById(article.getMentoringInfoId());
            if (info == null)
                continue;

            StudentDto thisStudent = mentoringSqlMapper.findStudentDtoById(info.getStudentId());
            if (thisStudent == null)
                continue;

            DepartmentDto departmentDto = mentoringSqlMapper.getDepartmentByMajorId(thisStudent.getMajor());
            if (departmentDto == null)
                continue;

            Map<String, Object> map = new HashMap<>();

            map.put("article", article);
            map.put("info", info);
            map.put("thisStudent", thisStudent);
            map.put("departmentDto", departmentDto);

            dataList.add(map);
        }
        return dataList;
    }

    public InternshipMentoringDto findMentoringArticleById(int mentoringId) {
        return mentoringSqlMapper.findMentoringArticleById(mentoringId);
    }

    public void updateMentoringArticle(InternshipMentoringDto dto) {
        mentoringSqlMapper.updateMentoringArticle(dto);
    }

    public void markMentoringAsDeleted(int mentoringId) {
        mentoringSqlMapper.updateDeleteStatusOnly(mentoringId);
    }

    public void insertDeleteReason(InternshipMentoringDeleteArticleDto dto) {
        mentoringSqlMapper.insertDeleteReason(dto);
    }

    public void deleteMentoringArticle(InternshipMentoringDeleteArticleDto dto) {
        mentoringSqlMapper.insertDeleteReason(dto);
        mentoringSqlMapper.markMentoringAsDeleted(dto.getMentoringId());
    }

    public List<AdministrationDto> findDeletedMentorArticleList() {
        return mentoringSqlMapper.findDeletedMentorArticleList();
    }

    // 기존 메서드 수정 → 새로운 id 사용
    public List<Map<String, Object>> getDeletedMentorList() {
        return mentoringSqlMapper.selectDeletedMentorListFixed();
    }

    // 유지
    public List<Map<String, Object>> getDeletedMentoringList(String writerType) {
        return mentoringSqlMapper.selectDeletedMentorList(writerType);
    }

    public List<InternshipMentoringDto> findLatestMentorArticleByInfoId(int mentoringInfoId) {
        return mentoringSqlMapper.findLatestMentorArticleByInfoId(mentoringInfoId);
    }

    public List<InternshipMentoringDto> findLatestMenteeArticleByInfoId(int mentoringInfoId) {
        return mentoringSqlMapper.findLatestMenteeArticleByInfoId(mentoringInfoId);
    }

    public Map<String, Object> getReviewInfo(int mentoringId, int studentId) {
        return mentoringSqlMapper.findTargetInfoForReview(mentoringId, studentId);
    }

    public void saveMentoringReview(InternshipMentoringReviewDto dto) {
        mentoringSqlMapper.insertMentoringReview(dto);
    }

    public void insertReview(InternshipMentoringReviewDto reviewDto) {
        mentoringSqlMapper.insertReview(reviewDto);
    }

    public List<Map<String, Object>> getMyReviewList(int writerId) {
        List<Map<String, Object>> myReviews = mentoringSqlMapper.findMyReviewList(writerId);
        for (Map<String, Object> review : myReviews) {
            int targetId = (int) review.get("target");
            int mentoringInfoId = (int) review.get("mentoring_info_id");

            // 내가 받은 리뷰가 있는지 확인
            InternshipMentoringReviewDto receivedReview = mentoringSqlMapper.findReviewByWriterAndTarget(targetId,
                    writerId, mentoringInfoId);
            if (receivedReview != null) {
                review.put("received_review_score", receivedReview.getScore());
                review.put("received_review_content", receivedReview.getContent());
            } else {
                review.put("received_review_score", null);
                review.put("received_review_content", null);
            }
        }
        return myReviews;
    }

    public Map<String, Object> getReviewByTarget(int targetId, int writerId, int mentoringInfoId) {
        return mentoringSqlMapper.findReviewByTarget(targetId, writerId, mentoringInfoId);
    }

    public List<Map<String, Object>> getReviewWrittenToMe(int mentoringInfoId, int myStudentId) {
        return mentoringSqlMapper.findReviewWrittenToMe(mentoringInfoId, myStudentId);
    }

    public List<Map<String, Object>> getOngoingMentoringList(int myMentoringInfoId, int myStudentId) {
        List<Map<String, Object>> rawList = mentoringSqlMapper.getOngoingMentoringList(myMentoringInfoId);
        List<Map<String, Object>> result = new ArrayList<>();

        LocalDate today = LocalDate.now();

        for (Map<String, Object> item : rawList) {
            LocalDate startDate = ((java.sql.Date) item.get("start_date")).toLocalDate();
            LocalDate endDate = ((java.sql.Date) item.get("end_date")).toLocalDate();
            int mentoringId = (int) item.get("id");

            int writerStudentId = (int) item.get("writer_student_id");
            int applicantStudentId = (int) item.get("applicant_student_id");

            boolean isWriter = (writerStudentId == myStudentId);
            boolean isApplicant = (applicantStudentId == myStudentId);

            if (!isWriter && !isApplicant) {
                continue; // 이상한 경우 skip
            }

            // 상태 뱃지
            String badgeStatus;
            if (today.isBefore(startDate)) {
                badgeStatus = "예정";
            } else if (!today.isAfter(endDate)) {
                badgeStatus = "진행중";
            } else {
                int reviewCount = mentoringSqlMapper.countReviewByWriterAndMentoringId(myStudentId, mentoringId);
                badgeStatus = (reviewCount == 0) ? "리뷰쓰기" : "리뷰완료";
                if (badgeStatus.equals("리뷰완료"))
                    continue; // 이미 쓴 리뷰는 진행중 목록에서 제외
            }

            item.put("badgeStatus", badgeStatus);

            // 공통으로 쓸 작성자 정보
            item.put("writerName", item.get("writer_name"));
            item.put("writerPhoto", item.get("writer_photo"));
            item.put("writerMajor", item.get("writer_major"));
            item.put("applicantName", item.get("applicant_name"));
            item.put("applicantPhoto", item.get("applicant_photo"));
            item.put("applicantMajor", item.get("applicant_major"));

            // 상대방 정보
            if (isWriter) {
                item.put("matchedName", item.get("applicant_name"));
                item.put("matchedPhoto", item.get("applicant_photo"));
                item.put("matchedRole", "멘티");

                item.put("applicant_skills", item.get("applicant_skills"));
                item.put("prefer_day", item.get("applicant_prefer_day"));
                item.put("phone", item.get("applicant_phone")); // ✅ 전화번호 추가
            } else {
                item.put("matchedName", item.get("writer_name"));
                item.put("matchedPhoto", item.get("writer_photo"));
                item.put("matchedRole", "멘토");

                item.put("applicant_skills", item.get("writer_skills"));
                item.put("prefer_day", item.get("writer_prefer_day"));
                item.put("phone", item.get("writer_phone")); 
            }

            result.add(item);
        }

        return result;
    }
}
