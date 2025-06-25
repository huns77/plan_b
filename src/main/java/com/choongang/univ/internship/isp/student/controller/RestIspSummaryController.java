// package com.choongang.univ.internship.isp.student.controller;

// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.choongang.univ.internship.isp.student.service.OpenAiService;

// import lombok.RequiredArgsConstructor;

// @RestController
// @RequiredArgsConstructor
// @RequestMapping("/api/internship/isp/student")
// public class RestIspSummaryController {

//     private final OpenAiService openAiService;

//     @PostMapping("summarize")
//     public ResponseEntity<String> summarize(@RequestBody String content){
//         String summary = openAiService.summarizeInternship(content);
//         return ResponseEntity.ok(summary);
//     }

// }
