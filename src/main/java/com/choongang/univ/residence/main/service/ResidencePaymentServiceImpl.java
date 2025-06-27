package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.ResidencePaymentHistoryDto;
import com.choongang.univ.residence.main.dto.search.ResidencePaymentHistorySearchDto;
import com.choongang.univ.residence.main.mapper.ResidenceAssignmentMapper;
import com.choongang.univ.residence.main.mapper.ResidencePaymentMapper;
import com.choongang.univ.residence.rental.dto.residencePointLogDTO;
import com.choongang.univ.residence.rental.mapper.residenceRentalMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class ResidencePaymentServiceImpl {
    @Autowired
    private ResidencePaymentMapper paymentMapper;

    @Autowired
    private ResidenceAssignmentMapper assignmentMapper;

    @Autowired
    private residenceRentalMapper rentalMapper; // PascalCase 안지킨거 불편...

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

    private void processSinglePaymentAndRegistration(ResidencePaymentHistoryDto payment) {
        // 결제 내역 업데이트 (실제론 여기에 결제 작업이 들어가야함)
        paymentMapper.updatePaymentHistory(payment);

        // 학생 등록
        assignmentMapper.createResidenceStudent(payment.getId());

        // 입실일자 퇴실일자 업데이트
        assignmentMapper.updateRoomAssignmentDate(payment.getId());

        // 포인트 추가
        int studentId = paymentMapper.findResidenceStudentIdByPaymentHistoryId(payment.getId());

        List<residencePointLogDTO> pointLogs = rentalMapper.findResiStudentPointLogDto(studentId);

        // 포인트 내역이 없을 시에만 초기 500 포인트
        if (pointLogs == null || pointLogs.isEmpty()) {
            residencePointLogDTO pointLog = new residencePointLogDTO();
            pointLog.setResidenceStudentId(studentId);
            pointLog.setAmount(500);
            pointLog.setReason("기숙사 입사 기념");

            rentalMapper.createRentalPointLog(pointLog);
        }
    }
}
