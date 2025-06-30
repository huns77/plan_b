package com.choongang.univ.job.reserve.service;

import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Service;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;

import com.choongang.univ.job.reserve.dto.JobKakaoPayRequestDto;
import com.choongang.univ.job.reserve.dto.JobPaySelectDto;
import com.choongang.univ.job.reserve.mapper.JobPaymentSqlMapper;
import com.choongang.univ.job.reserve.dto.JobKakaoPayReadyResponse;
import com.choongang.univ.job.reserve.dto.JobKakaoPayApproveResponse;

import jakarta.servlet.http.HttpSession;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@PropertySource("classpath:application.properties")
public class JobKakaoPayService {

    @Autowired
    private JobPaymentSqlMapper jobPaymentSqlMapper;

    @Value("${job.kakao.api.secret-key}")
    private String secretKey;

    @Value("${job.kakao.api.cid}")
    private String cid;

    @Value("${job.kakao.api.approval-url}")
    private String approvalUrl;

    @Value("${job.kakao.api.cancel-url}")
    private String cancelUrl;

    @Value("${job.kakao.api.fail-url}")
    private String failUrl;

    // 카카오 페이
    public Map<String, Object> popKakao(JobPaySelectDto dto) {
        RestTemplate restTemplate = new RestTemplate();

        // 1. Header
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "SECRET_KEY " + secretKey);
        headers.setContentType(MediaType.APPLICATION_JSON);
        Map<String, Object> body = new HashMap<>();
        body.put("cid", cid);
        body.put("partner_order_id", String.valueOf(dto.getId())); // ✅ dto에서 가져오기
        body.put("partner_user_id", "student_" + dto.getStudentId());
        body.put("item_name", "강의실 예약"); // 사용자가 볼 이름
        body.put("quantity", 1);
        body.put("total_amount", dto.getFacilityFee()); // 결제 금액
        body.put("vat_amount", 0);
        body.put("tax_free_amount", 0);
        body.put("approval_url", approvalUrl);
        body.put("cancel_url", cancelUrl);
        body.put("fail_url", failUrl);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);
        String url = "https://open-api.kakaopay.com/online/v1/payment/ready";
        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

        return response.getBody();
        // Map<String, Object> map = new HashMap<>();
        // map.put("cid", cid);
        // map.put("studentId", studentId);
        // map.put("roomId", roomId);
        // map.put("reserveDate", date);
        // map.put("reserveTimes", timeStr); // ex: "09:00,10:00,11:00"
        // map.put("facilityFee", fee);
        // map.put("approval_url", approvalUrl);
        // map.put("cancel_url", cancelUrl);
        // map.put("fail_url", failUrl);

        // HttpEntity<Map<String, Object>> request = new HttpEntity<>(map, headers);

        // String url = "https://open-api.kakaopay.com/online/v1/payment/ready";

        // ResponseEntity<Map> response = restTemplate.postForEntity(url, request,
        // Map.class);

        // return response.getBody();
    }

    public int insertReservation(int studentId, int roomId, String date, String timeStr, int fee) {
        JobPaySelectDto dto = new JobPaySelectDto(); // ✅ 직접 생성
        dto.setStudentId(studentId);
        dto.setRoomId(roomId);
        dto.setReserveDate(date);
        dto.setReserveTimes(timeStr);
        dto.setFacilityFee(fee);

        jobPaymentSqlMapper.insertReservation(dto); // ✅ dto 넘기기
        return jobPaymentSqlMapper.getLastInsertId();
    }

    // 결제 승인
    public Map<String, Object> kakaoPayApprove(String tid, String pgToken, JobPaySelectDto dto) {
        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "SECRET_KEY " + secretKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();
        body.put("cid", cid);
        body.put("tid", tid);
        // body.put("partner_order_id", "donation_001");
        // body.put("partner_user_id", "anonymous_donor");
        body.put("partner_order_id", String.valueOf(dto.getId()));
        body.put("partner_user_id", "student_" + dto.getStudentId());
        body.put("pg_token", pgToken);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        String url = "https://open-api.kakaopay.com/online/v1/payment/approve";

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

        return response.getBody();
    }

    // 예약 정보 조회
    public JobPaySelectDto getReservationById(int id) {
        return jobPaymentSqlMapper.getReservationById(id);
    }

    // 상태 업데이트
    public void updateStatus(int id, String status) {
        jobPaymentSqlMapper.updateStatus(id, status);
    }

}