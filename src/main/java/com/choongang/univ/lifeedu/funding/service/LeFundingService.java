   
package com.choongang.univ.lifeedu.funding.service;

import java.util.List;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingDto;
import com.choongang.univ.lifeedu.funding.dto.LeFundingImageDto;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingImageMapper;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingMapper;
import com.choongang.univ.lifeedu.funding.mapper.LeFundingParticipantMapper;

@Service
public class LeFundingService {

    @Autowired
    private LeFundingMapper leFundingMapper;
    @Autowired
    private LeFundingParticipantMapper leFundingParticipantMapper;
    @Autowired
    private LeFundingImageMapper leFundingImageMapper;

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    // 최근 펀딩 리스트 + 참여자 수 포함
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
            String category = funding.getCategory();
            String categoryLabel;
            switch (category) {
                case "CURRICULUM":
                    categoryLabel = "교육";
                    break;
                case "WELFARE":
                    categoryLabel = "복지/편의시설";
                    break;
                case "SUPPORT":
                    categoryLabel = "장비/물품지원";
                    break;
                case "ETC":
                    categoryLabel = "기타";
                    break;
                default:
                    categoryLabel = "기타";
                    break;
            }
            String status = funding.getStatus();
            String statusLabel;

            switch (status) {
                case "SUBMITTED":
                    statusLabel = "제출됨";
                    break;
                case "APPROVED":
                    statusLabel = "승인됨";
                    break;
                case "REJECTED":
                    statusLabel = "반려됨";
                    break;
                case "OPENED":
                    statusLabel = "오픈됨";
                    break;
                case "CLOSED":
                    statusLabel = "마감됨";
                    break;
                case "CLOSED_SUCCESS":
                    statusLabel = "펀딩 성공";
                    break;
                case "CLOSED_FAIL":
                    statusLabel = "펀딩 실패";
                    break;
                default:
                    statusLabel = "알 수 없음";
                    break;
            }

