package com.choongang.univ.barrierfree.rental.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestTemplate;

import com.choongang.univ.barrierfree.rental.dto.BfRentalDisabilityTypeRatioDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalEquipmentCategoryDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalEquipmentDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalMonthlyRentalDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalMyPenaltyHistoryDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalMyRentalHistoryDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalPenaltyRecordDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalRentalRecordDto;
import com.choongang.univ.barrierfree.rental.dto.BfRentalTopDevicesByRental;
import com.choongang.univ.barrierfree.rental.dto.BfRentalTopStudentsByRental;
import com.choongang.univ.barrierfree.rental.dto.BfRentalYearlyRentalDto;
import com.choongang.univ.barrierfree.rental.mapper.BarrierfreeRentalSqlMapper;

import net.coobird.thumbnailator.Thumbnails;


@Service
public class BarrierfreeRentalServiceImpl {
    @Autowired
    private BarrierfreeRentalSqlMapper barrierfreeRentalSqlMapper;

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    @Value("${deposit.kakao.api.secret-key}")
    private String secretKey;

    @Value("${deposit.kakao.api.cid}")
    private String cid;

    @Value("${deposit.kakao.api.approval-url}")
    private String approvalUrl;

    @Value("${deposit.kakao.api.cancel-url}")
    private String cancelUrl;

    @Value("${deposit.kakao.api.fail-url}")
    private String failUrl;

  
    // 사진 저장
    public String makePhotoLocation(byte[] buffer, String originalFilename, int categoryId) {
        String fileDirPathString = fileRootPath + "/equipment/" + categoryId + "/";

            File fileDirPath = new File(fileDirPathString);
            if (!fileDirPath.exists()) {
                fileDirPath.mkdirs();
            }

            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd");
            String fileNameByDate = simpleDateFormat.format(new Date());

            String uuid = UUID.randomUUID().toString();
            long currentTime = System.currentTimeMillis();
            String fileNameByUUIDAndTime = uuid + "_" + currentTime;

            String fileName = fileNameByDate + "_" + fileNameByUUIDAndTime;
            String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
            fileName += ext;

            ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer);
            try {
                Thumbnails.of(inputStream).scale(1.0)
                        .toFile(fileDirPathString + fileName);
                System.out.println("📸 저장 위치: " + fileDirPathString + fileName);

            } catch (IOException e) {
                e.printStackTrace();
            }

