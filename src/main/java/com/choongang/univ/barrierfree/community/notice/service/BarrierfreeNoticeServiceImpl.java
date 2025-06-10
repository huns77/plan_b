package com.choongang.univ.barrierfree.community.notice.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;
import com.choongang.univ.barrierfree.community.notice.mapper.BarrierfreeNoticeSqlMapper;

@Service
public class BarrierfreeNoticeServiceImpl {

    @Autowired
    private BarrierfreeNoticeSqlMapper noticeSqlMapper;

    public List<BarrierfreeNoticeDto> getNoticeList() {

        return noticeSqlMapper.findAllNotice();
    }
    
}
