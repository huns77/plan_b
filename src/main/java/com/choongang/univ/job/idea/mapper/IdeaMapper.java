package com.choongang.univ.job.idea.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.job.idea.dto.IdeaDto;

@Mapper
public interface IdeaMapper {
    public int insertIdea(IdeaDto ideaDto);
    public List<IdeaDto> selectIdeaList(); // 모든 아이디어 목록 조회

    public IdeaDto selectIdeaById(int ideaId); // 특정 아이디어 조회
   
}
