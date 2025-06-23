package com.choongang.univ.job.idea.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.idea.dto.AdminApproveLogDto;
import com.choongang.univ.job.idea.dto.IdeaDto;

@Mapper
public interface IdeaAdminMapper {

    // 관리자 조회 페이지
    public List<IdeaDto> adminSelectIdeaList();
   
    // 관리자 - 아이디어 승인
    public void approveIdea(int ideaId);
    // 관리자 - 아이디어 반려 이유포함
    public void rejectIdea(@Param("ideaId")int ideaId,@Param("rejectReason") String rejectReason);

    // 관지라 - 승인로그
    public void insertAdminApproveLog(AdminApproveLogDto logDto);
}
