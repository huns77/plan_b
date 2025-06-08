package com.choongang.univ.portal.auth.service;

import com.choongang.univ.portal.dto.KakaoTokenResponse;
import com.choongang.univ.portal.dto.KakaoUserResponse;
import com.choongang.univ.portal.dto.StudentDto;
import reactor.core.publisher.Mono;

import java.io.IOException;

public interface MemberKakaoAuthService {
    StudentDto loginWithKakao(String code) throws IOException, InterruptedException;
}