            map.put("statusLabel", statusLabel);
            map.put("categoryLabel", categoryLabel);
            resultList.add(map);
        }
        return resultList;
    }

    // 인기 펀딩 TOP 3 + 참여자 수 포함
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
            String category = funding.getCategory();
            String categoryLabel;
            switch (category) {
                case "CURRICULUM":
                    categoryLabel = "교육";
                    break;
                case "WELFARE":
                    categoryLabel = "복지/편의시설";
                    break;
                case "SUPPORT":
                    categoryLabel = "장비/물품지원";
                    break;
                case "ETC":
                    categoryLabel = "기타";
                    break;
                default:
                    categoryLabel = "기타";
                    break;
            }
            String status = funding.getStatus();
            String statusLabel;

            switch (status) {
                case "SUBMITTED":
                    statusLabel = "제출됨";
                    break;
                case "APPROVED":
                    statusLabel = "승인됨";
                    break;
                case "REJECTED":
                    statusLabel = "반려됨";
                    break;
                case "OPENED":
                    statusLabel = "오픈됨";
                    break;
                case "CLOSED":
                    statusLabel = "마감됨";
                    break;
                case "CLOSED_SUCCESS":
                    statusLabel = "펀딩 성공";
                    break;
                case "CLOSED_FAIL":
                    statusLabel = "펀딩 실패";
                    break;
                default:
                    statusLabel = "알 수 없음";
                    break;
            }

            map.put("statusLabel", statusLabel);
            map.put("categoryLabel", categoryLabel);
            resultList.add(map);
        }
        return resultList;
    }

    // 오픈 예정 펀딩 리스트 + 참여자 수 포함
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
            String category = funding.getCategory();
            String categoryLabel;
            switch (category) {
                case "CURRICULUM":
                    categoryLabel = "교육";
                    break;
                case "WELFARE":
                    categoryLabel = "복지/편의시설";
                    break;
                case "SUPPORT":
                    categoryLabel = "장비/물품지원";
                    break;
                case "ETC":
                    categoryLabel = "기타";
                    break;
                default:
                    categoryLabel = "기타";
                    break;
            }
            String status = funding.getStatus();
            String statusLabel;

            switch (status) {
                case "SUBMITTED":
                    statusLabel = "제출됨";
                    break;
                case "APPROVED":
                    statusLabel = "승인됨";
                    break;
                case "REJECTED":
                    statusLabel = "반려됨";
                    break;
                case "OPENED":
                    statusLabel = "오픈됨";
                    break;
                case "CLOSED":
                    statusLabel = "마감됨";
                    break;
                case "CLOSED_SUCCESS":
                    statusLabel = "펀딩 성공";
                    break;
                case "CLOSED_FAIL":
                    statusLabel = "펀딩 실패";
                    break;
                default:
                    statusLabel = "알 수 없음";
                    break;
            }

            map.put("statusLabel", statusLabel);
            map.put("categoryLabel", categoryLabel);
            resultList.add(map);
        }
        return resultList;
    }

    // 종료된 펀딩 리스트
    public List<Map<String, Object>> getClosedFundingList() {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<LeFundingDto> fundingList = leFundingMapper.selectClosedFundingList();
        for (LeFundingDto funding : fundingList) {
            Map<String, Object> map = new HashMap<>();
            int participantCount = leFundingMapper.selectParticipantCountByFundingId(funding.getId());
            LeStudentDto leStudentDto = leFundingMapper.findUserById(funding.getStudentId());
            map.put("funding", funding);
            map.put("participantCount", participantCount);
            map.put("studentName", leStudentDto != null ? leStudentDto.getName() : "이름없음");
            String category = funding.getCategory();
            String categoryLabel;
            switch (category) {
                case "CURRICULUM":
                    categoryLabel = "교육";
                    break;
                case "WELFARE":
                    categoryLabel = "복지/편의시설";
                    break;
                case "SUPPORT":
                    categoryLabel = "장비/물품지원";
                    break;
                case "ETC":
                    categoryLabel = "기타";
                    break;
                default:
                    categoryLabel = "기타";
                    break;
            }
            String status = funding.getStatus();
            String statusLabel;

            switch (status) {
                case "SUBMITTED":
                    statusLabel = "제출됨";
                    break;
                case "APPROVED":
                    statusLabel = "승인됨";
                    break;
                case "REJECTED":
                    statusLabel = "반려됨";
                    break;
                case "OPENED":
                    statusLabel = "오픈됨";
                    break;
                case "CLOSED":
                    statusLabel = "마감됨";
                    break;
                case "CLOSED_SUCCESS":
                    statusLabel = "펀딩 성공";
                    break;
                case "CLOSED_FAIL":
                    statusLabel = "펀딩 실패";
                    break;
                default:
                    statusLabel = "알 수 없음";
                    break;
            }

            map.put("statusLabel", statusLabel);
            map.put("categoryLabel", categoryLabel);
            resultList.add(map);
        }
        return resultList;
    }

    // 특정 펀딩의 참여자 수
    public int getParticipantCountByFundingId(int fundingId) {
        return leFundingMapper.selectParticipantCountByFundingId(fundingId);
    }

    // 키워드 기반 검색 + 참여자 수 포함
    public List<Map<String, Object>> getFundingListByKeyword(String keyword, String category, String status, List<String> statusList, String sort) {
        List<Map<String, Object>> resultList = new ArrayList<>();

        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("keyword", keyword);
        paramMap.put("category", category);
        paramMap.put("status", status);
        paramMap.put("statusList", statusList);
        paramMap.put("sort", sort);

        List<LeFundingDto> fundingList = leFundingMapper.selectFundingListByKeyword(paramMap);

        for (LeFundingDto funding : fundingList) {
            Map<String, Object> map = new HashMap<>();
            int participantCount = leFundingMapper.selectParticipantCountByFundingId(funding.getId());
            LeStudentDto leStudentDto = leFundingMapper.findUserById(funding.getStudentId());
            map.put("funding", funding);
            map.put("participantCount", participantCount);
            map.put("studentName", leStudentDto != null ? leStudentDto.getName() : "이름없음");

            String categoryLabel;
            switch (funding.getCategory()) {
                case "CURRICULUM":
                    categoryLabel = "교육";
                    break;
                case "WELFARE":
                    categoryLabel = "복지/편의시설";
                    break;
                case "SUPPORT":
                    categoryLabel = "장비/물품지원";
                    break;
                case "ETC":
                    categoryLabel = "기타";
                    break;
                default:
                    categoryLabel = "기타";
                    break;
            }

            String statusLabel;
            switch (funding.getStatus()) {
                case "SUBMITTED":
                    statusLabel = "제출됨";
                    break;
                case "APPROVED":
                    statusLabel = "승인됨";
                    break;
                case "REJECTED":
                    statusLabel = "반려됨";
                    break;
                case "OPENED":
                    statusLabel = "오픈됨";
                    break;
                case "CLOSED":
                    statusLabel = "마감됨";
                    break;
                default:
                    statusLabel = "알 수 없음";
                    break;
            }

            map.put("statusLabel", statusLabel);
            map.put("categoryLabel", categoryLabel);
            resultList.add(map);
        }

        return resultList;
    }

    // 펀딩 상세 조회
    public LeFundingDto getFundingDetailById(int id) {
        return leFundingMapper.selectFundingDetailById(id);
    }

    // 펀딩 ID로 제안자명 조회
    public String getStudentNameByFundingId(int fundingId) {
        LeFundingDto funding = leFundingMapper.selectFundingDetailById(fundingId);
        LeStudentDto student = leFundingMapper.findUserById(funding.getStudentId());
        return student != null ? student.getName() : "이름없음";
    }

    // 펀딩 ID로 카테고리 한글 라벨 반환
    public String getCategoryLabelByFundingId(int fundingId) {
        LeFundingDto funding = leFundingMapper.selectFundingDetailById(fundingId);
        String category = funding.getCategory();
        switch (category) {
            case "CURRICULUM":
                return "교육";
            case "WELFARE":
                return "복지/편의시설";
            case "SUPPORT":
                return "장비/물품지원";
            case "ETC":
                return "기타";
            default:
                return "기타";
        }
    }

    // 펀딩 등록
    public void writeFunding(LeFundingDto dto, MultipartFile thumbnailFile, List<MultipartFile> images) {
        // (2) 썸네일 저장
        if (thumbnailFile != null && !thumbnailFile.isEmpty()) {
            String orig = thumbnailFile.getOriginalFilename();
            String ext = orig != null && orig.contains(".")
                    ? orig.substring(orig.lastIndexOf('.'))
                    : "";
            String savedName = UUID.randomUUID().toString() + ext;
            Path thumbDir = Paths.get(fileRootPath, "funding", "thumb");
            Path thumbPath = thumbDir.resolve(savedName);
            try {
                Files.createDirectories(thumbDir);
                thumbnailFile.transferTo(thumbPath.toFile());
            } catch (IOException e) {
                throw new RuntimeException("썸네일 저장 실패: " + orig, e);
            }
            // 웹에서 접근 가능한 URL
            dto.setThumbnailUrl("/uploadFiles/funding/thumb/" + savedName);
        }

        // (3) 펀딩 기본 정보 INSERT
        // MyBatis 설정(useGeneratedKeys=true) 으로 dto.id에 PK가 채워집니다.
        leFundingMapper.insertFunding(dto);
        int fundingId = dto.getId();

        // (4) 펀딩 이미지(여러 개) 저장 및 메타 INSERT
        if (images != null) {
            Path imgDir = Paths.get(fileRootPath, "funding", "images");
            try {
                Files.createDirectories(imgDir);
            } catch (IOException e) {
                throw new RuntimeException("이미지 디렉터리 생성 실패", e);
            }
            for (MultipartFile mf : images) {
                if (mf == null || mf.isEmpty())
                    continue;

                String orig = mf.getOriginalFilename();
                String ext = orig != null && orig.contains(".")
                        ? orig.substring(orig.lastIndexOf('.'))
                        : "";
                String savedName = UUID.randomUUID().toString() + ext;
                Path target = imgDir.resolve(savedName);
                try {
                    mf.transferTo(target.toFile());
                } catch (IOException e) {
                    throw new RuntimeException("펀딩 이미지 저장 실패: " + orig, e);
                }

                // DB에 메타 정보 저장
                LeFundingImageDto img = new LeFundingImageDto();
                img.setFundingId(fundingId);
                img.setImageName(orig);
                img.setImageUrl("/uploadFiles/funding/images/" + savedName);
                img.setUploadedAt(LocalDateTime.now());
                leFundingImageMapper.insertFundingImage(img);
            }
        }
    }

    // 펀딩 삭제
    public void cancelParticipation(int fundingId, int studentId) {
        leFundingParticipantMapper.deleteParticipation(fundingId, studentId);
    }

    // 펀딩 이미지 불러오기
    public List<LeFundingImageDto> getFundingImagesByFundingId(int fundingId) {
        return leFundingImageMapper.selectFundingImagesByFundingId(fundingId);
    }

     // 펀딩 상태 업데이트
    public void updateFundingStatus(int id, String status) {
        leFundingMapper.updateFundingStatus(id, status);
    }

    public void updateParticipantCount(int fundingId, int participantCount) {
    leFundingMapper.updateParticipantCount(fundingId, participantCount);
}

    // 펀딩 상태 자동 갱신 로직
    public void updateFundingStatusIfNeeded(LeFundingDto funding) {
        if (funding == null) return;

        String status = funding.getStatus();
        if (!"OPENED".equals(status)) return; // 오픈 상태가 아닌 경우 갱신 안함

        LocalDate now = LocalDate.now();
        LocalDate closeDate = funding.getCloseDate();

        if (closeDate == null || now.isBefore(closeDate)) return; // 마감 안 됨

        int currentCount = leFundingMapper.selectParticipantCountByFundingId(funding.getId());
        leFundingMapper.updateParticipantCount(funding.getId(), currentCount);

        int targetCount = funding.getGoalCount(); // goalCount 사용

        if (currentCount >= targetCount) {
            updateFundingStatus(funding.getId(), "CLOSED_SUCCESS");
            funding.setStatus("CLOSED_SUCCESS");
        } else {
            updateFundingStatus(funding.getId(), "CLOSED_FAIL");
            funding.setStatus("CLOSED_FAIL");
        }
        System.out.println("[DEBUG] 참여자 수 업데이트: fundingId=" + funding.getId() + ", count=" + currentCount);
    }

    // 펀딩 수정
    public void updateFunding(LeFundingDto dto, MultipartFile thumbnailFile, List<MultipartFile> images) {
        // 썸네일 처리
        if (thumbnailFile != null && !thumbnailFile.isEmpty()) {
            String orig = thumbnailFile.getOriginalFilename();
            String ext = orig != null && orig.contains(".") ? orig.substring(orig.lastIndexOf('.')) : "";
            String savedName = UUID.randomUUID().toString() + ext;
            Path thumbDir = Paths.get(fileRootPath, "funding", "thumb");
            Path thumbPath = thumbDir.resolve(savedName);
            try {
                Files.createDirectories(thumbDir);
                thumbnailFile.transferTo(thumbPath.toFile());
            } catch (IOException e) {
                throw new RuntimeException("썸네일 저장 실패: " + orig, e);
            }
            dto.setThumbnailUrl("/uploadFiles/funding/thumb/" + savedName);
        }

        // DB 업데이트
        int updated = leFundingMapper.updateFundingById(dto);
        if (updated == 0) {
            throw new RuntimeException("수정 권한이 없거나 존재하지 않는 펀딩입니다.");
        }

        // 이미지 수정 처리 (기존 이미지 삭제 후 새로운 이미지 저장)
        if (images != null && !images.isEmpty()) {
            // 기존 이미지 삭제
            leFundingImageMapper.deleteFundingImageById(dto.getId());

            Path imgDir = Paths.get(fileRootPath, "funding", "images");
            try {
                Files.createDirectories(imgDir);
            } catch (IOException e) {
                throw new RuntimeException("이미지 디렉터리 생성 실패", e);
            }

            for (MultipartFile mf : images) {
                if (mf == null || mf.isEmpty()) continue;

                String orig = mf.getOriginalFilename();
                String ext = orig != null && orig.contains(".") ? orig.substring(orig.lastIndexOf('.')) : "";
                String savedName = UUID.randomUUID().toString() + ext;
                Path target = imgDir.resolve(savedName);
                try {
                    mf.transferTo(target.toFile());
                } catch (IOException e) {
                    throw new RuntimeException("펀딩 이미지 저장 실패: " + orig, e);
                }

                // DB에 이미지 정보 저장
                LeFundingImageDto img = new LeFundingImageDto();
                img.setFundingId(dto.getId());
                img.setImageName(orig);
                img.setImageUrl("/uploadFiles/funding/images/" + savedName);
                img.setUploadedAt(LocalDateTime.now());
                leFundingImageMapper.insertFundingImage(img);
            }
        }
    }
}