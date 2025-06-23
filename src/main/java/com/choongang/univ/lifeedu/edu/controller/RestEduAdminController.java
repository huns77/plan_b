package com.choongang.univ.lifeedu.edu.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.service.LeEduAdminServiceImpl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("api/exRelation/lifeEduStudent/admin")
public class RestEduAdminController {

    @Autowired
    private LeEduAdminServiceImpl leEduAdminServiceImpl;


    @GetMapping("getAllStudentList")
    public List<LeStudentDto> getAllStudentList() {
        return leEduAdminServiceImpl.getAllStudentList();
    }

    @GetMapping("getAllLecturerList")
    public List<LeLecturerDto> getAllLecturerList() {
        return leEduAdminServiceImpl.getAllLecturerList();
    }

    @GetMapping("getAllLectureList")
    public List<LeLectureDto> getAllLectureList() {
        return leEduAdminServiceImpl.getAllLectureList();
    }
    
    @PostMapping("registerStudentProcess")
    public ResponseEntity<String> registerStudentProcess(@RequestBody LeStudentDto student) {
        String studentAccountName = leEduAdminServiceImpl.registerStudent(student);
        return ResponseEntity.ok(studentAccountName);
    }
    
    @PostMapping("registerLecturerProcess")
    public ResponseEntity<String> registerLecturerProcess(@RequestBody LeLecturerDto leLecturerDto) {
        String lecturerAccountName = leEduAdminServiceImpl.registerLecturer(leLecturerDto);
        return ResponseEntity.ok(lecturerAccountName);
    }
    
    @PostMapping("registerLectureProcess")
    public ResponseEntity<LeLectureDto> registerLectureProcess(@RequestBody LeLectureDto leLectureDto) {
        LeLectureDto savedLecture = leEduAdminServiceImpl.registerLecture(leLectureDto);
        return ResponseEntity.ok(savedLecture);
    }

    @GetMapping("getAllLectureSectionListByLectureId")
    public List<LeLectureSectionDto> getAllLectureSectionListByLectureId(int lectureId) {
        return leEduAdminServiceImpl.getAllLectureSectionListByLectureId(lectureId);
    }

    @PostMapping("registerLectureSectionProcess")
    public ResponseEntity<LeLectureSectionDto> registerLectureSectionProcess(
            @RequestBody LeLectureSectionDto leLectureSectionDto
        ) {
        LeLectureSectionDto savedSection = leEduAdminServiceImpl.registerLectureSection(leLectureSectionDto);
        return ResponseEntity.ok(savedSection);
    }

    @GetMapping("getLectureTimeListBySectionId")
    public List<LeLectureTimeDto> getLeLectureTimeListBySectionId(
            @RequestParam int sectionId
        ) {
        return leEduAdminServiceImpl.getLectureTimeListBySectionId(sectionId);
    }

    @PostMapping("registerLectureTimeProcess")
    public void registerLectureTimeProcess(
            @RequestBody LeLectureTimeDto lectureTimeDto
        ) {
        leEduAdminServiceImpl.registerLectureTime(lectureTimeDto);
        return;
    }

