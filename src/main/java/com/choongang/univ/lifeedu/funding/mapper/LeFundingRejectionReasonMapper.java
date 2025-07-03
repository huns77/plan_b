package com.choongang.univ.lifeedu.funding.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.lifeedu.funding.dto.LeFundingRejectionReasonDto;

@Mapper
public interface LeFundingRejectionReasonMapper {

    public int insertRejectionReason(LeFundingRejectionReasonDto leFundingRejectionReasonDto);

    public List<LeFundingRejectionReasonDto> selectRejectionReasonByRelationId(@Param("relationId") int relationId);

    public LeFundingRejectionReasonDto selectRejectionReasonByFundingId(@Param("fundingId") int fundingId);
}
