package com.choongang.univ.job.idea.service;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.idea.dto.CategoryItemDto;
import com.choongang.univ.job.idea.dto.IdeaCommentDto;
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
    
    public void insertIdeaComment(IdeaCommentDto ideaCommentDto) {
        ideaMapper.insertIdeaComment(ideaCommentDto);
    }
    public List<IdeaCommentDto> selectCommentListByIdeaId(int ideaId) {
        return ideaMapper.selectCommentListByIdeaId(ideaId);
    }

    // 댓글 수정 기능
    public void updateIdeaComment(IdeaCommentDto ideaCommentDto, int sessionStudentId){
        // 1. commentId로 기존 댓글 하나 가져오기
        IdeaCommentDto origin = ideaMapper.selectIdeaCommentById(ideaCommentDto.getCommentId());
        if(origin.getStudentId()== sessionStudentId) {
            ideaMapper.updateIdeaComment(ideaCommentDto);
        }else {
            throw new RuntimeException("댓글 수정 권한이 없습니다.");
        }
    }

        public void deleteIdeaComment(IdeaCommentDto ideaCommentDto, int sessionStudentId){
            // 1. 기존 댓글 1개 조회
            IdeaCommentDto origin = ideaMapper.selectIdeaCommentById(ideaCommentDto.getCommentId());
            // 2. 로그인한 사용자가 작성자인 경우에만 삭제
            if(origin.getStudentId()== sessionStudentId) {
                ideaMapper.deleteIdeaComment(ideaCommentDto.getCommentId());
            }else {
                throw new RuntimeException("댓글 삭제 권한이 없습니다.");
            }
    }
}
    