    @PostMapping("updateStudentProcess")
    public ResponseEntity<Void> updateStudent(@RequestBody LeStudentDto dto) {
        leEduAdminServiceImpl.updateStudent(dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("deleteStudent")
    public ResponseEntity<Void> deleteStudent(@RequestBody Map<String, Integer> body) {
        leEduAdminServiceImpl.deleteStudent(body.get("id"));
        return ResponseEntity.ok().build();
    }

    @GetMapping("getStudentById")
    public ResponseEntity<LeStudentDto> getStudentById(@RequestParam int id) {
        LeStudentDto student = leEduAdminServiceImpl.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    @PostMapping("updateLecturerProcess")
    public ResponseEntity<Void> updateLecturer(@RequestBody LeLecturerDto dto) {
        leEduAdminServiceImpl.updateLecturer(dto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("deleteLecturer")
    public ResponseEntity<Void> deleteLecturer(@RequestBody Map<String, Integer> body) {
        leEduAdminServiceImpl.deleteLecturer(body.get("id"));
        return ResponseEntity.ok().build();
    }

    @GetMapping("getLecturerById")
    public ResponseEntity<LeLecturerDto> getLecturerById(@RequestParam int id) {
        LeLecturerDto lecturer = leEduAdminServiceImpl.getLecturerById(id);
        return ResponseEntity.ok(lecturer);
    }

    @PostMapping("registerLectureEvaluationQuestion")
    public void registerLectureEvaluationQuestion(@RequestBody LeLectureEvaluationQuestionDto leLectureEvaluationQuestionDto) {
        leEduAdminServiceImpl.registerLectureEvaluationQuestion(leLectureEvaluationQuestionDto);
    }

    @PutMapping("updateLectureEvaluationQuestion")
    public void updateLectureEvaluationQuestion(@RequestBody LeLectureEvaluationQuestionDto leLectureEvaluationQuestionDto) {
        leEduAdminServiceImpl.updateLectureEvaluationQuestion(leLectureEvaluationQuestionDto);
    }

    @DeleteMapping("deleteLectureEvaluationQuestion")
    public void deleteLectureEvaluationQuestion(@RequestParam int id) {
        leEduAdminServiceImpl.deleteLectureEvaluationQuestion(id);
    }

    @GetMapping("getLectureEvaluationQuestionById")
    public LeLectureEvaluationQuestionDto getLectureEvaluationQuestionById(@RequestParam int id) {
        return leEduAdminServiceImpl.getLectureEvaluationQuestionById(id);
    }

    @GetMapping("getLectureEvaluationQuestionList")
    public List<LeLectureEvaluationQuestionDto> getLectureEvaluationQuestionList(@RequestParam int lectureId) {
        return leEduAdminServiceImpl.getLectureEvaluationQuestionList(lectureId);
    }

    @GetMapping("getLectureById")
    public LeLectureDto getLectureById(@RequestParam int id) {
        return leEduAdminServiceImpl.getLectureById(id);
    }

    @PutMapping("updateLecture")
    public void updateLecture(@RequestBody LeLectureDto leLectureDto) {
        leEduAdminServiceImpl.updateLecture(leLectureDto);
    }

    @DeleteMapping("deleteLecture")
    public void deleteLecture(@RequestParam int id) {
        leEduAdminServiceImpl.deleteLecture(id);
    }

    @GetMapping("getLectureSectionById")
    public LeLectureSectionDto getLectureSectionById(@RequestParam int id) {
        return leEduAdminServiceImpl.getLectureSectionById(id);
    }

    @PutMapping("updateLectureSection")
    public void updateLectureSection(@RequestBody LeLectureSectionDto leLectureSectionDto) {
        leEduAdminServiceImpl.updateLectureSection(leLectureSectionDto);
    }

    @DeleteMapping("deleteLectureSection")
    public void deleteLectureSection(@RequestParam int id) {
        leEduAdminServiceImpl.deleteLectureSection(id);
    }

    @GetMapping("getLectureTimeById")
    public LeLectureTimeDto getLectureTimeById(@RequestParam int id) {
        return leEduAdminServiceImpl.getLectureTimeById(id);
    }

    @PutMapping("updateLectureTime")
    public void updateLectureTime(@RequestBody LeLectureTimeDto leLectureTimeDto) {
        leEduAdminServiceImpl.updateLectureTime(leLectureTimeDto);
    }

    @DeleteMapping("deleteLectureTime")
    public void deleteLectureTime(@RequestParam int id) {
        leEduAdminServiceImpl.deleteLectureTime(id);
    }

    @GetMapping("getUnpaidPayment")
    public List<Map<String, Object>> getUnpaidPayment() {
        return leEduAdminServiceImpl.getUnpaidPayment();
    }

    @GetMapping("getUnpaidDetailsByStudentId")
    public List<Map<String, Object>> getUnpaidDetailsByStudentId(int studentId) {
        return leEduAdminServiceImpl.getUnpaidDetailsByStudentId(studentId);
    }

    @PutMapping("updatePayment")
    public void updatePayment(@RequestParam int paymentId) {
        leEduAdminServiceImpl.updatePayment(paymentId);
    }

    @GetMapping("getRefundList")
    public List<Map<String, Object>> getRefundList() {
        return leEduAdminServiceImpl.getRefundList();
    }

    @PutMapping("updateRefund")
    public void updateRefund(int refundId) {
        leEduAdminServiceImpl.updateRefund(refundId);
    }
}
