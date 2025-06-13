package com.choongang.univ.barrierfree.community.notice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;
import com.choongang.univ.barrierfree.community.notice.dto.NoticeAttachmentDto;
import com.choongang.univ.barrierfree.community.notice.mapper.BarrierfreeNoticeSqlMapper;
import com.choongang.univ.portal.dto.AdministrationDto;

@Service
public class BarrierfreeNoticeServiceImpl {

    @Autowired
    private BarrierfreeNoticeSqlMapper noticeSqlMapper;

    // @Autowired
    // private AdministrationSqlMapper administrationSqlMapper;  // 관리자 정보 조회를 위한 Mapper

    public List<BarrierfreeNoticeDto> getNoticeList() {

        return noticeSqlMapper.findAllNotice();
    }

    public BarrierfreeNoticeDto getNotice(int id) {

        // noticeSqlMapper.increasesReadCount(id);

        return noticeSqlMapper.findNoticeById(id);
    }

    public BarrierfreeNoticeDto getPrevNotice(int id) {
        return noticeSqlMapper.findPrevNotice(id);
    }

    public BarrierfreeNoticeDto getNextNotice(int id) {
        return noticeSqlMapper.findNextNotice(id);
    }

    // 리스트 페이징 + 검색 조건
    public List<BarrierfreeNoticeDto> getNoticeListPage(int offset, int limit, String searchOption, String searchWord) {
        return noticeSqlMapper.selectNoticeListPage(offset, limit, searchOption, searchWord);
    }

    // 총 개수 계산 + 검색 조건
    public int getNoticeTotalCount(String searchOption, String searchWord) {
        return noticeSqlMapper.countNotice(searchOption, searchWord);
    }

    public NoticeAttachmentDto getAttachment(int fileId) {
        return noticeSqlMapper.selectAttachmentById(fileId);
    }

}
