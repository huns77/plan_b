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

import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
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
    public ResponseEntity<?> payDeposit(HttpSession session, @RequestParam("equipmentId") int equipmentId) {
        try {
            Map<String, Object> response = barrierfreeRentalService.popKakao();
            session.setAttribute("tid", response.get("tid")); // 결제 승인용 TID 저장
            session.setAttribute("selectedEquipmentId", equipmentId);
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
    public String kakaoPaySuccess(@RequestParam("pg_token") String pgToken, HttpSession session) {
        String tid = (String) session.getAttribute("tid");
        if (tid == null) {
            // TID가 없는 경우 (예외 상황), 실패 페이지로 리다이렉트
            System.out.println("❌ TID 누락: 결제 준비가 선행되지 않았습니다.");
            return "redirect:/barrierFree/payFail"; // 실패 페이지 URL (예시)
        }

        try {
            // 1. 결제 승인 처리 (서비스 계층 호출)
            barrierfreeRentalService.kakaoPayApprove(tid, pgToken); // 이 메서드는 Map을 반환하지 않아도 됩니다.

            // 2. 학생 & 기기 정보
            BfRegisterDisabilityStudentDto studentDto = (BfRegisterDisabilityStudentDto) session.getAttribute("bfRegisterDisabilityStudentDto");
            Integer equipmentId = (Integer) session.getAttribute("selectedEquipmentId");

            System.out.println("✅ kakaoPaySuccess 진입"); // 이제 이 로그가 찍힐 겁니다.
            System.out.println("📦 TID: " + tid);
            System.out.println("📦 EquipmentID: " + equipmentId);
            System.out.println("📦 Student: " + (studentDto != null ? studentDto.getId() : "null"));

            if (studentDto == null || equipmentId == null) {
                System.out.println("❌ 세션 정보 없음: student=" + studentDto + ", equipmentId=" + equipmentId);
                return "redirect:/barrierFree/payFail?error=info_missing"; // 정보 누락 시 실패 페이지로 리다이렉트
            }

            int studentId = studentDto.getId();

            // 3. 대여 신청 처리
            System.out.println("🤖 대여신청 시도: equipmentId=" + equipmentId + ", studentId=" + studentId);
            barrierfreeRentalService.insertRentalRecord(equipmentId, studentId);

            // 4. 모든 처리가 성공했으니, 사용자 브라우저를 최종 성공 화면으로 리다이렉트
            System.out.println("✅ 결제 및 대여 신청 완료. 성공 페이지로 리다이렉트합니다.");
            return "redirect:/barrierFree/paySuccess"; // <<<<<< 이 경로가 실제 성공 화면을 보여주는 URL입니다.

        } catch (Exception e) {
            System.err.println("❌ 서버 오류 발생 (kakaoPaySuccess): " + e.getMessage());
            e.printStackTrace(); // 자세한 오류 스택 트레이스 출력
            return "redirect:/barrierFree/payFail?error=server_error"; // 오류 발생 시 실패 페이지로 리다이렉트
        }
    }


    
    
}
