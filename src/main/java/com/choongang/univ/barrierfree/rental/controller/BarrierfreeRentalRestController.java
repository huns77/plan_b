package com.choongang.univ.barrierfree.rental.controller;


import java.io.File;
import org.springframework.http.HttpHeaders;

import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.core.io.Resource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.UrlResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import com.choongang.univ.barrierfree.rental.service.BarrierfreeRentalServiceImpl;

import jakarta.servlet.http.HttpSession;


@RestController
@RequestMapping("/api/barrierFree")
public class BarrierfreeRentalRestController {
    @Autowired
    private BarrierfreeRentalServiceImpl barrierfreeRentalService;

    @Autowired @Qualifier("fileRootPath")
    private String fileRootPath;

    @RequestMapping("/getEquipmentByDisabledId")
    public List<Map<String, Object>> getEquipmentByDisabledType(@RequestParam("disabledId") int disabledId) {
        if (disabledId == 0) {
            // 전체 목록 가져오기
            return barrierfreeRentalService.getAllEquipments();
        } else {
            // 특정 장애유형만 가져오기
            return barrierfreeRentalService.getEquipmentsByDisabledType(disabledId);
        }
    }

    @RequestMapping("/barrierfree/image/{categoryId}/{fileName}")
    @ResponseBody
    public ResponseEntity<Resource> serveImage(
            @PathVariable int categoryId,
            @PathVariable String fileName) {

        try {
            // 경로 조합
            String fullPath = fileRootPath + "equipment/" + categoryId + "/" + fileName;
            File file = new File(fullPath);

            if (!file.exists()) {
                return ResponseEntity.notFound().build();
            }

            UrlResource resource = new UrlResource(file.toURI());
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, Files.probeContentType(file.toPath()))
                    .body(resource);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    // 기기번호별 후기 목록 API
    @GetMapping("/reviewList")
    public List<Map<String, Object>> getReviews(@RequestParam("equipmentId") int equipmentId) {
        return barrierfreeRentalService.getReviewListByEquipmentId(equipmentId);
    }


    // 카카오페이 띄우기
    @PostMapping("/payDeposit")
    public ResponseEntity<?> payDeposit(HttpSession session) {
        try {
            Map<String, Object> response = barrierfreeRentalService.popKakao();
            session.setAttribute("tid", response.get("tid")); // 결제 승인용 TID 저장
            return ResponseEntity.ok(response);
        } catch (HttpClientErrorException e) {
            return ResponseEntity
                .status(e.getStatusCode())
                .body(Map.of("error", "카카오페이 준비 요청 실패", "message", e.getResponseBodyAsString()));
        } catch (Exception e) {
            return ResponseEntity
                .internalServerError()
                .body(Map.of("error", "서버 오류", "message", e.getMessage()));
        }


    }

    // 카카오페이 결제 승인
    
    // 카카오페이 결제 성공 후 호출
    @GetMapping("/rental/success")
    public ResponseEntity<?> kakaoPaySuccess(@RequestParam("pg_token") String pgToken, HttpSession session) {
        String tid = (String) session.getAttribute("tid");
        if (tid == null) {
            return ResponseEntity
                .badRequest()
                .body(Map.of("error", "TID 누락", "message", "결제 준비가 선행되지 않았습니다."));
        }

        try {
            Map<String, Object> response = barrierfreeRentalService.kakaoPayApprove(tid, pgToken);
            return ResponseEntity.ok(response);
        } catch (HttpClientErrorException e) {
            return ResponseEntity
                .status(e.getStatusCode())
                .body(Map.of("error", "카카오페이 승인 요청 실패", "message", e.getResponseBodyAsString()));
        } catch (Exception e) {
            return ResponseEntity
                .internalServerError()
                .body(Map.of("error", "서버 오류", "message", e.getMessage()));
        }
    }


    
    
}
