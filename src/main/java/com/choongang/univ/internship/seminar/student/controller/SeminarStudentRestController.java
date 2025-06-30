// package com.choongang.univ.internship.seminar.student.controller;

// import java.sql.Array;
// import java.util.Arrays;
// import java.util.Collections;
// import java.util.HashMap;
// import java.util.List;
// import java.util.Map;
// import java.util.stream.Collectors;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.ModelAttribute;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RestController;

// import com.choongang.univ.internship.seminar.dto.CommonParamsDto;
// import com.choongang.univ.internship.seminar.dto.InternshipCategoryDto;
// import com.choongang.univ.internship.seminar.dto.InternshipSeminarApplicationDto;
// import com.choongang.univ.internship.seminar.dto.InternshipSeminarDetailDto;
// import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
// import com.choongang.univ.internship.seminar.dto.InternshipSeminarReviewDto;
// import com.choongang.univ.internship.seminar.dto.Pagination;
// import com.choongang.univ.internship.seminar.exrelation.service.SeminarExRelationServiceImpl;
// // import com.choongang.univ.internship.seminar.student.service.OpenAiUtilService;
// import com.choongang.univ.internship.seminar.student.service.SeminarListStudentService;
// import com.choongang.univ.job.idea.dto.CategoryItemDto;
// import com.choongang.univ.portal.dto.StudentDto;

// import jakarta.servlet.http.HttpSession;

// @RestController
// @RequestMapping("/api/student")
// public class SeminarStudentRestController {
//     // @Autowired
//     // private OpenAiUtilService openAiUtilService;
//     @Autowired
//     private SeminarListStudentService seminarListStudentService;

//     @Autowired
//     private SeminarExRelationServiceImpl seminarExRelationServiceImpl;

//     @GetMapping("getSeminarList")
//     public Map<String,Object> getSeminarList(
//         @RequestParam(value = "page",defaultValue = "1")int page,
//         @RequestParam(value = "category",required = false)String category,
//         @RequestParam(value = "keyword",required = false)String keyword,
//         @RequestParam(value = "status", required = false) String status
//     ) {
//         if ("".equals(category)) category = null;
//         if ("".equals(keyword)) keyword = null;

//         int pageSize = 6;
//         int offset = (page - 1) * pageSize;
//         //세미나 리스트
//         List<Map<String, Object>> seminarList = seminarListStudentService.selectSeminarListWithFilter(offset, pageSize, category, keyword, status);
//         int totalCount = seminarListStudentService.countSeminarListWithFilter(category, keyword, status);
//         // 카테고리 리스트 
//         List<InternshipCategoryDto> categoryList = seminarExRelationServiceImpl.findCategory();
//         Map<String,Object> map = new HashMap<>();
//         map.put("totalCount",totalCount);
//         map.put("seminars", seminarList);
//         map.put("categoryList",categoryList);
//         map.put("currentPage",page);
//         map.put("totalPages",(int)Math.ceil((double)totalCount / pageSize));

//         return map;
//     }

//     @GetMapping("getDetailSeminar")
//     public Map<String, Object> getDetailSeminar(@RequestParam("id") int id, HttpSession session) {
//         Map<String, Object> map = new HashMap<>();

//         // 세미나 여부 확인
//         InternshipSeminarDetailDto detailSeminar = seminarListStudentService.findSeminarByid(id);
//         if (detailSeminar == null) {
//             map.put("result", "notFound");
//             return map;
//         }

//         // 데이터 담기
//         map.put("seminar", detailSeminar);
//         map.put("count", seminarListStudentService.getApplicationCountBySeminarId(id));
//         StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
//         // 역할 구분
//         if (session.getAttribute("studentLoginInfo") != null) {
//             map.put("userRole", "student");
//             map.put("studentId", studentDto.getId());
//             map.put("currentCount",seminarListStudentService.findCountSeminarCheck(studentDto.getId(), id));
//         } else if (session.getAttribute("exRelationLoginInfo") != null) {
//             map.put("userRole", "agency");
//         } else if (session.getAttribute("adminLoginInfo") != null) {
//             map.put("userRole", "admin");
//         } else {
//             map.put("userRole", "guest");
//         }

//         map.put("result", "success");
//         return map;
//     }

//     @PostMapping("addSeminarStudent")
//     public Map<String,Object> addSeminarStudent(@RequestBody InternshipSeminarApplicationDto dto, HttpSession session){
//         Map<String,Object> map = new HashMap<>();
//         StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
//         if(studentDto == null){
//             map.put("result","loginFail");
//             return map;
//         }
//         int studnetId = studentDto.getId();
//         map.put("student", studentDto);
//         dto.setStatus("신청완료");
//         dto.setStudentId(studnetId);
//         System.out.println("id" + dto.getSeminarId() + "," + "status" + dto.getStatus());
//         seminarListStudentService.addSeminarStudent(dto);
//         return map;
//     }
//     @GetMapping("studentCheck")
//     public Map<String,Object> studentCheck(HttpSession session){
//         Map<String,Object> map = new HashMap<>();
//         StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
//         if(studentDto == null){
//             map.put("result", "loginFail");
//             return map;
//         }
//         map.put("result","success");
//         return map;
//     }

