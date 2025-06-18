package com.choongang.univ.job.reserve.service;

import org.springframework.http.HttpMethod;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriUtils;

import com.choongang.univ.job.reserve.dto.JobBuildingDto;
import com.choongang.univ.job.reserve.mapper.JobReserveMapSqlMapper;
import com.fasterxml.jackson.databind.JsonNode;

@Service
public class JobReserveMapServiceImpl {

    @Autowired
    private JobReserveMapSqlMapper jobReserveMapSqlMapper;

// @Value("${kakao.rest-api-key}")  - 나중엔 이렇게 써야함 테스트니까 걍 하드 코딩 ,
// private String kakaoApiKey;
    private final String kakaoApiKey = "8cd0971a32103003f16cea9c8890de77"; // REST-API 키

    
    private final RestTemplate restTemplate = new RestTemplate(); // 카카오 인증헤더용

public JobBuildingDto saveCoordinatesFromAddress(String address, int buildingId) {     
    String url = "https://dapi.kakao.com/v2/local/search/address.json?query=" + 
                 UriUtils.encode(address, StandardCharsets.UTF_8);

    HttpHeaders headers = new HttpHeaders();
    headers.set("Authorization", "KakaoAK " + kakaoApiKey);
    HttpEntity<Void> entity = new HttpEntity<>(headers);

    try {
        ResponseEntity<JsonNode> response = restTemplate.exchange(url, HttpMethod.GET, entity, JsonNode.class);
        JsonNode documents = response.getBody().get("documents");
        System.out.println("📦 응답 원문: " + response.getBody().toPrettyString());

        if (documents == null || documents.size() == 0) {
            System.out.println("🚨 Kakao API 응답에 'documents'가 없거나 비어있습니다. 주소: " + address);
            return null;  // ← 리턴 추가
        }

        float lat = Float.parseFloat(documents.get(0).get("y").asText());
        float lng = Float.parseFloat(documents.get(0).get("x").asText());

        JobBuildingDto jobBuildingDto = new JobBuildingDto();
        jobBuildingDto.setId(buildingId);
        jobBuildingDto.setLatitude(lat);
        jobBuildingDto.setLongitude(lng);

        System.out.println("📌 주소 변환 성공! 위도: " + lat + ", 경도: " + lng);

        jobReserveMapSqlMapper.updateCoordinates(jobBuildingDto);

        return jobBuildingDto;  // ← 결과 리턴

    } catch (Exception e) {
        System.err.println("🚫 주소(" + address + ")의 좌표 저장 중 오류 발생: " + e.getMessage());
        e.printStackTrace();
        return null;  // ← 예외 시에도 null 리턴
    }
}

}
