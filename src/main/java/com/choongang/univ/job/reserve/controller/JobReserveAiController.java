package com.choongang.univ.job.reserve.controller;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.job.reserve.dto.JobReservationViewDto;
import com.choongang.univ.job.reserve.service.JobReserveAiServiceImpl;
import com.choongang.univ.job.reserve.service.JobReserveServiceImpl;

@RestController
@RequestMapping("api/job/ai")
public class JobReserveAiController {

    @Autowired
    private JobReserveAiServiceImpl jobReserveAiService;

    @Autowired
    private JobReserveServiceImpl jobReserveService;


    @GetMapping("recommendRoomByDate")
    public Map<String, Object> recommendRoomByDate(@RequestParam("keyword") String keyword) {
        // 1. 날짜 추출 프롬프트 실행
        String aiText = jobReserveAiService.recommendRoomsByDateKeyword(keyword).trim();
        System.out.println(aiText);
        if ("예약 가능한 강의실이 없습니다".equals(aiText)) {
            return Map.of("message", "예약 가능한 강의실이 없습니다.", "rooms", List.of(), "totalCount", 0);
        }

        LocalDate targetDate;
        try {
            targetDate = LocalDate.parse(aiText);
            if (!targetDate.isAfter(LocalDate.now().minusDays(1))) {
                return Map.of("message", "과거 날짜는 추천할 수 없습니다.", "rooms", List.of(), "totalCount", 0);
            }
        } catch (DateTimeParseException e) {
            return Map.of("message", "날짜 형식이 올바르지 않습니다", "rooms", List.of(), "totalCount", 0);
        }

        // 2. 해당 날짜 기준 공실률 높은 상위 3개 강의실 조회
        List<JobReservationViewDto> recommendList = jobReserveService.getSearchDateInfo(targetDate);

        // 3. 응답 구성
        Map<String, Object> result = new HashMap<>();
        result.put("result", "success");
        result.put("recommendList", recommendList);
        // result.put("targetDate", targetDate);
        // result.put("rooms", recommendList);
        // result.put("totalCount", recommendList.size());
        return result;
    }    




    

    // //ai 세미나 추천
    // @GetMapping("recommendRoom")
    // public Map<String, Object> recommendSeminar(@RequestParam("keyword")String keyword) {
    //     String aiText = openAiUtilService.recommendSeminar(keyword);


    //     String[] lines = aiText.split("[,\n]");
    //     List<String> keywordList = Arrays.stream(lines)
    //         .map(line -> line.replaceAll("[0-9.]", "").trim()) // 숫자, 점 제거
    //         .filter(line -> !line.isEmpty())
    //         .collect(Collectors.toList());
    //     // DB에서 추천 키워드로 세미나 3개 뽑기
    //     List<InternshipSeminarDto> recommendList = seminarListStudentService.selectRecommendSeminarByKeywords(keywordList);
    //     System.out.println("추천 키워드 리스트: " + keywordList);
    //     Map<String, Object> result = new HashMap<>();
    //     result.put("seminars", recommendList);
    //     result.put("totalCount", recommendList.size());
    //     return result;
    // }
    
    
}
