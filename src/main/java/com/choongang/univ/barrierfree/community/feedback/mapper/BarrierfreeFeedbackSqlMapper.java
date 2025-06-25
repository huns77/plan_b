package com.choongang.univ.barrierfree.community.feedback.mapper;

import java.util.List;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.barrierfree.community.feedback.dto.BarrierfreeFeedbackAnswer;
import com.choongang.univ.barrierfree.community.feedback.dto.BarrierfreeFeedbackDto;
import com.choongang.univ.barrierfree.community.feedback.dto.FeedbackAttachmentDto;
import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;
import com.choongang.univ.portal.dto.StudentDto;

@Mapper
public interface BarrierfreeFeedbackSqlMapper {
    public List<BarrierfreeFeedbackDto> selectFeedbackListPage(
        @Param("offset") int offset,
        @Param("limit") int limit,
        @Param("searchOption") String searchOption,
        @Param("searchWord") String searchWord
    );

    public void updateFeedbackTitleAndContent(BarrierfreeFeedbackDto dto);
    
    public StudentDto findStudentById(int id);

	public BarrierfreeFeedbackDto findFeedbackById(int id);

    public int countFeedback(@Param("searchOption") String searchOption, @Param("searchWord") String searchWord);

    public void insertFeedback(BarrierfreeFeedbackDto dto);
	public void updateFeedbackContent(BarrierfreeFeedbackDto dto); // 내용만 수정

	public void insertFeedbackAttachment(FeedbackAttachmentDto attachmentDto);

	public List<FeedbackAttachmentDto> selectAttachmentsByFeedbackId(@Param("feedbackId") int feedbackId);

    public boolean existsAnswerByFeedbackId(@Param("feedbackId") int feedbackId);

    public BarrierfreeFeedbackAnswer selectAnswerByFeedbackId(int feedbackId);

    public void insertAnswer(BarrierfreeFeedbackAnswer answerDto);

    public void deleteAnswerById(int answerId);

    public void updateAnswer(BarrierfreeFeedbackAnswer answerDto);

    public void deleteFeedback(int id);

            
    public int countStudentFeedback(@Param("id") int id, @Param("searchOption") String searchOption, @Param("searchWord") String searchWord);

    public List<BarrierfreeFeedbackDto> selectStudentFeedbackListPage(
        @Param("id") int id,
        @Param("offset") int offset,
        @Param("limit") int limit,
        @Param("searchOption") String searchOption,
        @Param("searchWord") String searchWord
    );

    public BarrierfreeFeedbackDto findPrevFeedback(@Param("id") int id);

	public BarrierfreeFeedbackDto findNextFeedback(@Param("id") int id);
}
