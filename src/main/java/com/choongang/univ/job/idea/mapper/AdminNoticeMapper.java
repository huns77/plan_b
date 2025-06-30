package com.choongang.univ.job.idea.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.job.idea.dto.AdminNoticeDto;

@Mapper
public interface AdminNoticeMapper {

    //공지등록
    public int insertNotice(AdminNoticeDto adminNoticeDto);

    //공지목록조회
    public List<AdminNoticeDto> selectNoticeList();

    //공지 상세조회
    public AdminNoticeDto selectNoticeById(int noticeId);

    // 공지 수정
    public void updateNotice(AdminNoticeDto adminNoticeDto);

    // 공지삭제
    public void deleteNotice(int noticeId);
    //공지사항2개만 출력
    public List<AdminNoticeDto> selectLatestNoticeList();
}
