package com.choongang.univ.barrierfree.community.notice.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;
import com.choongang.univ.barrierfree.community.notice.dto.NoticeAttachmentDto;
import com.choongang.univ.portal.dto.AdministrationDto;

@Mapper
public interface BarrierfreeNoticeSqlMapper {

	public void createNotice(BarrierfreeNoticeDto BarrierfreeNoticeDto);

	// 관리자 찾기
	public AdministrationDto findAdminById(int id);

	public BarrierfreeNoticeDto findNoticeById(int id);

	public BarrierfreeNoticeDto findPrevNotice(@Param("id") int id);

	public BarrierfreeNoticeDto findNextNotice(@Param("id") int id);

	public List<BarrierfreeNoticeDto> findNoticeList(
			@Param("offset") int offset,
			@Param("limit") int limit,
			@Param("searchOption") String searchOption,
			@Param("searchWord") String searchWord);

	public int countNotice(
			@Param("searchOption") String searchOption,
			@Param("searchWord") String searchWord);

	// 첨부파일 등록
	void insertAttachment(NoticeAttachmentDto attachmentDto);

	// 첨부파일 조회
	NoticeAttachmentDto selectAttachmentById(int fileId);

}
