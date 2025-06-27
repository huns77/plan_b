package com.choongang.univ.barrierfree.community.notice.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;
import com.choongang.univ.barrierfree.community.notice.dto.NoticeAttachmentDto;

@Mapper
public interface BarrierfreeNoticeSqlMapper {

	public void createNotice(BarrierfreeNoticeDto BarrierfreeNoticeDto);

	// 조회수 증가
	public void increasesReadCount(int id);

	// 글 삭제
	public void deleteNoticeById(int id);

	// 글 수정
	public void updateNoticeById(BarrierfreeNoticeDto noticeDto);

	public BarrierfreeNoticeDto findNoticeById(int id);

	public BarrierfreeNoticeDto findPrevNotice(@Param("id") int id);

	public BarrierfreeNoticeDto findNextNotice(@Param("id") int id);

	public List<BarrierfreeNoticeDto> findNoticeList(
			@Param("offset") int offset,
			@Param("limit") int limit,
			@Param("searchOption") String searchOption,
			@Param("searchWord") String searchWord);

	public List<BarrierfreeNoticeDto> findTopNotices();

	public int countNotice(
			@Param("searchOption") String searchOption,
			@Param("searchWord") String searchWord);

	public void insertNotice(BarrierfreeNoticeDto dto);
	public void updateNoticeContent(BarrierfreeNoticeDto dto); // 내용만 수정

	void insertNoticeAttachment(NoticeAttachmentDto attachmentDto);

	List<NoticeAttachmentDto> selectAttachmentsByNoticeId(@Param("noticeId") int noticeId);

	public List<NoticeAttachmentDto> findNoticeAttachmentsByNoticeId(@Param("noticeId") int noticeId);

	public void deleteAttachmentById(int id);

}
