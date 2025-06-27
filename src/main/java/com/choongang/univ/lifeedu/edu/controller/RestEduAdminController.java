package com.choongang.univ.lifeedu.edu.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.service.LeEduAdminServiceImpl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("api/exRelation/lifeEduStudent/admin")
public class RestEduAdminController {

    @Autowired
    private LeEduAdminServiceImpl leEduAdminServiceImpl;

    @Autowired
    @Qualifier("fileRootPath")
    private String rootPath;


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
    
    @PostMapping(
        value = "registerLectureProcess",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<LeLectureDto> registerLectureProcess(
        @ModelAttribute LeLectureDto dto,
        @RequestPart(value = "syllabusFile", required = false) MultipartFile syllabusFile
    ) throws IOException {

        if (syllabusFile != null && !syllabusFile.isEmpty()) {

            String uploadRootPath = rootPath + "lifeedu/edu/";

            String originalFilename = syllabusFile.getOriginalFilename();
            
            // 확장자 유효성 검사
            if (originalFilename == null || !originalFilename.toLowerCase().endsWith(".pdf")) {
                return ResponseEntity.badRequest().build();
            }

            // 안전한 파일명 생성
            String uuid = UUID.randomUUID().toString();
            long timestamp = System.currentTimeMillis();
            String filename = uuid + "_" + timestamp + ".pdf";

            // 날짜별 경로 생성
            String todayPath = new SimpleDateFormat("yyyy/MM/dd/").format(new Date());
            Path uploadDirPath = Paths.get(uploadRootPath, todayPath);

            if (!Files.exists(uploadDirPath)) {
                Files.createDirectories(uploadDirPath);
            }

            // 최종 저장 경로
            Path filePath = uploadDirPath.resolve(filename);
            syllabusFile.transferTo(filePath.toFile());

            // 상대 경로 저장
            dto.setSyllabusAddress("/lifeedu/edu/" + todayPath + filename);
        }

        LeLectureDto savedLecture = leEduAdminServiceImpl.registerLecture(dto);
        return ResponseEntity.ok(savedLecture);
    }

    @PostMapping(
        value = "updateLecture",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<Void> updateLecture(
        @ModelAttribute LeLectureDto dto,
        @RequestPart(value = "syllabusFile", required = false) MultipartFile syllabusFile
    ) throws IOException {

        if (syllabusFile != null && !syllabusFile.isEmpty()) {

            String uploadRootPath = rootPath + "lifeedu/edu/";

            String originalFilename = syllabusFile.getOriginalFilename();
            
            // 확장자 유효성 검사
            if (originalFilename == null || !originalFilename.toLowerCase().endsWith(".pdf")) {
                return ResponseEntity.badRequest().build();
            }

            // 안전한 파일명 생성
            String uuid = UUID.randomUUID().toString();
            long timestamp = System.currentTimeMillis();
            String filename = uuid + "_" + timestamp + ".pdf";

            // 날짜별 경로 생성
            String todayPath = new SimpleDateFormat("yyyy/MM/dd/").format(new Date());
            Path uploadDirPath = Paths.get(uploadRootPath, todayPath);

            if (!Files.exists(uploadDirPath)) {
                Files.createDirectories(uploadDirPath);
            }

            // 최종 저장 경로
            Path filePath = uploadDirPath.resolve(filename);
            syllabusFile.transferTo(filePath.toFile());

            // 상대 경로 저장
            dto.setSyllabusAddress("/lifeedu/edu/" + todayPath + filename);
        }

        leEduAdminServiceImpl.updateLecture(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping("getAllLectureSectionListByLectureId")
    public List<LeLectureSectionDto> getAllLectureSectionListByLectureId(@RequestParam("lectureId") int lectureId) {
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
            @RequestParam("sectionId") int sectionId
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
    public ResponseEntity<LeStudentDto> getStudentById(@RequestParam("id") int id) {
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
    public ResponseEntity<LeLecturerDto> getLecturerById(@RequestParam("id") int id) {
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
    public void deleteLectureEvaluationQuestion(@RequestParam("id") int id) {
        leEduAdminServiceImpl.deleteLectureEvaluationQuestion(id);
    }

    @GetMapping("getLectureEvaluationQuestionById")
    public LeLectureEvaluationQuestionDto getLectureEvaluationQuestionById(@RequestParam("id") int id) {
        return leEduAdminServiceImpl.getLectureEvaluationQuestionById(id);
    }

    @GetMapping("getLectureEvaluationQuestionList")
    public List<LeLectureEvaluationQuestionDto> getLectureEvaluationQuestionList(@RequestParam("lectureId") int lectureId) {
        return leEduAdminServiceImpl.getLectureEvaluationQuestionList(lectureId);
    }

    @GetMapping("getLectureById")
    public LeLectureDto getLectureById(@RequestParam("id") int id) {
        return leEduAdminServiceImpl.getLectureById(id);
    }

    @DeleteMapping("deleteLecture")
    public void deleteLecture(@RequestParam("id") int id) {
        leEduAdminServiceImpl.deleteLecture(id);
    }

    @GetMapping("getLectureSectionById")
    public LeLectureSectionDto getLectureSectionById(@RequestParam("id") int id) {
        return leEduAdminServiceImpl.getLectureSectionById(id);
    }

    @PutMapping("updateLectureSection")
    public void updateLectureSection(@RequestBody LeLectureSectionDto leLectureSectionDto) {
        leEduAdminServiceImpl.updateLectureSection(leLectureSectionDto);
    }

    @DeleteMapping("deleteLectureSection")
    public void deleteLectureSection(@RequestParam("id") int id) {
        leEduAdminServiceImpl.deleteLectureSection(id);
    }

    @GetMapping("getLectureTimeById")
    public LeLectureTimeDto getLectureTimeById(@RequestParam("id") int id) {
        return leEduAdminServiceImpl.getLectureTimeById(id);
    }

    @PutMapping("updateLectureTime")
    public void updateLectureTime(@RequestBody LeLectureTimeDto leLectureTimeDto) {
        leEduAdminServiceImpl.updateLectureTime(leLectureTimeDto);
    }

    @DeleteMapping("deleteLectureTime")
    public void deleteLectureTime(@RequestParam("id") int id) {
        leEduAdminServiceImpl.deleteLectureTime(id);
    }

    @GetMapping("getUnpaidPayment")
    public List<Map<String, Object>> getUnpaidPayment() {
        return leEduAdminServiceImpl.getUnpaidPayment();
    }

    @GetMapping("getUnpaidDetailsByStudentId")
    public List<Map<String, Object>> getUnpaidDetailsByStudentId(@RequestParam("studentId") int studentId) {
        return leEduAdminServiceImpl.getUnpaidDetailsByStudentId(studentId);
    }

    @PutMapping("updatePayment")
    public void updatePayment(@RequestParam("paymentId") int paymentId) {
        leEduAdminServiceImpl.updatePayment(paymentId);
    }

    @GetMapping("getRefundList")
    public List<Map<String, Object>> getRefundList() {
        return leEduAdminServiceImpl.getRefundList();
    }

    @PutMapping("updateRefund")
    public void updateRefund(@RequestParam("refundId") int refundId) {
        leEduAdminServiceImpl.updateRefund(refundId);
    }

    @GetMapping("viewFile")
    public ResponseEntity<Resource> viewFile(@RequestParam("path") String path) throws IOException {

        if (path.startsWith("/")) {
            path = path.substring(1);  // 맨 앞 슬래시 제거
        }

        Path root = Paths.get(rootPath);
        Path filePath = root.resolve(path).normalize();

        if (!Files.exists(filePath)) {
            return ResponseEntity.notFound().build();
        }

        Resource resource = new UrlResource(filePath.toUri());
        String contentType = Files.probeContentType(filePath);
        if (contentType == null) {
            contentType = "application/octet-stream";
        }

        return ResponseEntity.ok()
            .contentType(MediaType.parseMediaType(contentType))
            .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filePath.getFileName().toString() + "\"")
            .body(resource);
    }
}
