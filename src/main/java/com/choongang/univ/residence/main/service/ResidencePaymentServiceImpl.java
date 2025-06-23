package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.ResidencePaymentHistoryDto;
import com.choongang.univ.residence.main.dto.search.ResidencePaymentHistorySearchDto;
import com.choongang.univ.residence.main.mapper.ResidenceAssignmentMapper;
import com.choongang.univ.residence.main.mapper.ResidencePaymentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class ResidencePaymentServiceImpl {
    @Autowired
    private ResidencePaymentMapper paymentMapper;

    @Autowired
    private ResidenceAssignmentMapper assignmentMapper;

    public static final int PAGE_COUNT = 10;

    public int countPayments(ResidencePaymentHistorySearchDto searchDto) {
        return paymentMapper.countAllPaymentHistories(searchDto);
    }

    public List<Map<String, Object>> getPayments(ResidencePaymentHistorySearchDto searchDto, int page) {
        searchDto.setIndex((page - 1) * PAGE_COUNT);
        searchDto.setLimit(PAGE_COUNT);
        return paymentMapper.findAllPaymentHistories(searchDto);
    }

    @Transactional
    public void completePaymentAndRegisterStudent(List<ResidencePaymentHistoryDto> payments) {
        for (ResidencePaymentHistoryDto payment : payments) {
            processSinglePaymentAndRegistration(payment);
        }
    }

    public void processSinglePaymentAndRegistration(ResidencePaymentHistoryDto payment) {
        // 결제 내역 업데이트 (실제론 여기에 결제 작업이 들어가야함)
        paymentMapper.updatePaymentHistory(payment);

        // 학생 등록
        assignmentMapper.createResidenceStudent(payment.getId());

        // 입실일자 퇴실일자 업데이트
        assignmentMapper.updateRoomAssignmentDate(payment.getId());
    }
}
