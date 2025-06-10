package com.choongang.univ.lifeedu.notice.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.notice.dto.LeNoticeDto;
import com.choongang.univ.lifeedu.notice.mapper.LeNoticeMapper;

@Service
public class LeNoticeService {

    @Autowired
    private LeNoticeMapper leNoticeMapper;

    // 공지사항 작성
    public void writeNotice(LeNoticeDto leNoticeDto) {
        leNoticeMapper.createLeNotice(leNoticeDto);
    }

    // 공지사항 전체 조회
    public void getLeNoticeList() {

        List<LeNoticeDto> leNoticeDtoList = leNoticeMapper.findAll();

    }

    // 조회수 증가
    public Map<String, Object> getLeNotice(int id) {

        leNoticeMapper.increaseReadCount(id);

        Map<String, Object> map = new HashMap<>();
        LeNoticeDto leNoticeDto = leNoticeMapper.findLeNoticeById(id);
        map.put("leNoticeDto", leNoticeDto);
        return map;
    }

    // 공지사항 삭제
    public void deleteLeNotice(int id) {
        leNoticeMapper.deleteLeNoticeById(id);
    }

    // 공지사항 수정
    public void updateLeNotice(LeNoticeDto leNoticeDto) {
        leNoticeMapper.updateLeNotice(leNoticeDto);
    }
}
