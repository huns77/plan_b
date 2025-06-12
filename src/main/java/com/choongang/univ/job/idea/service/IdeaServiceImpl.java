package com.choongang.univ.job.idea.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.idea.dto.IdeaDto;
import com.choongang.univ.job.idea.mapper.IdeaMapper;

@Service
public class IdeaServiceImpl {

    @Autowired
    private IdeaMapper ideaMapper;

    public int insertIdea(IdeaDto ideaDto) {
        return ideaMapper.insertIdea(ideaDto);
    } 
    
    public List<IdeaDto> selectIdeaList() {
        return ideaMapper.selectIdeaList();
    }

    public IdeaDto selectIdeaById(int ideaId) {
        return ideaMapper.selectIdeaById(ideaId);
    }
}
