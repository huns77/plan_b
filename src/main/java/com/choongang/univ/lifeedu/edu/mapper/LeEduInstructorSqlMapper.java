package com.choongang.univ.lifeedu.edu.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.lifeedu.edu.dto.LeAssignmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeAssignmentSubmissionDto;
import com.choongang.univ.lifeedu.edu.dto.LeAttendenceDto;
import com.choongang.univ.lifeedu.edu.dto.LeEnrollmentDto;
import com.choongang.univ.lifeedu.edu.dto.LeExamDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureArticleDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationAnswerDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;

@Mapper
public interface LeEduInstructorSqlMapper {

    public List<LeLectureSectionDto> getAllLectureSectionList(int lecturerId);
    public List<LeLectureDto> getAllLectureList(int lecturerId);
    public LeLecturerDto getLecturerByExRelationId(@Param("exRelationId") int exRelationId);

    public LeLectureDto getLectureById(int id);
    public LeLectureSectionDto getLectureSectionById(int sectionId);
    public List<LeLectureTimeDto> getLectureTimeListBySectionId(int sectionId);

    public List<LeStudentDto> getStudentListBySectionId(int sectionId);
    public int getStudentCountBySectionId(int sectionId);
    
    public void createAttendence(LeAttendenceDto leAttendenceDto);
    public LeAttendenceDto findAttendence(LeAttendenceDto leAttendenceDto);
    public List<LeAttendenceDto> findAllAttendenceById(int enrollmentId);
    public void updateAttendence(LeAttendenceDto leAttendenceDto);

    public LeEnrollmentDto getEnrollmentBySectionIdAndStudentId(@Param("sectionId") int sectionId, @Param("studentId") int studentId);

    public void registerExam(LeExamDto leExamDto);
    public void registerQuestion(LeQuestionDto leQuestionDto);

    public List<LeExamDto> getExamByLectureSectionId(int lectureSectionId);
    public List<LeQuestionDto> getQuestionByExamId(int examId);

    public void deleteExam(int examId);
    public void deleteQuestionsByExamId(int examId);
    public void deleteQuestion(int questionId);
    public void updateQuestion(LeQuestionDto leQuestionDto);

    public void registerAssignment(LeAssignmentDto leAssignmentDto);
    public void updateAssignment(LeAssignmentDto leAssignmentDto);
    public void deleteAssignment(int assignmentId);
    public LeAssignmentDto getAssignmentById(int assignmentId);
    public List<LeAssignmentDto> getAssignmentsByLectureSectionId(int lectureSectionId);

    public LeAssignmentSubmissionDto selectAssignmentSubmissionByStudentIdAndAssignmentId(@Param("studentId") int studentId, @Param("assignmentId") int assignmentId);
    public void updateReceivedScore(LeAssignmentSubmissionDto leAssignmentSubmissionDto);

    public Integer getScoreByStudentIdAndExamId(@Param("studentId") int studentId, @Param("examId") int examId);
    public Integer getTotalScoreByExamId(int examId);

    public LeLectureDto getLectureBySectionId(int sectionId);

    public void updateIsPassed(@Param("enrollmentId") int enrollmentId, @Param("isPassed") boolean isPassed);

    public List<LeLectureEvaluationQuestionDto> getLectureEvaluationByLectureId(int lectureId);
    public List<LeLectureEvaluationAnswerDto> getLectureEvaluationAnswerByQuestionId(int lectureEvaluationQuestionId);

    public void insertArticle(LeLectureArticleDto dto);
    public void updateArticle(LeLectureArticleDto dto);
    public void deleteArticle(int id);
    public LeLectureArticleDto getArticleById(int id);
    public List<LeLectureArticleDto> getAllArticleList(int lectureSectionId);

    public LeAssignmentSubmissionDto getAssignmentSubmissionById(int assignmentSubmissionId);
}
