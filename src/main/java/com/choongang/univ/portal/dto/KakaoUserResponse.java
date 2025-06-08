package com.choongang.univ.portal.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

// 사용자 정보 조회 응답 DTO
@Data
public class KakaoUserResponse {
//    private Long id;
//
//    @JsonProperty("kakao_account")
//    private KakaoAccount kakaoAccount;
//
//    @Data
//    public static class KakaoAccount {
//        private String email;
//        private Profile profile;
//
//        @Data
//        public static class Profile {
//            private String nickname;
//        }
//    }

    private Long id;

    @JsonProperty("kakao_account")
    private KakaoAccount kakaoAccount;

    @Data
    public static class KakaoAccount {
        private Profile profile;

        @Data
        public static class Profile {
            private String nickname;
        }
    }
}