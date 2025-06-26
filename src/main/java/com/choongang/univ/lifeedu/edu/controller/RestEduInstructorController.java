package com.choongang.univ.lifeedu.edu.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.lifeedu.edu.dto.LeAssignmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeAssignmentSubmissionDto;
import com.choongang.univ.lifeedu.edu.dto.LeAttendenceDto;
import com.choongang.univ.lifeedu.edu.dto.LeEnrollmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeExamDto;
import com.choongang.univ.lifeedu.edu.dto.LeGradeTableMetaDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureArticleDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationAnswerDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.service.LeEduInstructorServiceImpl;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("api/exRelation/lifeEduStudent/instructor")
public class RestEduInstructorController {

    @Autowired
    private LeEduInstructorServiceImpl leEduInstructorServiceImpl;

    @GetMapping("getAllLectureSectionList")
    public List<LeLectureSectionDto> getAllLectureSectionList (
        @RequestParam("lecturerId") int lecturerId
        ) {
        return leEduInstructorServiceImpl.getAllLectureSectionList(lecturerId);
    }
    
    @GetMapping("getAllLectureList")
    public List<LeLectureDto> getAllLectureList(
        @RequestParam("lecturerId") int lecturerId
        ) {
        return leEduInstructorServiceImpl.getAllLectureList(lecturerId);
    }

    @GetMapping("getStudentListBySectionId")
    public List<LeStudentDto> getStudentListBySectionId(
        @RequestParam("sectionId") int sectionId
        ) {
        return leEduInstructorServiceImpl.getStudentListBySectionId(sectionId);
    }

    @GetMapping("getStudentCountBySectionId")
    public int getStudentCountBySectionId(
        @RequestParam("sectionId") int sectionId
        ) {
        return leEduInstructorServiceImpl.getStudentCountBySectionId(sectionId);
    }

    @PostMapping("createAttendence")
    public void createAttendence(@RequestBody LeAttendenceDto leAttendenceDto) {
        leEduInstructorServiceImpl.createAttendence(leAttendenceDto);
        return;
    }

