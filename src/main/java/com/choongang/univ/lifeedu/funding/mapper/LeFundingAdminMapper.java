package com.choongang.univ.lifeedu.funding.mapper;

import java.util.List;
import java.util.Map;

import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface LeFundingAdminMapper {

    public List<LeFundingDto> selectFundingList(@Param("status") String status, @Param("keyword") String keyword);

    public LeFundingDto selectFundingDetail(@Param("id") int id);

    public int updateFundingStatus(@Param("id") int id, @Param("status") String status);

    public int deleteFunding(@Param("id") int id);

    public void updateApprovedToOpened();

    public void updateOpenedToClosed();

    public void updateClosedToSuccess();

    public void updateClosedToFail();

    public List<Map<String, Object>> countFundingByStatus();

}
