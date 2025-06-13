package com.choongang.univ.barrierfree.community.notice.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    public void writeNotice(BarrierfreeNoticeDto barrierfreeNoticeDto) {
        noticeSqlMapper.createNotice(barrierfreeNoticeDto);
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
    public List<Map<String, Object>> getNoticeList(int offset, int limit, String searchOption, String searchWord) {
        List<Map<String, Object>> noticeList = new ArrayList<>();

        List<BarrierfreeNoticeDto> noticeDtoList = noticeSqlMapper.findNoticeList(offset, limit, searchOption, searchWord);

        // for(BarrierfreeNoticeDto noticeDto : noticeDtoList) {
        //     Map<String, Object> map = new HashMap<>();
        //     AdministrationDto adminDto = noticeSqlMapper.findDuplicatedAdminNo(noticeDto.getAdminId());
        //     map.put("adminDto", adminDto);
        //     map.put("noticeDto", noticeDto);
        //     noticeList.add(map);
        // }

        return noticeList;
    }

    // 총 개수 계산 + 검색 조건
    public int getNoticeTotalCount(String searchOption, String searchWord) {
        return noticeSqlMapper.countNotice(searchOption, searchWord);
    }

    public NoticeAttachmentDto getAttachment(int fileId) {
        return noticeSqlMapper.selectAttachmentById(fileId);
    }

}
