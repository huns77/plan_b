package com.choongang.univ.job.idea.service;

import java.util.List;

import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.idea.dto.CategoryItemDto;
import com.choongang.univ.job.idea.dto.IdeaDto;
import com.choongang.univ.job.idea.mapper.IdeaCategoryMapper;
import com.choongang.univ.job.idea.mapper.IdeaMapper;

@Service
public class IdeaServiceImpl {

    @Autowired
    private IdeaMapper ideaMapper;

    @Autowired
    private IdeaCategoryMapper ideaCategoryMapper;

    // 아이디어 등록 기능
    // 컨트롤러에서 IdeaDto를 받아와서 DB에 insert하는 역할
    public int insertIdea(IdeaDto ideaDto) {
        // 아이디어 등록 시 세션에서 studentId를 가져와서 설정하는 로직이 필요할 수 있음
        return ideaMapper.insertIdea(ideaDto);
    } 
    
    public List<IdeaDto> selectIdeaList() {
        return ideaMapper.selectIdeaList();
    }

    public IdeaDto selectIdeaById(int ideaId) {
            ideaMapper.incrementViewCount(ideaId); // 조회수 1 증가
        return ideaMapper.selectIdeaWithStudentById(ideaId); // 아이디어 + 학생 정보 조회
    }
    
    
    
    
    
    

}