    @PostMapping("/createAttendence/bulk")
    public ResponseEntity<?> createAttendenceBulk(@RequestBody List<LeAttendenceDto> attendenceList) {
        try {
            for (LeAttendenceDto dto : attendenceList) {
                leEduInstructorServiceImpl.createAttendence(dto);
            }
            return ResponseEntity.ok("모든 출결 정보가 저장되었습니다.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("출결 저장 중 오류 발생: " + e.getMessage());
        }
    }

    @GetMapping("getEnrollmentBySectionIdAndStudentId")
    public LeEnrollmentDto getEnrollmentBySectionIdAndStudentId(
        @RequestParam("studentId") Integer studentId,
        @RequestParam("sectionId") Integer sectionId
    ) {
        return leEduInstructorServiceImpl.getEnrollmentBySectionIdAndStudentId(studentId, sectionId);
    }

    @GetMapping("findAttendence")
    public LeAttendenceDto findAttendence(
        @RequestParam("enrollmentId") Integer enrollmentId,
        @RequestParam("sessionNo") Integer sessionNo
    ) {
        LeAttendenceDto dto = new LeAttendenceDto();
        dto.setEnrollmentId(enrollmentId);
        dto.setSessionNo(sessionNo);
        return leEduInstructorServiceImpl.findAttendence(dto);
    }

    @PostMapping("registerExam")
    public void registerExam(@RequestBody LeExamDto leExamDto) {
        leEduInstructorServiceImpl.registerExam(leExamDto);
    }

    @PostMapping("registerQuestion")
    public void registerQuestion(@RequestBody LeQuestionDto leQuestionDto) {
        leEduInstructorServiceImpl.registerQuestion(leQuestionDto);
    }
    
    @GetMapping("getExamByLectureSectionId")
    public List<LeExamDto> getExamByLectureSectionId(@RequestParam("lectureSectionId") int lectureSectionId) {
        return leEduInstructorServiceImpl.getExamByLectureSectionId(lectureSectionId);
    }

    @GetMapping("getQuestionByExamId")
    public List<LeQuestionDto> getQuestionByExamId(@RequestParam("examId") int examId) {
        return leEduInstructorServiceImpl.getQuestionByExamId(examId);
    }

    @DeleteMapping("deleteExam")
    public void deleteExam(@RequestParam("examId") int examId) {
        leEduInstructorServiceImpl.deleteExam(examId);
    }

    @DeleteMapping("deleteQuestion")
    public void deleteQuestion(@RequestParam("questionId") int questionId) {
        leEduInstructorServiceImpl.deleteQuestion(questionId);;
    }

    @PutMapping("updateQuestion")
    public void updateQuestion(@RequestBody LeQuestionDto dto) {
        leEduInstructorServiceImpl.updateQuestion(dto);
    }

    @PostMapping("registerAssignment")
    public void registerAssignment(@RequestBody LeAssignmentDto leAssignmentDto) {
        leEduInstructorServiceImpl.registerAssignment(leAssignmentDto);
    }

    @PutMapping("updateAssignment")
    public void updateAssignment(@RequestBody LeAssignmentDto leAssignmentDto) {
        leEduInstructorServiceImpl.updateAssignment(leAssignmentDto);
    }

    @DeleteMapping("deleteAssignment")
    public void deleteAssignment(@RequestParam("assignmentId") int assignmentId) {
        leEduInstructorServiceImpl.deleteAssignment(assignmentId);
    }

    @GetMapping("getAssignmentById")
    public LeAssignmentDto getAssignmentById(@RequestParam("assignmentId") int assignmentId) {
        return leEduInstructorServiceImpl.getAssignmentById(assignmentId);
    }

    @GetMapping("getAssignmentsByLectureSectionId")
    public List<LeAssignmentDto> getAssignmentsByLectureSectionId(@RequestParam("lectureSectionId") int lectureSectionId) {
        return leEduInstructorServiceImpl.getAssignmentsByLectureSectionId(lectureSectionId);
    }

    @GetMapping("selectAssignmentSubmissionByStudentIdAndAssignmentId")
    public LeAssignmentSubmissionDto selectAssignmentSubmissionByStudentIdAndAssignmentId(@RequestParam("studentId") int studentId, @RequestParam("assignmentId") int assignmentId) {
        return leEduInstructorServiceImpl.selectAssignmentSubmissionByStudentIdAndAssignmentId(studentId, assignmentId);
    }

    @PutMapping("updateReceivedScore")
    public void updateReceivedScore(@RequestBody LeAssignmentSubmissionDto leAssignmentSubmissionDto) {
        leEduInstructorServiceImpl.updateReceivedScore(leAssignmentSubmissionDto);
    }

    @GetMapping("getScoreByStudentIdAndExamId")
    public Integer getScoreByStudentIdAndExamId(@RequestParam("studentId") int studentId, @RequestParam("examId") int examId) {
        return leEduInstructorServiceImpl.getScoreByStudentIdAndExamId(studentId, examId);
    }

    @GetMapping("getTotalScoreByExamId")
    public Integer getTotalScoreByExamId(@RequestParam("examId") int examId) {
        return leEduInstructorServiceImpl.getTotalScoreByExamId(examId);
    }

    @GetMapping("getGradeListByLectureSection")
    public LeGradeTableMetaDto getGradeListByLectureSection(@RequestParam("lectureSectionId") int lectureSectionId) {
        return leEduInstructorServiceImpl.getGradeListByLectureSection(lectureSectionId);
    }

    @PutMapping("updateIsPassed")
    public void updateIsPassed(@RequestParam("enrollmentId") int enrollmentId, @RequestParam("isPassed") boolean isPassed) {
        leEduInstructorServiceImpl.updateIsPassed(enrollmentId, isPassed);
    }

    @GetMapping("getLectureEvaluationByLectureId")
    public List<LeLectureEvaluationQuestionDto> getLectureEvaluationByLectureId(@RequestParam("lectureId") int lectureId) {
        return leEduInstructorServiceImpl.getLectureEvaluationByLectureId(lectureId);
    }

    @GetMapping("getLectureEvaluationAnswerByQuestionId")
    public List<LeLectureEvaluationAnswerDto> getLectureEvaluationAnswerByQuestionId(@RequestParam("lectureEvaluationQuestionId") int lectureEvaluationQuestionId) {
        return leEduInstructorServiceImpl.getLectureEvaluationAnswerByQuestionId(lectureEvaluationQuestionId);
    }

    @PostMapping("registerArticle")
    public ResponseEntity<Void> registerArticle(@RequestBody LeLectureArticleDto dto) {
        leEduInstructorServiceImpl.registerArticle(dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("updateArticle")
    public ResponseEntity<Void> updateArticle(@RequestBody LeLectureArticleDto dto) {
        leEduInstructorServiceImpl.updateArticle(dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("deleteArticle")
    public ResponseEntity<Void> deleteArticle(@RequestBody Map<String, Integer> body) {
        leEduInstructorServiceImpl.deleteArticle(body.get("id"));
        return ResponseEntity.ok().build();
    }

    @GetMapping("getArticleById")
    public ResponseEntity<LeLectureArticleDto> getArticleById(@RequestParam("id") int id) {
        return ResponseEntity.ok(leEduInstructorServiceImpl.getArticleById(id));
    }

    @GetMapping("getAllArticleList")
    public ResponseEntity<List<LeLectureArticleDto>> getAllArticleList(@RequestParam("lectureSectionId") int lectureSectionId) {
        return ResponseEntity.ok(leEduInstructorServiceImpl.getAllArticleList(lectureSectionId));
    }

    @GetMapping("scoreByGpt")
    public Map<String, Object> scoreByGpt(@RequestParam("assignmentId") int assignmentId, @RequestParam("assignmentSubmissionId") int assignmentSubmissionId) {
        return leEduInstructorServiceImpl.scoreByGpt(assignmentId, assignmentSubmissionId);
    }
}