            return "equipment/" + categoryId + "/" + fileName;
        
    }

    // 카테고리별 리스트 가져오기
    public List<Map<String, Object>> getGroupedEquipmentListByCategory() {
        return barrierfreeRentalSqlMapper.findGroupedEquipmentByDisability();
    }


    // 모든 장비 리스트 가져오기
    public List<Map<String,Object>> getAllEquipmentList() {
        List<Map<String,Object>> dataList = new ArrayList<>();
        List<BfRentalEquipmentDto> equipmentList = barrierfreeRentalSqlMapper.findAllEquipment();

        // for문 돌리기
        for(BfRentalEquipmentDto bfRentalEquipmentDto: equipmentList) {
            Map<String, Object> map = new HashMap<>();
            map.put("bfRentalEquipmentDto", bfRentalEquipmentDto);

            dataList.add(map);
        }

        return dataList;
    }

    // 카테고리 가져오기
    public List<BfRentalEquipmentCategoryDto> findAllCategories() {
        return barrierfreeRentalSqlMapper.findAllCategories();
    }


    // 카테고리별로 상품 목록 가져오기
    public List<Map<String, Object>> getEquipmentByCategory(int categoryId) {
        return barrierfreeRentalSqlMapper.findEquipmentsByCategoryWithType(categoryId);
    }

    // 장애유형별로 상품 목록 가져오기
    
    public List<Map<String, Object>> getEquipmentsByDisabledType(int disabledId) {
        return barrierfreeRentalSqlMapper.findEquipmentsByDisabledType(disabledId);
    }
    // 전체 가져오기
    public List<Map<String, Object>> getAllEquipments() {
        return barrierfreeRentalSqlMapper.selectAllEquipments();
    }


    // 기기 종류별로 모아서 보여주기
    public List<Map<String, Object>> findByCategoryId(int categoryId){
        return barrierfreeRentalSqlMapper.selectByCategoryId(categoryId);
    }

    // insert 쿼리
    public void registerEquipment(BfRentalEquipmentDto params) {
        barrierfreeRentalSqlMapper.insertEquiupment(params);
    }

    // 사진 업데이트
    public void updateEquipmentPhoto(int equipmentId, String photo){
        barrierfreeRentalSqlMapper.updatePhoto(equipmentId, photo);
    }

    // 기기 번호별로 상세 내역 보기
    public Map<String, Object> getDetailByEquipmentId(int equipmentId) {
        return barrierfreeRentalSqlMapper.findDetailByEquipmentId(equipmentId);
    }

    // 기기 번호별 리뷰 가져오기
    public List<Map<String, Object>> getReviewListByEquipmentId(int equipmentId) {
        return barrierfreeRentalSqlMapper.selectReviewByEquipmentId(equipmentId);
    }

    // 대여 테이블에 insert
    public void insertRentalRecord(int equipmentId, int studentId) {
        barrierfreeRentalSqlMapper.insertRentalRecord(equipmentId, studentId);
    }

    // 학생 - 내 대여목록 보기
    public List<BfRentalMyRentalHistoryDto> getMyRentalList(int studentId){
        return barrierfreeRentalSqlMapper.findMyRentalList(studentId);
    }

    // 학생 - 내 패널티 목록 보기
    
    public List<BfRentalMyPenaltyHistoryDto> getMyPenaltyList(int studentId){
        return barrierfreeRentalSqlMapper.findMyPenaltyList(studentId);
    }

    // 학생 - 리뷰 작성
    public void insertReview(int rentalId, String content, int rate) {
        barrierfreeRentalSqlMapper.insertReview(rentalId, content, rate);
    }

    // 관리자 - 현재 대여중인 기기 목록
    public List<Map<String, Object>> getCurrentRentalList() {
        return barrierfreeRentalSqlMapper.findCurrentRentalList();
    }

    // 관리자 - 실제반납일 update
    public void updateReturnedAtDate(int rentalId) {
        barrierfreeRentalSqlMapper.updateReturnedAt(rentalId);
    }

    // 관리자 - 현재 대여중인 학생 목록
    public List<Map<String, Object>> getCurrentRentalStudentList() {
        return barrierfreeRentalSqlMapper.findCurrentRentalStudentList();
    }
    
    // 관리자 - 대여 제한 기록
    
    public List<Map<String, Object>> getPenaltyList() {
        return barrierfreeRentalSqlMapper.findPenaltytList();
    }
    
    public BfRentalRentalRecordDto getRentalRecordByRentalId(int rentalId) {
        return barrierfreeRentalSqlMapper.findRentalRecordByRentalId(rentalId);
    }
    
    // 관리자 - 제재 기록 추가
    public void insertPenalty(int rentalId){

        // 1. rental 정보 가져오기
        BfRentalRentalRecordDto rental = barrierfreeRentalSqlMapper.findRentalRecordByRentalId(rentalId);

        // 2. 해당 학생의 기존 제재 횟수 조회
        int count = barrierfreeRentalSqlMapper.countPenaltyByStudentId(rental.getDisabilityStudentId());

        // 3. category(제재 기간 종류) 계산
        int categoryId = switch (count + 1) {
            case 1-> 1;
            case 2 -> 2;
            default -> 3;
        };

        // 4.제재 시작일/종료일 계산
        LocalDate start = rental.getReturnedAt().toLocalDate();
        LocalDate end = (categoryId == 3) ? null : start.plusMonths(categoryId == 1 ? 1 : 6);

        // 5. DTO 구성
        BfRentalPenaltyRecordDto dto = new BfRentalPenaltyRecordDto();
        dto.setRentalId(rentalId);
        dto.setCategoryId(categoryId);
        dto.setStartDate(start);
        dto.setEndDate(end);
        dto.setReason("연체");

        // 6. insert 실행
        barrierfreeRentalSqlMapper.insertPenaltyRecord(dto);
    }

    // 관리자 - 대여 기록 전체 가져오기
    // public List<Map<String, Object>> getRentalList(int page) {
    //     return barrierfreeRentalSqlMapper.findAllRentalList(page);
    // }

    // 관리자 - 대여 기록 가져오기 : 검색, 페이지
    public List<Map<String, Object>> getRentalListForSearch(int page) {
        int limit = 10;
        int offset = (page - 1) * limit;

        Map<String, Object> params = new HashMap<>();
        params.put("limit", limit);
        params.put("offset", offset);

        return barrierfreeRentalSqlMapper.findAllRentalList(params);
    }

    // 관리자 - 총 대여기록 개수 세기
    public int getRentalCount() {
        return barrierfreeRentalSqlMapper.findRentalCount();
    }

    // 카카오 페이
    public Map<String, Object> popKakao() {
        RestTemplate restTemplate = new RestTemplate();

        // 1. Header
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "SECRET_KEY " + secretKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();
        body.put("cid", cid);
        body.put("partner_order_id", "donation_001");
        body.put("partner_user_id", "anonymous_donor");
        body.put("item_name", "보증금 결제");
        body.put("quantity", 1);
        body.put("total_amount", 15000);
        body.put("vat_amount", 0);
        body.put("tax_free_amount", 0);
        body.put("approval_url", approvalUrl);
        body.put("cancel_url", cancelUrl);
        body.put("fail_url", failUrl);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        String url = "https://open-api.kakaopay.com/online/v1/payment/ready";

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

        return response.getBody();
    }

    // 결제 승인
    public Map<String, Object> kakaoPayApprove(String tid, String pgToken) {
        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "SECRET_KEY " + secretKey);
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, Object> body = new HashMap<>();
        body.put("cid", cid);
        body.put("tid", tid);
        body.put("partner_order_id", "donation_001");
        body.put("partner_user_id", "anonymous_donor");
        body.put("pg_token", pgToken);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);


        String url = "https://open-api.kakaopay.com/online/v1/payment/approve";

        ResponseEntity<Map> response = restTemplate.postForEntity(url, request, Map.class);

        return response.getBody();
    }

    private HttpHeaders getHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "DEV6DF05D37373617CF7D68AB44DF0D9DD3DCCE0");
        headers.set("Content-type", "application/json");

        return headers;
    }

    //// 관리자 - 통계
    // 카드
    public int getTotalRentalCount() {
        return barrierfreeRentalSqlMapper.findTotalRentalCount();
    }
    public int getTotalStudentCount() {
        return barrierfreeRentalSqlMapper.findTotalStudentCount();
    }
    public int getTotalDeviceCount() {
        return barrierfreeRentalSqlMapper.findTotalDeviceCount();
    }
    public int getTotalOverdueCount() {
        return barrierfreeRentalSqlMapper.findTotalOverdueCount();
    }
    // 그래프
    public List<BfRentalMonthlyRentalDto> getMonthlyRentalStats() {
        return barrierfreeRentalSqlMapper.findMonthlyRentalStats();
    }
    public List<BfRentalYearlyRentalDto> getYearlyRentalStats() {
        return barrierfreeRentalSqlMapper.findYearlyRentalStats();
    }
    public List<BfRentalDisabilityTypeRatioDto> getDisabilityTypeRatio() {
        return barrierfreeRentalSqlMapper.findDisabilityTypeRatio();
    }
    public List<BfRentalTopStudentsByRental> getTopStudentsByRental() {
        return barrierfreeRentalSqlMapper.findTopStudentsByRental();
    }
    public List<BfRentalTopDevicesByRental> getTopDevicesByRental() {
        return barrierfreeRentalSqlMapper.findTopDevicesByRental();
    }



}

