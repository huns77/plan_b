package com.choongang.univ.kakao.pay.dto;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class KakaoPayApproveResponseDto {
    private String aid; // 요청 고유 번호
    private String tid; // 결제 고유 번호
    private String cid; // 가맹점 코드
    private String sid; // 정기 결제용 SID (정기 결제 시에만 응답)
    private String partner_order_id; // 가맹점 주문번호
    private String partner_user_id; // 가맹점 회원 ID
    private String payment_method_type; // 결제 수단 (CARD 또는 MONEY)
    private Amount amount; // 결제 금액 정보
    private CardInfo card_info; // 결제 카드 정보 (결제 수단이 카드일 경우)
    private String item_name; // 상품 이름
    private String item_code; // 상품 코드 (선택)
    private Integer quantity; // 상품 수량
    private String created_at; // 결제 준비 요청 시각
    private String approved_at; // 결제 승인 시각
    private String payload; // 요청 시 전달한 custom_json 값

    @Data
    public static class Amount {
        private Integer total; // 전체 결제 금액
        private Integer tax_free; // 비과세 금액
        private Integer vat; // 부가세 금액
        private Integer point; // 사용한 포인트 금액
        private Integer discount; // 할인 금액
        private Integer green_deposit; // 컵 보증금 (컵 반환 시 환불)
    }

    @Data
    public static class CardInfo {
        private String kakaopay_deferred_acquiring_corp; // 카카오페이 매입 카드사 한글명 (신한, 현대 등)
        private String kakaopay_issuing_corp; // 카카오페이 발급 카드사 한글명 (신한, 현대 등)
        private String bin; // 카드 BIN (Card Identification Number)
        private String card_type; // 카드 타입 (신용/체크 등)
        private String install_month; // 할부 개월 수
        private String approved_id; // 카드사 승인 번호
        private String interest_free_install; // 무이자 할부 여부 (Y/N)
        private String card_item_code; // 카드 상품 코드
    }
}
