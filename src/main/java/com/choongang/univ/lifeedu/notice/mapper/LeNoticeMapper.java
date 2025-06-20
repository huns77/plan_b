package com.choongang.univ.lifeedu.notice.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.lifeedu.notice.dto.LeNoticeDto;
import com.choongang.univ.portal.dto.AdministrationDto;

@Mapper
public interface LeNoticeMapper {
    public void createNotice(LeNoticeDto leNoticeDto);
    public List<LeNoticeDto> findAll();

    // 
    public LeNoticeDto findNoticeById(int id);
    // 
    public void increaseReadCount(int id);
    // 삭제
    public void deleteNoticeById(int id);
    // 수정
    public void updateNoticeById(LeNoticeDto leNoticeDto);
    // 관리자 찾기
    public AdministrationDto findAdminById(int id);
}
