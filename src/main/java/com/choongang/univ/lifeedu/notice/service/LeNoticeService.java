package com.choongang.univ.lifeedu.notice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.notice.dto.LeNoticeDto;
import com.choongang.univ.lifeedu.notice.mapper.LeNoticeMapper;

@Service
public class LeNoticeService {

    @Autowired
    private LeNoticeMapper leNoticeMapper;

    public void writeNotice(LeNoticeDto leNoticeDto) {
        leNoticeMapper.createLeNotice(leNoticeDto);
    }
}
