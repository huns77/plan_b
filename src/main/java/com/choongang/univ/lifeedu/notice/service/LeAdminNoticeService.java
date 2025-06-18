package com.choongang.univ.lifeedu.notice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.notice.dto.LeNoticeCommentDto;
import com.choongang.univ.lifeedu.notice.dto.LeNoticeDto;
import com.choongang.univ.lifeedu.notice.mapper.LeNoticeMapper;

@Service
public class LeAdminNoticeService {

    @Autowired
    private LeNoticeMapper leNoticeMapper;

    // 공지사항 삭제 -> 관리자
    public void deleteLeNotice(int id) {
        leNoticeMapper.deleteLeNoticeById(id);
    }

    // 공지사항 수정 -> 관리자
    public void updateLeNotice(LeNoticeDto leNoticeDto) {
        leNoticeMapper.updateLeNotice(leNoticeDto);
    }

    // // 댓글 작성
    // public void writeNoticeComment(LeNoticeCommentDto leNoticeCommentDto) {
    //     leNoticeMapper.createNoticeComment(leNoticeCommentDto);
    // }

    // // 댓글 전부 삭제
    // public void deleteNoticeCommentEvery(int id) {
    //     leNoticeMapper.deleteLeNoticeCommentEveryId(id);
    // }

    // // 댓글 삭제
    // public void deleteNoticeComment(int id) {
    //     leNoticeMapper.deleteLeNoticeById(id);
    // }

    // // 댓글 수정
    // public void updateNoticeComment(LeNoticeCommentDto leNoticeCommentDto) {
    //     leNoticeMapper.updateLeNoticeComment(leNoticeCommentDto);
    // }
}
