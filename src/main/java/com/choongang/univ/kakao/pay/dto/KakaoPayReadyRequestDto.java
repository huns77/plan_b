package com.choongang.univ.kakao.pay.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class KakaoPayReadyRequestDto {
    private String cid; // 가맹점 코드 (필수) - 서비스 레이어에서 처리?
    private String partner_order_id; // 가맹점 주문번호 (필수)
    private String partner_user_id; // 가맹점 회원 ID (필수)
    private String item_name; // 상품명 (필수)
    private Integer quantity; // 상품 수량 (필수)
    private Integer total_amount; // 전체 결제 금액 (필수)
    private Integer tax_free_amount; // 비과세 금액 (필수)
    private Integer vat_amount; // 부가세 금액 (선택, 없으면 total_amount와 tax_free_amount로 자동 계산)
    private String approval_url; // 결제 성공 시 redirect URL (필수)
    private String cancel_url; // 결제 취소 시 redirect URL (필수)
    private String fail_url; // 결제 실패 시 redirect URL (필수)
    private String custom_json; // 결제 건에 대한 특정 정보를 담기 위한 파라미터 (선택)
}