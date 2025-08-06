package com.choongang.univ.portal.auth.service;


import com.choongang.univ.portal.auth.mapper.MemberAuthSqlMapper;
import com.choongang.univ.portal.dto.*;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import java.io.IOException;
import java.net.URI;
import java.net.http.*;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberKakaoAuthServiceImpl implements MemberKakaoAuthService {

    @Value("${kakao.client.id}")
    private String clientId;

    @Value("${kakao.client.secret}")
    private String clientSecret;

    @Value("${kakao.redirect.uri}")
    private String redirectUri;

    @Value("${kakao.redirect.login-uri}")
    private String loginRedirectUri;

    @Value("${kakao.redirect.connect-uri}")
    private String connectRedirectUri;

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper;
    private final MemberAuthSqlMapper memberAuthSqlMapper;
    private final WebClient kakaoWebClient;

//    @Override
//    public StudentDto loginWithKakao(String code) throws IOException, InterruptedException {
//        // 인가코드 이용 토큰 요청 -> 토큰 획득 후 -> 사용자 정보 요청 -> 사용자 정보 획득 후 -> 사용자 정보 처리(kakao고유ID저장) / 사용자 찾기(로그인, 세션저장목적)
//        KakaoTokenResponse tokenResponse = getAccessToken(code);
//        KakaoUserResponse userInfo = getUserInfo(tokenResponse.getAccessToken());
//
//        String kakaoId = String.valueOf(userInfo.getId());
//        String nickname = Optional.ofNullable(userInfo.getKakaoAccount())
//                .map(KakaoUserResponse.KakaoAccount::getProfile)
//                .map(KakaoUserResponse.KakaoAccount.Profile::getNickname)
//                .orElseThrow(() -> new IllegalArgumentException("카카오 계정에서 닉네임 정보를 받아올 수 없습니다."));
//
//
//        // 닉네임으로 학생 정보 조회
//        StudentDto studentDto = Optional.ofNullable(memberAuthSqlMapper.findStudentDtoByNickName(nickname))
//                .orElseThrow(() -> new IllegalArgumentException("등록되지 않은 학생입니다."));
//
//        // 최초 로그인이라면 kakao_id 저장
//        if (studentDto.getKakaoId() == null) {
//            studentDto.setKakaoId(kakaoId);
//            memberAuthSqlMapper.updateStudentKakaoId(studentDto);
//        }
//
//        return studentDto;
//    }

    private KakaoTokenResponse getAccessToken(String code) throws IOException, InterruptedException {
        // 인가코드 이용 토큰 요청
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://kauth.kakao.com/oauth/token"))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(
                        "grant_type=authorization_code"
                                + "&client_id=" + clientId
                                + "&redirect_uri=" + redirectUri
                                + "&code=" + code
                                + "&client_secret=" + clientSecret))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return objectMapper.readValue(response.body(), KakaoTokenResponse.class);
    }

    private KakaoUserResponse getUserInfo(String accessToken) throws IOException, InterruptedException {
        // 토큰 이용 사용자 정보 요청
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://kapi.kakao.com/v2/user/me"))
                .header("Authorization", "Bearer " + accessToken)
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return objectMapper.readValue(response.body(), KakaoUserResponse.class);
    }


//    @Override
//    public StudentDto loginWithKakao(String code) throws IOException, InterruptedException {
//        String token   = getAccessToken(code).getAccessToken();
//        String kakaoId = String.valueOf(getUserInfo(token).getId());
//        // DB에서 kakao_id 로 학생 검색
//        StudentDto std = memberAuthSqlMapper.findByKakaoId(kakaoId);
//        return std;  // 없으면 null 리턴
//    }

    /** 로그인용 */
    @Override
    public StudentDto loginWithKakao(String code) throws IOException, InterruptedException {
        // 로그인 flow 에서는 loginRedirectUri 사용
        KakaoTokenResponse tokenResp = getAccessToken(code, loginRedirectUri);
        String kakaoId = String.valueOf(getUserInfo(tokenResp.getAccessToken()).getId());
        return memberAuthSqlMapper.findByKakaoId(kakaoId);
    }
//
//    @Override
//    public void connectKakao(int studentId, String code) throws IOException, InterruptedException {
//        log.info("code = " + code);
//        String token   = getAccessToken(code).getAccessToken();
//        String kakaoId = String.valueOf(getUserInfo(token).getId());
//        StudentDto dto = new StudentDto();
//        dto.setId(studentId);
//        dto.setKakaoId(kakaoId);
//        memberAuthSqlMapper.updateStudentKakaoId(dto);
//    }

    /** 연결용 */
    @Override
//    @Transactional
    public void connectKakao(int studentId, String code) throws IOException, InterruptedException {
        // connectRedirectUri 를 넘겨서 getAccessToken 호출
        KakaoTokenResponse tokenResp = getAccessToken(code, connectRedirectUri);
        String kakaoId = String.valueOf(getUserInfo(tokenResp.getAccessToken()).getId());
        log.info("▶ 카카오 연결 성공: studentId={}, kakaoId={}", studentId, kakaoId);

        StudentDto dto = new StudentDto();
        dto.setId(studentId);
        dto.setKakaoId(kakaoId);
        memberAuthSqlMapper.updateStudentKakaoId(dto);
    }

    /** 공통: redirectUri를 파라미터로 받도록 수정 */
    private KakaoTokenResponse getAccessToken(String code, String redirectUri) throws IOException, InterruptedException {
        log.info("▶ getAccessToken, code={}, redirectUri={}", code, redirectUri);
        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("grant_type", "authorization_code");
        form.add("client_id",   clientId);
        form.add("client_secret", clientSecret);      // ← 이 라인을 추가
        form.add("redirect_uri", redirectUri);
        form.add("code", code);

        return kakaoWebClient.post()
                .uri("https://kauth.kakao.com/oauth/token")
                .header("Content-Type", "application/x-www-form-urlencoded;charset=utf-8")
                .body(BodyInserters.fromFormData(form))
                .retrieve()
                .bodyToMono(KakaoTokenResponse.class)
                .block();
    }
}
