package com.choongang.univ.job.idea.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.idea.dto.IdeaDto;
import com.choongang.univ.job.idea.mapper.IdeaAdminMapper;
import com.choongang.univ.job.idea.mapper.IdeaMapper;

@Service
public class IdeaAdminServiceImpl {

    
    @Autowired
    private IdeaAdminMapper ideaAdminMapper;


    // 관리자에서 전체 아이디어 리스트 갖고오기
    public List<IdeaDto> adminSelectIdeaList() {
        return ideaAdminMapper.adminSelectIdeaList();
    }
    // 승인
    public void approveIdea(int ideaId) {
        ideaAdminMapper.approveIdea(ideaId);
    }
    // 반려, 반려이유
    public void rejectIdea(int IdeaId, String rejectReason) {
        ideaAdminMapper.rejectIdea(IdeaId, rejectReason);
    }

}
