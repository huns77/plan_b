package com.choongang.univ.lifeedu.notice.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.notice.dto.LeNoticeDto;
import com.choongang.univ.lifeedu.notice.mapper.LeNoticeMapper;
import com.choongang.univ.portal.dto.AdministrationDto;

@Service
public class LeNoticeService {

    @Autowired
    private LeNoticeMapper leNoticeMapper;

    public void writeNotice(LeNoticeDto leNoticeDto) {
        leNoticeMapper.createNotice(leNoticeDto);
    }

    public List<Map<String, Object>> getNoticeList() {
        List<Map<String, Object>> dataList = new ArrayList<>();

        List<LeNoticeDto> leNoticeDtoList = leNoticeMapper.findAll();

        for(LeNoticeDto leNoticeDto : leNoticeDtoList) {
            Map<String, Object> map = new HashMap<>();
            AdministrationDto administrationDto = leNoticeMapper.findAdminById(leNoticeDto.getAdminId());
            map.put("leNoticeDto", leNoticeDto);
            map.put("administrationDto", administrationDto);
            dataList.add(map);
        }
        return dataList;
    }

    public Map<String, Object> getNotice(int id) {

        Map<String, Object> map = new HashMap<>();
        LeNoticeDto leNoticeDto = leNoticeMapper.findNoticeById(id);
        AdministrationDto administrationDto = leNoticeMapper.findAdminById(leNoticeDto.getAdminId());
        map.put("leNoticeDto", leNoticeDto);
        map.put("administrationDto", administrationDto);
        return map;
    }

    public void deleteNotice(int id) {
        leNoticeMapper.deleteNoticeById(id);
    }

    public void updateNotice(LeNoticeDto leNoticeDto) {
        leNoticeMapper.updateNoticeById(leNoticeDto);
    }

    public void increaseReadCount(int id) {
        leNoticeMapper.increaseReadCount(id);
    }

}
