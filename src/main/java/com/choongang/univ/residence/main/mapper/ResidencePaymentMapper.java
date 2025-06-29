package com.choongang.univ.residence.main.mapper;

import com.choongang.univ.residence.main.dto.ResidencePaymentHistoryDto;
import com.choongang.univ.residence.main.dto.search.ResidencePaymentHistorySearchDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface ResidencePaymentMapper {
    public void createPaymentHistory(ResidencePaymentHistoryDto paymentHistory);

    public ResidencePaymentHistoryDto findPaymentHistoryByApplicationId(int applicationId);

    public int countAllPaymentHistories(ResidencePaymentHistorySearchDto searchDto);

    public List<Map<String, Object>> findAllPaymentHistories(ResidencePaymentHistorySearchDto searchDto);

    public int updatePaymentHistory(ResidencePaymentHistoryDto paymentHistory);

    public int deletePaymentHistoryByApplicationId(int applicationId);

    // TODO: 리팩토링되면 없어져야할 메서드
    public int findResidenceStudentIdByPaymentHistoryId(int paymentHistoryId);

    public Map<String, Object> findPaymentInfoByApplicationId(int applicationId);
}
