package com.choongang.univ.hospital.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

// 승인 응답용 DTO
@Data
public class KakaoApproveResponse {
    private String aid;
    private String tid;

    @JsonProperty("partner_order_id")
    private String partnerOrderId;

    @JsonProperty("partner_user_id")
    private String partnerUserId;

    @JsonProperty("payment_method_type")
    private String paymentMethodType;

    private Amount amount;
    // 필요하다면 card_info, item_name 등 추가 필드도 선언

    @Data
    public static class Amount {
        private int total;

        @JsonProperty("tax_free")
        private int taxFree;

        private int vat;
    }
}