package com.choongang.univ.lifeedu.funding.service;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingMapper;

@Service
public class LeFundingService {

    @Autowired
    private LeFundingMapper leFundingMapper;

    // 1. 최근 펀딩 리스트 + 참여자 수 포함
    public List<Map<String, Object>> getRecentFundingList() {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<LeFundingDto> fundingList = leFundingMapper.selectRecentFundingList();

        for (LeFundingDto funding : fundingList) {
            Map<String, Object> map = new HashMap<>();
            int participantCount = leFundingMapper.selectParticipantCountByFundingId(funding.getId());
            LeStudentDto leStudentDto = leFundingMapper.findUserById(funding.getStudentId());
            map.put("funding", funding);
            map.put("participantCount", participantCount);
            map.put("studentName", leStudentDto != null ? leStudentDto.getName() : "이름없음");
            resultList.add(map);
        }
        return resultList;
    }

    // 2. 인기 펀딩 TOP 3 + 참여자 수 포함
    public List<Map<String, Object>> getTop3PopularFunding() {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<LeFundingDto> fundingList = leFundingMapper.selectTop3PopularFunding();

        for (LeFundingDto funding : fundingList) {
            Map<String, Object> map = new HashMap<>();
            int participantCount = leFundingMapper.selectParticipantCountByFundingId(funding.getId());
            LeStudentDto leStudentDto = leFundingMapper.findUserById(funding.getStudentId());
            map.put("funding", funding);
            map.put("participantCount", participantCount);
            map.put("studentName", leStudentDto != null ? leStudentDto.getName() : "이름없음");
            resultList.add(map);
        }
        return resultList;
    }

    // 3. 오픈 예정 펀딩 리스트 + 참여자 수 포함
    public List<Map<String, Object>> getUpcomingFundingList() {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<LeFundingDto> fundingList = leFundingMapper.selectUpcomingFundingList();

        for (LeFundingDto funding : fundingList) {
            Map<String, Object> map = new HashMap<>();
            int participantCount = leFundingMapper.selectParticipantCountByFundingId(funding.getId());
            LeStudentDto leStudentDto = leFundingMapper.findUserById(funding.getStudentId());
            map.put("funding", funding);
            map.put("participantCount", participantCount);
            map.put("studentName", leStudentDto != null ? leStudentDto.getName() : "이름없음");
            resultList.add(map);
        }
        return resultList;
    }

    // 4. 특정 펀딩의 참여자 수
    public int getParticipantCountByFundingId(int fundingId) {
        return leFundingMapper.selectParticipantCountByFundingId(fundingId);
    }

    // 5. 키워드 기반 검색 + 참여자 수 포함
    public List<Map<String, Object>> getFundingListByKeyword(String keyword) {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<LeFundingDto> fundingList = leFundingMapper.selectFundingListByKeyword(keyword);

        for (LeFundingDto funding : fundingList) {
            Map<String, Object> map = new HashMap<>();
            int participantCount = leFundingMapper.selectParticipantCountByFundingId(funding.getId());
            LeStudentDto leStudentDto = leFundingMapper.findUserById(funding.getStudentId());
            map.put("funding", funding);
            map.put("participantCount", participantCount);
            map.put("studentName", leStudentDto != null ? leStudentDto.getName() : "이름없음");
            resultList.add(map);
        }
        return resultList;
    }

    // 6. 펀딩 상세 조회
    public LeFundingDto getFundingDetailById(int id) {
        return leFundingMapper.selectFundingDetailById(id);
    }

    // 7. 특정 학생이 등록한 펀딩 리스트 (마이페이지용) + 참여자 수 포함
    public List<Map<String, Object>> getFundingListByStudentId(int studentId) {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<LeFundingDto> fundingList = leFundingMapper.selectFundingListByStudentId(studentId);

        for (LeFundingDto funding : fundingList) {
            Map<String, Object> map = new HashMap<>();
            int participantCount = leFundingMapper.selectParticipantCountByFundingId(funding.getId());
            LeStudentDto leStudentDto = leFundingMapper.findUserById(funding.getStudentId());
            map.put("funding", funding);
            map.put("participantCount", participantCount);
            map.put("studentName", leStudentDto != null ? leStudentDto.getName() : "이름없음");
            resultList.add(map);
        }
        return resultList;
    }
    // 8. 펀딩 ID로 제안자명 조회
    public String getStudentNameByFundingId(int fundingId) {
        LeFundingDto funding = leFundingMapper.selectFundingDetailById(fundingId);
        LeStudentDto student = leFundingMapper.findUserById(funding.getStudentId());
        return student != null ? student.getName() : "이름없음";
    }

    // 9. 펀딩 ID로 카테고리 한글 라벨 반환
    public String getCategoryLabelByFundingId(int fundingId) {
        LeFundingDto funding = leFundingMapper.selectFundingDetailById(fundingId);
        String category = funding.getCategory();
        switch (category) {
            case "CURRICULUM": return "교육";
            case "WELFARE": return "복지/편의시설";
            case "SUPPORT": return "장비/물품지원";
            case "ETC": return "기타";
            default: return "기타";
        }
    }

    // 10. 펀딩 등록
    public void writeFunding(LeFundingDto leFundingDto, MultipartFile thumbnailFile, MultipartFile descImageFile) {
        // 썸네일 이미지 및 설명 이미지 파일 저장 처리
        // 썸네일
        if (thumbnailFile != null && !thumbnailFile.isEmpty()) {
            // 실제 파일 저장 로직 필요 (예시: /uploads/funding/ 썸네일)
            String thumbnailUrl = "/uploads/funding/" + thumbnailFile.getOriginalFilename();
            leFundingDto.setThumbnailUrl(thumbnailUrl);
            // 파일 저장 로직 생략 (예시)
        }
        // 설명 이미지
        if (descImageFile != null && !descImageFile.isEmpty()) {
            // 실제 파일 저장 로직 필요 (예시: /uploads/funding/desc/)
            String descImageUrl = "/uploads/funding/desc/" + descImageFile.getOriginalFilename();
            // DTO에 저장 (예시: leFundingDto.setDescImageUrl(descImageUrl))
            // 파일 저장 로직 생략 (예시)
            // leFundingDto에 descImageUrl 필드가 있으면 set, 없으면 별도 저장 필요
            // 예시: leFundingDto.setDescImageUrl(descImageUrl);
        }
        leFundingMapper.insertFunding(leFundingDto);
        // descImageFile 저장 및 DB연결 필요시 추가
    }

}