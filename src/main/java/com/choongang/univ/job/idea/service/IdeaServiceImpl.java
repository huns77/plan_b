package com.choongang.univ.job.idea.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.idea.dto.IdeaDto;
import com.choongang.univ.job.idea.mapper.IdeaMapper;

@Service
public class IdeaServiceImpl {

    @Autowired
    private IdeaMapper ideaMapper;
    // 아이디어 등록 로직
    public int insertIdea(IdeaDto ideaDto) {
        return ideaMapper.insertIdea(ideaDto);
    } 
}
