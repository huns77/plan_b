package com.choongang.univ.job.idea.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.idea.dto.AdminNoticeDto;
import com.choongang.univ.job.idea.dto.CategoryItemDto;
import com.choongang.univ.job.idea.dto.IdeaCommentDto;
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

    
    





    // 댓글작성
    public int insertIdeaComment(IdeaCommentDto ideaCommentDto);
    // 댓글목록조회 - 아이디어 ID로 모든 댓글 가져오기
    public List<IdeaCommentDto> selectCommentListByIdeaId(int ideaId);

    // 댓글 1개 조회 - 수정/삭제 권한 확인용
    public IdeaCommentDto selectIdeaCommentById(int commentId);

    // 댓글 수정 - 본인일 경우에만 가능 (Service에서 체크)
    public void updateIdeaComment(IdeaCommentDto ideaCommentDto);

    // 댓글 삭제 - 본인 경우 가능
    public void deleteIdeaComment(int commentId);

    public List<IdeaDto> selectPopularIdeaTop3();
    public List<IdeaDto> selectUpcomingIdeas();
    public List<IdeaDto> selectActiveIdeas();
    public List<AdminNoticeDto> selectRecentNoticeList();


    // 좋아요 등록
    public void insertIdeaLike(@Param("ideaId") int ideaId, @Param("studentId") int studentId);
    
    // 좋아요 취소
    public void deleteIdeaLike(@Param("ideaId") int ideaId, @Param("studentId") int studentId);
    
    // 좋아요 수 조회
    public int countIdeaLike(@Param("ideaId") int ideaId);
    
    // 좋아요 눌렀는지 확인 (중복 방지용)
    public int checkUserLiked(@Param("ideaId") int ideaId, @Param("studentId") int studentId);

}
