package com.choongang.univ.job.idea.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.idea.dto.AdminNoticeDto;
import com.choongang.univ.job.idea.mapper.AdminNoticeMapper;

@Service
public class AdminNoticeServiceImpl {

    @Autowired
    private AdminNoticeMapper adminNoticeMapper;

    // 공지등록
    public int insertNotice(AdminNoticeDto adminNoticeDto) {
        return adminNoticeMapper.insertNotice(adminNoticeDto);
    }

    // 공지목록조회
    public List<AdminNoticeDto> selectNoticeList() {
        return adminNoticeMapper.selectNoticeList();
    }

    // 공지상세조회
    public AdminNoticeDto selectNoticeById(int noticeId) {
        return adminNoticeMapper.selectNoticeById(noticeId);
    }

    // 공지 수정
    public void updateNotice(AdminNoticeDto adminNoticeDto){
        adminNoticeMapper.updateNotice(adminNoticeDto);
    }
    // 공지 삭제
    public void deleteNotice(int noticeId) {
        adminNoticeMapper.deleteNotice(noticeId);
    }

    //2개만 출력
    public List<AdminNoticeDto> selectLatestNoticeList() {
        return adminNoticeMapper.selectLatestNoticeList();
    }
}
