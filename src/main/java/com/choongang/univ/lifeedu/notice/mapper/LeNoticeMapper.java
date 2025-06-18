package com.choongang.univ.lifeedu.notice.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.notice.dto.LeNoticeCommentDto;
import com.choongang.univ.lifeedu.notice.dto.LeNoticeDto;

@Mapper
public interface LeNoticeMapper {
    // 학생 불러오기
    public LeStudentDto findLeStudentDto(int id);
    // 공지사항 작성
    public void createLeNotice(LeNoticeDto leNoticeDto);
    // 공지사항 전체 조회
    public List<LeNoticeDto> findAll();

    // 공지사항 상세 조회
    public LeNoticeDto findLeNoticeById(int id);
    // 조회수 증가
    public void increaseReadCount(int id);
    // 공지사항 삭제
    public void deleteLeNoticeById(int id);
    // 공지사항 수정
    public void updateLeNotice(LeNoticeDto leNoticeDto);

    // 댓글 조회
    public List<Map<String, Object>> findNoticeCommentListByNoticeId(@Param("noticeId") int noticeId);
    // public List<Map<String, Object>> findNoticeCommentListWithStudentName(int noticeId);
    // 댓글 작성
    public void createNoticeComment(LeNoticeCommentDto leNoticeCommentDto);
    // 댓글 수정
    public void updateLeNoticeComment(LeNoticeCommentDto leNoticeCommentDto);
    // 모든 댓글 삭제
    public void deleteLeNoticeCommentEveryId(int id);
    // 댓글 삭제
    public void deleteLeNoticeCommentId(int id);

}
