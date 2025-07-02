package com.choongang.univ.internship.mentoring.student.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.mentoring.dto.InternshipMentoringDeleteArticleDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringInfoDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringMatchingDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringReviewDto;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.StudentDto;

@Mapper
public interface MentoringSqlMapper {

    // 멘토링 추가정보 저장하기
    public void createMentoringInfo(InternshipMentoringInfoDto internshipMentoringInfoDto);

    // 멘토링 구하는 글 작성 (writerType으로 구분해서 목록에 뿌려주기)
    public void createArticle(InternshipMentoringDto internshipMentoringDto);

    // 멘토 구하는 글 목록 가져오기
    public List<InternshipMentoringDto> findMentorArticleList();

    // 멘티 구하는 글 목록 가져오기
    public List<InternshipMentoringDto> findMenteeArticleList();

    // 멘토링 글 내 사용자ID로 해당 인원의 멘토링 추가정보를 가져오기
    public InternshipMentoringInfoDto findMentoringInfoById(int mentoringInfoId);

    // 멘토링 추가정보에서 학생 ID로 StudentDto 뽑아오기
    public StudentDto findStudentDtoById(int studentId);

    // 학생 ID로 멘토링 추가정보 DTO 가져오기
    public InternshipMentoringInfoDto getMentoringInfoByStudentId(int id);

    public InternshipMentoringInfoDto getMentoringInfoDtoByStudentId(int id);

    // 멘토링 추가정보 ID로 멘티구해요 글 목록 가져오기
    public List<InternshipMentoringDto> getMyFindMenteeArticleListByMentoringId(int id);

    // 멘토링 추가정보 ID로 멘토구해요 글 목록 가져오기
    public List<InternshipMentoringDto> getMyFindMentorArticleListByMentoringId(int id);

    // 내 멘토링 정보 수정하기
    public void updateMyInfo(InternshipMentoringInfoDto params);

    // 학생 ID로 해당 학생 전공정보 뽑아내기
    public DepartmentDto getDepartmentByMajorId(int id);

    // 특정글에 신청하는 프로세스
    public void sendingRequestToMentoringArticle(InternshipMentoringMatchingDto internshipMentoringMatchingDto);

    // 해당 매칭요청 취소(삭제)
    public void cancleMatchingRequest(InternshipMentoringMatchingDto internshipMentoringMatchingDto);

    // 멘토링 정보로 매칭DTO들 가져오기
    public List<InternshipMentoringMatchingDto> findMentoringMatchingByInfoId(int mentoringInfoId);

    // 신청된 게 있는지 조회
    public InternshipMentoringMatchingDto findMatchingByMentoringIdAndInfoId(
            @Param("mentoringId") int mentoringId,
            @Param("mentoringInfoId") int mentoringInfoId);

    public List<Map<String, Object>> getReceivedMentoringRequests(int mentoringInfoId);

    public void updateMatchingStatusToY(int matchingId);

    public InternshipMentoringMatchingDto findMatchingById(@Param("id") int id);

    public void deleteOtherRequestsForMentoring(@Param("mentoringId") int mentoringId,
            @Param("exceptMatchingId") int exceptMatchingId);

    public List<Map<String, Object>> getOngoingMentoringList(int mentoringInfoId);

    // 특정 멘토링 글 조회
    public InternshipMentoringDto findMentoringArticleById(int mentoringId);

    // 멘토링 글 수정
    public void updateMentoringArticle(InternshipMentoringDto dto);

    public void updateDeleteStatusOnly(@Param("mentoringId") int mentoringId);

    public void insertDeleteReason(InternshipMentoringDeleteArticleDto dto);

    public void markMentoringAsDeleted(int mentoringId);

    // 멘토 구인글 삭제된 목록 가져오기
    public List<AdministrationDto> findDeletedMentorArticleList();

    public List<Map<String, Object>> selectDeletedMentorList();

    public List<Map<String, Object>> selectDeletedMentorList(@Param("writerType") String writerType);

    public List<Map<String, Object>> selectDeletedMentorListFixed();

    // 내가 작성한 멘토 구인글 중 최신글 1개
    public List<InternshipMentoringDto> findLatestMentorArticleByInfoId(int mentoringInfoId);

    // 내가 작성한 멘티 구인글 중 최신글 1개
    public List<InternshipMentoringDto> findLatestMenteeArticleByInfoId(int mentoringInfoId);

    public Map<String, Object> findTargetInfoForReview(@Param("mentoringId") int mentoringId,
            @Param("studentId") int studentId);

    public void insertMentoringReview(InternshipMentoringReviewDto dto);

    public void insertReview(InternshipMentoringReviewDto reviewDto);

    // Mapper 인터페이스 기준
    public List<InternshipMentoringReviewDto> findReviewDtoListByWriter(int writerId); // DTO용

    public List<Map<String, Object>> findMyReviewList(int writerId);

    public Map<String, Object> findReviewByTarget(@Param("targetId") int targetId, @Param("writerId") int writerId,
            @Param("mentoringInfoId") int mentoringInfoId);

    public List<Map<String, Object>> findReviewWrittenToMe(
            @Param("mentoringInfoId") int mentoringInfoId, @Param("myStudentId") int myStudentId);

    public InternshipMentoringReviewDto findReviewByWriterAndTarget(
            @Param("writerId") int writerId,
            @Param("targetId") int targetId,
            @Param("mentoringInfoId") int mentoringInfoId);

    public int countReviewByWriterAndMentoringId(@Param("writerId") int writerId,
            @Param("mentoringId") int mentoringId);

}
