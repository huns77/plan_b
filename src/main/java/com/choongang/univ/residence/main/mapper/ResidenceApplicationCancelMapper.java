package com.choongang.univ.residence.main.mapper;

import com.choongang.univ.residence.main.dto.ResidenceApplicationCancelDto;
import com.choongang.univ.residence.main.dto.search.ResidenceApplicationCancelSearchDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface ResidenceApplicationCancelMapper {
    public int countAllApplicationCancels(ResidenceApplicationCancelSearchDto searchDto);

    public List<Map<String, Object>> findAllApplicationCancels(
            ResidenceApplicationCancelSearchDto searchDto);

    public int updateApplicationCancel(ResidenceApplicationCancelDto cancelDto);
}
