package com.choongang.univ.barrierfree.community.feedback.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.barrierfree.community.feedback.dto.BarrierfreeFeedbackDto;
import com.choongang.univ.barrierfree.community.feedback.dto.FeedbackAttachmentDto;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;

@Mapper
public interface BarrierfreeFeedbackSqlMapper {
    List<BarrierfreeFeedbackDto> selectFeedbackListPage(
        @Param("offset") int offset,
        @Param("limit") int limit,
        @Param("searchOption") String searchOption,
        @Param("searchWord") String searchWord
    );

    public BfRegisterDisabilityStudentDto findStudentById(int id);

	public BarrierfreeFeedbackDto findFeedbackById(int id);

    public int countFeedback(@Param("searchOption") String searchOption, @Param("searchWord") String searchWord);

    public void insertFeedback(BarrierfreeFeedbackDto dto);
	public void updateFeedbackContent(BarrierfreeFeedbackDto dto); // 내용만 수정

	public void insertFeedbackAttachment(FeedbackAttachmentDto attachmentDto);

	public List<FeedbackAttachmentDto> selectAttachmentsByFeedbackId(@Param("feedbackId") int feedbackId);
}
