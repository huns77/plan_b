package com.choongang.univ.lifeedu.edu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.lifeedu.edu.dto.LeAssignmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeAssignmentSubmissionDto;
import com.choongang.univ.lifeedu.edu.dto.LeAttendenceDto;
import com.choongang.univ.lifeedu.edu.dto.LeEnrollmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeExamDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.lifeedu.edu.mapper.LeEduInstructorSqlMapper;

@Service
public class LeEduInstructorServiceImpl {

    @Autowired
    private LeEduInstructorSqlMapper leEduInstructorSqlMapper;

    public List<LeLectureSectionDto> getAllLectureSectionList (int lecturerId) {
        return leEduInstructorSqlMapper.getAllLectureSectionList(lecturerId);
    }

    public List<LeLectureDto> getAllLectureList(int lecturerId) {
        return leEduInstructorSqlMapper.getAllLectureList(lecturerId);
    }

    public LeLecturerDto getLecturerByExRelationId(int exRelationId) {
        return leEduInstructorSqlMapper.getLecturerByExRelationId(exRelationId);
    }

    public LeLectureDto getLectureById(int id) {
        return leEduInstructorSqlMapper.getLectureById(id);
    }

    public LeLectureSectionDto getLectureSectionById(int sectionId) {
        return leEduInstructorSqlMapper.getLectureSectionById(sectionId);
    }
    public List<LeLectureTimeDto> getLectureTimeListBySectionId(int sectionId) {
        return leEduInstructorSqlMapper.getLectureTimeListBySectionId(sectionId);
    }

    public List<LeStudentDto> getStudentListBySectionId(int sectionId) {
        return leEduInstructorSqlMapper.getStudentListBySectionId(sectionId);
    }

    public int getStudentCountBySectionId(int sectionId) {
        return leEduInstructorSqlMapper.getStudentCountBySectionId(sectionId);
    }

    public void createAttendence(LeAttendenceDto leAttendenceDto) {
        LeAttendenceDto existing = leEduInstructorSqlMapper.findAttendence(leAttendenceDto);
        if (existing == null) {
            leEduInstructorSqlMapper.createAttendence(leAttendenceDto);
        } else {
            leEduInstructorSqlMapper.updateAttendence(leAttendenceDto);
        }
    }

    public LeAttendenceDto findAttendence(LeAttendenceDto leAttendenceDto) {
        return leEduInstructorSqlMapper.findAttendence(leAttendenceDto);
    }

    public LeEnrollmentDto getEnrollmentBySectionIdAndStudentId(int studentId, int sectionId) {
        return leEduInstructorSqlMapper.getEnrollmentBySectionIdAndStudentId(sectionId, studentId);
    }

    public void registerExam(LeExamDto leExamDto) {
        leEduInstructorSqlMapper.registerExam(leExamDto);
    }

    public void registerQuestion(LeQuestionDto leQuestionDto) {
        leEduInstructorSqlMapper.registerQuestion(leQuestionDto);
    }

    public List<LeExamDto> getExamByLectureSectionId(int lectureSectionId) {
        return leEduInstructorSqlMapper.getExamByLectureSectionId(lectureSectionId);
    }
    public List<LeQuestionDto> getQuestionByExamId(int examId) {
        return leEduInstructorSqlMapper.getQuestionByExamId(examId);
    }

    public void deleteExam(int examId) {
        leEduInstructorSqlMapper.deleteQuestionsByExamId(examId); // 문제 먼저 삭제
        leEduInstructorSqlMapper.deleteExam(examId);
    }

    public void deleteQuestion(int questionId) {
        leEduInstructorSqlMapper.deleteQuestion(questionId);
    }

    public void updateQuestion(LeQuestionDto dto) {
        leEduInstructorSqlMapper.updateQuestion(dto);
    }

    public void registerAssignment(LeAssignmentDto leAssignmentDto) {
        leEduInstructorSqlMapper.registerAssignment(leAssignmentDto);
    }

    public void updateAssignment(LeAssignmentDto leAssignmentDto) {
        leEduInstructorSqlMapper.updateAssignment(leAssignmentDto);
    }

    public void deleteAssignment(int assignmentId) {
        leEduInstructorSqlMapper.deleteAssignment(assignmentId);
    }

    public LeAssignmentDto getAssignmentById(int assignmentId) {
        return leEduInstructorSqlMapper.getAssignmentById(assignmentId);
    }

    public List<LeAssignmentDto> getAssignmentsByLectureSectionId(int lectureSectionId) {
        return leEduInstructorSqlMapper.getAssignmentsByLectureSectionId(lectureSectionId);
    }

    public LeAssignmentSubmissionDto selectAssignmentSubmissionByStudentIdAndAssignmentId(int studentId, int assignmentId) {
        return leEduInstructorSqlMapper.selectAssignmentSubmissionByStudentIdAndAssignmentId(studentId, assignmentId);
    }

    public void updateReceivedScore(LeAssignmentSubmissionDto leAssignmentSubmissionDto) {
        leEduInstructorSqlMapper.updateReceivedScore(leAssignmentSubmissionDto);
    }
}
