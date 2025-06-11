package com.choongang.univ.lifeedu.notice.service;

import java.util.ArrayList;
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

    // 공지사항 작성 -> 관리자만 가능!
    public void writeNotice(LeNoticeDto leNoticeDto) {
        leNoticeMapper.createLeNotice(leNoticeDto);
    }

    // 공지사항 전체 조회 -> 학생,강사,관리자
    public List<Map<String, Object>> getLeNoticeList() {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeNoticeDto> leNoticeDtoList = leNoticeMapper.findAll();
        
        for(LeNoticeDto leNoticeDto : leNoticeDtoList) {
            Map<String, Object> map = new HashMap<>();
            // 학생
            // 강사
            // 관리자도 불러와야되나?
            // 그럼 관리자 map.put();
            // 학생 map.put();
            // 강사 map.put();
            map.put("leNoticeDto", leNoticeDto);
            dataList.add(map);
        }
        return dataList;
    }

    // 조회수 증가  학생,관리자,강사 모두 볼 수 있어야됨
    public Map<String, Object> getLeNotice(int id) {

        leNoticeMapper.increaseReadCount(id);

        Map<String, Object> map = new HashMap<>();
        LeNoticeDto leNoticeDto = leNoticeMapper.findLeNoticeById(id);
        // 학생
        map.put("leNoticeDto", leNoticeDto);
        // 학생 map.put();
        return map;
    }

    // 공지사항 삭제 -> 관리자
    public void deleteLeNotice(int id) {
        leNoticeMapper.deleteLeNoticeById(id);
    }

    // 공지사항 수정 -> 관리자
    public void updateLeNotice(LeNoticeDto leNoticeDto) {
        leNoticeMapper.updateLeNotice(leNoticeDto);
    }
}
