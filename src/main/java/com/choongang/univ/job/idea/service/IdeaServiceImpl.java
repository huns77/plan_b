package com.choongang.univ.job.idea.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.idea.dto.IdeaDto;
import com.choongang.univ.job.idea.mapper.IdeaMapper;

@Service
public class IdeaServiceImpl {

    @Autowired
    private IdeaMapper ideaMapper;

    public void insertIdeaItem(IdeaDto ideaDto) {
        // 아이디어 항목을 데이터베이스에 저장
        ideaMapper.insertIdeaItem(ideaDto);
    }


}
