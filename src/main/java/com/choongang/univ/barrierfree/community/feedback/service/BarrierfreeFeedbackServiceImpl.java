package com.choongang.univ.barrierfree.community.feedback.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.barrierfree.community.feedback.dto.BarrierfreeFeedbackDto;
import com.choongang.univ.barrierfree.community.feedback.mapper.BarrierfreeFeedbackSqlMapper;

@Service
public class BarrierfreeFeedbackServiceImpl {
    @Autowired
    private BarrierfreeFeedbackSqlMapper feedbackSqlMapper;

    public List<BarrierfreeFeedbackDto> getFeedbackListPage(int offset, int limit, String searchOption, String searchWord) {
        return feedbackSqlMapper.selectFeedbackListPage(offset, limit, searchOption, searchWord);
    }

    public int getFeedbackTotalCount(String searchOption, String searchWord) {
        return feedbackSqlMapper.countFeedback(searchOption, searchWord);
    }
}
