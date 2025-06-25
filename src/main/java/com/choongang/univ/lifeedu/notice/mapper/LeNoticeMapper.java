package com.choongang.univ.lifeedu.notice.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.lifeedu.notice.dto.LeNoticeDto;
import com.choongang.univ.portal.dto.AdministrationDto;

@Mapper
public interface LeNoticeMapper {
    public void createNotice(LeNoticeDto leNoticeDto);
    public List<LeNoticeDto> findAll();

    // 공지글번호 찾기
    public LeNoticeDto findNoticeById(int id);
    // 조회수 증가
    public void increaseReadCount(int id);
    // 글 삭제
    public void deleteNoticeById(int id);
    // 글 수정
    public void updateNoticeById(LeNoticeDto leNoticeDto);
    // 관리자 찾기
    public AdministrationDto findAdminById(int id);
    // 중요글 목록
//    public List<LeNoticeDto> findFixedNotice();
//    댓글 찾기
//    public void LeNoticeComment(int id);
//    댓글 삭제
//    public void deleteNoticeCommentById(int id);
//    댓글 수정
//    public void updateNoticeCommentById();
}
