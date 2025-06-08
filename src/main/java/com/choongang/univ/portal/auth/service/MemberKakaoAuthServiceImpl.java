package com.choongang.univ.portal.auth.service;


import com.choongang.univ.portal.auth.mapper.MemberAuthSqlMapper;
import com.choongang.univ.portal.dto.*;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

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

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper;
    private final MemberAuthSqlMapper memberAuthSqlMapper;


    @Override
    public StudentDto loginWithKakao(String code) throws IOException, InterruptedException {
        // 인가코드 이용 토큰 요청 -> 토큰 획득 후 -> 사용자 정보 요청 -> 사용자 정보 획득 후 -> 사용자 정보 처리(kakao고유ID저장) / 사용자 찾기(로그인, 세션저장목적)
        KakaoTokenResponse tokenResponse = getAccessToken(code);
        KakaoUserResponse userInfo = getUserInfo(tokenResponse.getAccessToken());

        String kakaoId = String.valueOf(userInfo.getId());
        String nickname = Optional.ofNullable(userInfo.getKakaoAccount())
                .map(KakaoUserResponse.KakaoAccount::getProfile)
                .map(KakaoUserResponse.KakaoAccount.Profile::getNickname)
                .orElseThrow(() -> new IllegalArgumentException("카카오 계정에서 닉네임 정보를 받아올 수 없습니다."));

//        String email = Optional.ofNullable(userInfo.getKakaoAccount())
//                .map(KakaoUserResponse.KakaoAccount::getEmail)
//                .orElseThrow(() -> new IllegalArgumentException("카카오 계정에서 이메일 정보를 받아올 수 없습니다."));
//
//        // 이메일로 학생 정보 조회
//        StudentDto studentDto = Optional.ofNullable(memberAuthSqlMapper.findStudentDtoByEmail(email))
//                .orElseThrow(() -> new IllegalArgumentException("등록되지 않은 학생입니다."));

        // 닉네임으로 학생 정보 조회
        StudentDto studentDto = Optional.ofNullable(memberAuthSqlMapper.findStudentDtoByNickName(nickname))
                .orElseThrow(() -> new IllegalArgumentException("등록되지 않은 학생입니다."));

        // 최초 로그인이라면 kakao_id 저장
        if (studentDto.getKakaoId() == null) {
            studentDto.setKakaoId(kakaoId);
            memberAuthSqlMapper.updateStudentKakaoId(studentDto);
        }

        return studentDto;
    }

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

}
