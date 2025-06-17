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

        public void saveCoordinatesFromAddress(String address, int buildingId) {     
        // Kakao Geocoding API URL을 생성합니다. 주소는 UTF-8로 인코딩해야 합니다.
        String url = "https://dapi.kakao.com/v2/local/search/address.json?query=" + 
                     UriUtils.encode(address, StandardCharsets.UTF_8);

        // HTTP 헤더에 Kakao API 인증 키를 추가합니다.
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "KakaoAK " + kakaoApiKey);
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        try {
            // Kakao API에 GET 요청을 보내고 JSON 응답을 받습니다.
            ResponseEntity<JsonNode> response = restTemplate.exchange(url, HttpMethod.GET, entity, JsonNode.class);
            // 응답 본문에서 "documents" 필드를 추출합니다.
            JsonNode documents = response.getBody().get("documents");

            // documents가 null이거나 비어있는 경우 (검색 결과가 없는 경우)
            if (documents == null || documents.size() == 0) {
                System.out.println("🚨 Kakao API 응답에 'documents'가 없거나 비어있습니다. 해당 주소에 대한 검색 결과가 없습니다: " + address);
                // 디버깅을 위해 전체 응답 본문을 출력할 수도 있습니다.
                // System.out.println("응답 전체: " + response.getBody().toPrettyString());
                return; // 더 이상 진행하지 않고 메서드 종료
            }

            // 첫 번째 검색 결과에서 위도(y)와 경도(x)를 추출하여 float 타입으로 변환합니다.
            float lat = Float.parseFloat(documents.get(0).get("y").asText());
            float lng = Float.parseFloat(documents.get(0).get("x").asText());
            
            // JobBuildingDto 객체를 생성하고, ID, 위도, 경도를 설정합니다.
            JobBuildingDto jobBuildingDto = new JobBuildingDto();
            jobBuildingDto.setId(buildingId);
            jobBuildingDto.setLatitude(lat);
            jobBuildingDto.setLongitude(lng);
            
            System.out.println("📌 주소 변환 성공! 위도: " + lat + ", 경도: " + lng);
            
            // DB에 좌표 정보를 업데이트합니다. (Mapper를 통해 DB 접근)
            jobReserveMapSqlMapper.updateCoordinates(jobBuildingDto);

        } catch (Exception e) {
            // API 호출 또는 데이터 처리 중 발생할 수 있는 모든 예외를 처리합니다.
            System.err.println("🚫 주소(" + address + ")의 좌표 저장 중 오류 발생: " + e.getMessage());
            e.printStackTrace(); // 예외의 전체 스택 트레이스를 출력하여 디버깅에 도움을 줍니다.
        }
    }

}