//     @GetMapping("getSeminarStudentList")
//     public Map<String,Object> getSeminarStudentList(HttpSession session){
//         Map<String,Object> map = new HashMap<>();
//         StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
//         List<Map<String,Object>> seminarList = seminarListStudentService.findSeminarSutdentById(studentDto.getId());
//         List<Map<String,Object>> seminarHistory = seminarListStudentService.findSeminarHistory(studentDto.getId());
//         map.put("seminarHistory", seminarHistory);
//         map.put("seminarList", seminarList);
//         return map;
//     }
    
//     // @GetMapping("getSeminarHistoryList")
//     // public Map<String,Object> getSeminarHistoryList(HttpSession session){
//     //     Map<String,Object> map = new HashMap<>();
//     //     StudentDto studentDto = (StudentDto)session.getAttribute("studentLoginInfo");
//     //     if(studentDto == null){
//     //         map.put("result", "loginFail");
//     //         System.out.println(map);
//     //         return map;
//     //     }
//     //     List<Map<String,Object>> seminarHistoryList = seminarListStudentService.seminarHistoryStudent(studentDto.getId());
//     //     map.put("seminarHistoryList",seminarHistoryList);
//     //     return map;
//     // }

//     @PostMapping("addReviewStudent")
//     public Map<String,Object> addReivewStudent(HttpSession session, @RequestBody InternshipSeminarReviewDto dto){
//         Map<String,Object> map = new HashMap<>();
//         System.out.println(dto);
//         map.put("result","success");
//         dto.setStatus("작성완료");
//         seminarListStudentService.addReivewStudent(dto);
//         return map;
//     }
//     //ai 요약
//     @PostMapping("aiService")
//     public ResponseEntity<String> summarize(@RequestBody Map<String, String> body) {
//         String content = body.get("content");
//         String summary = openAiUtilService.summarizeSeminar(content); 
//         return ResponseEntity.ok(summary);
//     }

//     //ai 세미나 추천
//     @GetMapping("/recommendSeminar")
//     public Map<String, Object> recommendSeminar(@RequestParam("keyword")String keyword) {
//         String aiText = openAiUtilService.recommendSeminar(keyword);


//         String[] lines = aiText.split("[,\n]");
//         List<String> keywordList = Arrays.stream(lines)
//             .map(line -> line.replaceAll("[0-9.]", "").trim()) // 숫자, 점 제거
//             .filter(line -> !line.isEmpty())
//             .collect(Collectors.toList());
//         // DB에서 추천 키워드로 세미나 3개 뽑기
//         List<InternshipSeminarDto> recommendList = seminarListStudentService.selectRecommendSeminarByKeywords(keywordList);
//         System.out.println("추천 키워드 리스트: " + keywordList);
//         Map<String, Object> result = new HashMap<>();
//         result.put("seminars", recommendList);
//         result.put("totalCount", recommendList.size());
//         return result;
//     }
//     @GetMapping("/getSeminarHistoryList")
//     public Map<String, Object> getSeminarHistoryList(
//         @ModelAttribute CommonParamsDto params, HttpSession session
//     ) {
//         StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
//         if (studentDto == null) {
//             Map<String, Object> result = new HashMap<>();
//             result.put("result", "loginFail");
//             return result;
//         }
//         List<InternshipCategoryDto> categoryList = seminarExRelationServiceImpl.findCategory(); 
//         params.setStudentId(studentDto.getId());
//         if (params.getPage() <= 0) params.setPage(1);
//         if (params.getRecordPerPage() <= 0) params.setRecordPerPage(10);
//         if (params.getPageSize() <= 0) params.setPageSize(5);
//         int totalCount = seminarListStudentService.countSeminarHistoryStudent(params);
        
//         Pagination pagination = new Pagination(totalCount, params);
//         params.setLimitStart(pagination.getLimitStart());
//         System.out.println("pagesize : "+params.getPageSize());
//         System.out.println("limit : " + params.getLimitStart());
//         System.out.println("recordePer : " + params.getRecordPerPage());
//         System.out.println("totalRecordCount : " + pagination.getTotalRecordCount());
//         List<Map<String, Object>> list = seminarListStudentService.seminarHistoryStudent(params);

//         Map<String, Object> result = new HashMap<>();
//         result.put("categoryList",categoryList);
//         result.put("result", "success");
//         result.put("seminarHistoryList", list);
//         result.put("pagination", pagination);
//         return result;
//     }


// }
