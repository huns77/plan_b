package com.choongang.univ.job.idea.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.job.idea.dto.IdeaDto;

@Mapper
public interface IdeaMapper {
    public int insertIdea(IdeaDto ideaDto);
   
}
