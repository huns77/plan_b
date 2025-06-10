package com.choongang.univ.barrierfree.community.notice.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;

@Mapper
public interface BarrierfreeNoticeSqlMapper {

    public List<BarrierfreeNoticeDto> findAllNotice();

}
