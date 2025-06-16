package com.choongang.univ.job.idea.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.idea.dto.CategoryItemDto;
import com.choongang.univ.job.idea.dto.IdeaDto;

@Mapper
public interface IdeaMapper {
    // 아이디어 등록 메서드
    public int insertIdea(IdeaDto ideaDto);
    // 아이디어 전체 목록 조회
    public List<IdeaDto> selectIdeaList(); 

    // 학생 이름, 학번까지 조인해서 상세 조회
    public IdeaDto selectIdeaWithStudentById(int ideaId);
    
    // 조회수 증가
    public int incrementViewCount(int ideaId);


    

}
