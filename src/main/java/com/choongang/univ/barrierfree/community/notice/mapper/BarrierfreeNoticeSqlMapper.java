package com.choongang.univ.barrierfree.community.notice.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.barrierfree.community.notice.dto.BarrierfreeNoticeDto;

@Mapper
public interface BarrierfreeNoticeSqlMapper {

    public List<BarrierfreeNoticeDto> findAllNotice();

    public BarrierfreeNoticeDto findNoticeById(int id);

    public BarrierfreeNoticeDto findPrevNotice(@Param("id") int id);

    public BarrierfreeNoticeDto findNextNotice(@Param("id") int id);

    public List<BarrierfreeNoticeDto> selectNoticeListPage(
        @Param("offset") int offset,
        @Param("limit") int limit,
        @Param("searchOption") String searchOption,
        @Param("searchWord") String searchWord
    );

    public int countNotice(
        @Param("searchOption") String searchOption,
        @Param("searchWord") String searchWord
    );

}
