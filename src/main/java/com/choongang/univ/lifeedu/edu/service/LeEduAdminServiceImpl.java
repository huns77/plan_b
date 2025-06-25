package com.choongang.univ.lifeedu.edu.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.mapper.LeEduAdminSqlMapper;
import com.choongang.univ.portal.dto.ExRelationDto;

@Service
public class LeEduAdminServiceImpl {

    @Autowired
    private LeEduAdminSqlMapper leEduAdminSqlMapper;

    public List<LeStudentDto> getAllStudentList() {
        return leEduAdminSqlMapper.getAllStudentList();
    }

    public String registerStudent(LeStudentDto leStudentDto) {

        ExRelationDto exRelationDto = new ExRelationDto();
        
        exRelationDto.setAccountName("temp");
        exRelationDto.setPassword("12312311");
        exRelationDto.setCenter("lifeEduStudent");

        leEduAdminSqlMapper.registerExRelation(exRelationDto);

        int relationId = exRelationDto.getId();

        leStudentDto.setRelationId(relationId);
        leEduAdminSqlMapper.registerStudent(leStudentDto);

        int studentId = leStudentDto.getId();
        int year = LocalDate.now().getYear();
        String formattedStudentId = String.format("%03d", studentId);
        String newAccountName = "E" + year + "05" + formattedStudentId;

        leEduAdminSqlMapper.setExRelationAccountName(relationId, newAccountName);

        return newAccountName;
    }

    public List<LeLecturerDto> getAllLecturerList() {
        return leEduAdminSqlMapper.getAllLecturerList();
    }

    public String registerLecturer(LeLecturerDto leLecturerDto) {

        ExRelationDto exRelationDto = new ExRelationDto();
        exRelationDto.setAccountName("temp");
        exRelationDto.setPassword("12312311");
        exRelationDto.setCenter("lifeEduInstructor");
        
        leEduAdminSqlMapper.registerExRelation(exRelationDto);

        int relationId = exRelationDto.getId();
        
        leLecturerDto.setRelationId(relationId);
        leEduAdminSqlMapper.registerLecturer(leLecturerDto);
        
        int lecturerId = leLecturerDto.getId();
        int year = LocalDate.now().getYear();
        String formattedRelationId = String.format("%03d", lecturerId);
        String newAccountName = "E" + year + "06" + formattedRelationId;

        leEduAdminSqlMapper.setExRelationAccountName(relationId, newAccountName);

        return newAccountName;
    }

    public List<LeLectureDto> getAllLectureList() {
        return leEduAdminSqlMapper.getAllLectureList();
    }

    public LeLectureDto registerLecture(LeLectureDto leLectureDto) {
        leEduAdminSqlMapper.registerLecture(leLectureDto);
        return leLectureDto;
    }

    public List<LeLectureSectionDto> getAllLectureSectionListByLectureId(int lectureId) {
        return leEduAdminSqlMapper.getAllLectureSectionListByLectureId(lectureId);
    }

    public LeLectureSectionDto registerLectureSection(LeLectureSectionDto leLectureSectionDto) {
        leEduAdminSqlMapper.registerLectureSection(leLectureSectionDto);
        return leLectureSectionDto;
    }

    public List<LeLectureTimeDto> getLectureTimeListBySectionId(int sectionId) {
        return leEduAdminSqlMapper.getLectureTimeListBySectionId(sectionId);
    }

    public void registerLectureTime(LeLectureTimeDto leLectureTimeDto) {
        leEduAdminSqlMapper.registerLectureTime(leLectureTimeDto);
        return;
    }

    public void updateStudent(LeStudentDto leStudentDto) {
        leEduAdminSqlMapper.updateStudent(leStudentDto);
    }

    public void deleteStudent(int id) {
        int exRelationId = leEduAdminSqlMapper.getStudentById(id).getRelationId();
        
        leEduAdminSqlMapper.deleteStudent(id);
        leEduAdminSqlMapper.deleteExRelation(exRelationId);
    }

    public LeStudentDto getStudentById(int id) {
        return leEduAdminSqlMapper.getStudentById(id);
    }

    public void updateLecturer(LeLecturerDto leLecturerDto) {
        leEduAdminSqlMapper.updateLecturer(leLecturerDto);
    }

    public void deleteLecturer(int id) {
        int exRelationId = leEduAdminSqlMapper.getLecturerById(id).getRelationId();
        
        leEduAdminSqlMapper.deleteLecturer(id);
        leEduAdminSqlMapper.deleteExRelation(exRelationId);
    }

    public LeLecturerDto getLecturerById(int id) {
        return leEduAdminSqlMapper.getLecturerById(id);
    }

    public void registerLectureEvaluationQuestion(LeLectureEvaluationQuestionDto leLectureEvaluationQuestionDto) {
        leEduAdminSqlMapper.registerLectureEvaluationQuestion(leLectureEvaluationQuestionDto);
    }

    public void updateLectureEvaluationQuestion(LeLectureEvaluationQuestionDto leLectureEvaluationQuestionDto) {
        leEduAdminSqlMapper.updateLectureEvaluationQuestion(leLectureEvaluationQuestionDto);
    }

    public void deleteLectureEvaluationQuestion(int id) {
        leEduAdminSqlMapper.deleteLectureEvaluationAnswer(id);
        leEduAdminSqlMapper.deleteLectureEvaluationQuestion(id);
    }

    public LeLectureEvaluationQuestionDto getLectureEvaluationQuestionById(int id) {
        return leEduAdminSqlMapper.getLectureEvaluationQuestionById(id);
    }

    public List<LeLectureEvaluationQuestionDto> getLectureEvaluationQuestionList(int lectureId) {
        return leEduAdminSqlMapper.getLectureEvaluationQuestionList(lectureId);
    }

    public LeLectureDto getLectureById(int id) {
        return leEduAdminSqlMapper.getLectureById(id);
    }

    public void updateLecture(LeLectureDto leLectureDto) {
        leEduAdminSqlMapper.updateLecture(leLectureDto);
    }

    public void deleteLecture(int id) {
        leEduAdminSqlMapper.deleteLecture(id);
    }

    public LeLectureSectionDto getLectureSectionById(int id) {
        return leEduAdminSqlMapper.getLectureSectionById(id);
    }

    public void updateLectureSection(LeLectureSectionDto leLectureSectionDto) {
        leEduAdminSqlMapper.updateLectureSection(leLectureSectionDto);
    }

    public void deleteLectureSection(int id) {
        leEduAdminSqlMapper.deleteLectureSection(id);
    }

    public LeLectureTimeDto getLectureTimeById(int id) {
        return leEduAdminSqlMapper.getLectureTimeById(id);
    }

    public void updateLectureTime(LeLectureTimeDto leLectureTimeDto) {
        leEduAdminSqlMapper.updateLectureTime(leLectureTimeDto);
    }

    public void deleteLectureTime(int id) {
        leEduAdminSqlMapper.deleteLectureTime(id);
    }

    public List<Map<String, Object>> getUnpaidPayment() {
        return leEduAdminSqlMapper.getUnpaidPayment();
    }

    public List<Map<String, Object>> getUnpaidDetailsByStudentId(int studentId) {
        return leEduAdminSqlMapper.getUnpaidDetailsByStudentId(studentId);
    }

    public void updatePayment(int paymentId) {
        leEduAdminSqlMapper.updatePayment(paymentId);
    }

    public List<Map<String, Object>> getRefundList() {
        return leEduAdminSqlMapper.getRefundList();
    }

    public void updateRefund(int refundId) {
        leEduAdminSqlMapper.updateRefund(refundId);
    }
}
