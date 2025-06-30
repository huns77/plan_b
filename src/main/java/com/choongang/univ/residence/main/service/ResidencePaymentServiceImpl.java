package com.choongang.univ.residence.main.service;

import com.choongang.univ.kakao.pay.dto.KakaoPayApproveRequestDto;
import com.choongang.univ.kakao.pay.dto.KakaoPayApproveResponseDto;
import com.choongang.univ.kakao.pay.dto.KakaoPayReadyRequestDto;
import com.choongang.univ.kakao.pay.dto.KakaoPayReadyResponseDto;
import com.choongang.univ.kakao.pay.service.KakaoPayService;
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

import java.time.LocalDateTime;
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

    @Autowired
    private KakaoPayService kakaoPayService;

    private final String HOST_URL = "http://localhost:8080";
    //    private final String HOST_URL = "https://univ.null-pointer-exception.com"
    private final String SERVICE = "/residence/student";

    private final String APPROVAL_URL = HOST_URL + SERVICE + "/residenceStudentPaymentApproveProcess";
    private final String CANCEL_URL = HOST_URL + SERVICE + "/residenceStudentPaymentProcessCancelPage";
    private final String FAIL_URL = HOST_URL + SERVICE + "/residenceStudentPaymentProcessFailPage";

    public static final int PAGE_COUNT = 10;

    public int countPayments(ResidencePaymentHistorySearchDto searchDto) {
        return paymentMapper.countAllPaymentHistories(searchDto);
    }

    public List<Map<String, Object>> getPayments(ResidencePaymentHistorySearchDto searchDto, int page) {
        searchDto.setIndex((page - 1) * PAGE_COUNT);
        searchDto.setLimit(PAGE_COUNT);
        return paymentMapper.findAllPaymentHistories(searchDto);
    }

    public KakaoPayReadyResponseDto kakaoPayReadyProcess(int applicationId) {
        Map<String, Object> paymentInfo = paymentMapper.findPaymentInfoByApplicationId(applicationId);

        String name = (String) paymentInfo.get("name");
        int fee = (int) paymentInfo.get("fee");
        int studentId = (int) paymentInfo.get("studentId");

        KakaoPayReadyRequestDto request = KakaoPayReadyRequestDto.builder()
                .partner_order_id(String.valueOf(applicationId))
                .partner_user_id(String.valueOf(studentId))
                .item_name(name + " 기숙사비")
                .quantity(1)
                .total_amount(fee)
                .tax_free_amount(fee)
                .approval_url(APPROVAL_URL + "?applicationId=" + applicationId)
                .cancel_url(CANCEL_URL)
                .fail_url(FAIL_URL)
                .build();

        KakaoPayReadyResponseDto response = kakaoPayService.kakaoPayReady(request);

        // 결제 고유번호 저장및 납부내역 생성
        paymentMapper.createPaymentHistory(ResidencePaymentHistoryDto.builder()
                .applicationId(applicationId)
                .tid(response.getTid())
                .build());

        return response;
    }

    public KakaoPayApproveResponseDto kakaoPayApproveProcess(int applicationId, String pgToken) {
        ResidencePaymentHistoryDto paymentHistory = paymentMapper.findPaymentHistoryByApplicationId(applicationId);
        Map<String, Object> paymentInfo = paymentMapper.findPaymentInfoByApplicationId(applicationId);
        int studentId = (int) paymentInfo.get("studentId");

        KakaoPayApproveRequestDto request = KakaoPayApproveRequestDto.builder()
                .tid(paymentHistory.getTid())
                .partner_order_id(String.valueOf(applicationId))
                .partner_user_id(String.valueOf(studentId))
                .pg_token(pgToken)
                .build();

        KakaoPayApproveResponseDto response = kakaoPayService.kakaoPayApprove(request);

        paymentMapper.updatePaymentHistory(ResidencePaymentHistoryDto.builder()
                .id(paymentHistory.getId())
                .paid("Y")
                .paidAt(LocalDateTime.parse(response.getApproved_at()))
                .amount(response.getAmount().getTotal())
                .pgToken(pgToken)
                .build());

        registerStudent(paymentHistory);

        return response;
    }
    
    @Transactional
    protected void registerStudent(ResidencePaymentHistoryDto payment) {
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
            pointLog.setReason("생활관 입사 기념");

            rentalMapper.createRentalPointLog(pointLog);
        }
    }
}
