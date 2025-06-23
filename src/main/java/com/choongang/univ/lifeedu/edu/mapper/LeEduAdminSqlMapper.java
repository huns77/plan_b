package com.choongang.univ.lifeedu.edu.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.lifeedu.edu.dto.LeExRelationDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureEvaluationQuestionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureSectionDto;
import com.choongang.univ.lifeedu.edu.dto.LeLectureTimeDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;

@Mapper
public interface LeEduAdminSqlMapper {
    public List<LeStudentDto> getAllStudentList();
    public List<LeLecturerDto> getAllLecturerList();
    public void registerStudent(LeStudentDto leStudentDto);
    public void registerExRelation(LeExRelationDto leExRelationDto);
    public void setExRelationAccountName(@Param("id") int id, @Param("accountName") String accountName);
    public void registerLecturer(LeLecturerDto leLecturerDto);

    public List<LeLectureDto> getAllLectureList();
    public void registerLecture(LeLectureDto leLectureDto);

    public List<LeLectureSectionDto> getAllLectureSectionListByLectureId(int lectureId);
    public void registerLectureSection(LeLectureSectionDto leLectureSectionDto);

    public List<LeLectureTimeDto> getLectureTimeListBySectionId(int sectionId);
    public void registerLectureTime(LeLectureTimeDto leLectureTimeDto);

    public void updateStudent(LeStudentDto leStudentDto);
    public void deleteStudent(int id);
    public LeStudentDto getStudentById(int id);

    public void updateLecturer(LeLecturerDto leLecturerDto);
    public void deleteLecturer(int id);
    public LeLecturerDto getLecturerById(int id);

    public void deleteExRelation(int exRelationId);

    public void registerLectureEvaluationQuestion(LeLectureEvaluationQuestionDto leLectureEvaluationQuestionDto);
    public void updateLectureEvaluationQuestion(LeLectureEvaluationQuestionDto leLectureEvaluationQuestionDto);
    public void deleteLectureEvaluationQuestion(int id);
    public LeLectureEvaluationQuestionDto getLectureEvaluationQuestionById(int id);
    public List<LeLectureEvaluationQuestionDto> getLectureEvaluationQuestionList(int lectureId);

    public void deleteLectureEvaluationAnswer(int id);

    public LeLectureDto getLectureById(int id);
    public void updateLecture(LeLectureDto leLectureDto);
    public void deleteLecture(int id);
    
    public LeLectureSectionDto getLectureSectionById(int id);
    public void updateLectureSection(LeLectureSectionDto leLectureSectionDto);
    public void deleteLectureSection(int id);
    
    public LeLectureTimeDto getLectureTimeById(int id);
    public void updateLectureTime(LeLectureTimeDto leLectureTimeDto);
    public void deleteLectureTime(int id);
    
    public List<Map<String, Object>> getUnpaidPayment();
    public List<Map<String, Object>> getUnpaidDetailsByStudentId(int studentId);
    public void updatePayment(int paymentId);

    public List<Map<String, Object>> getRefundList();
    public void updateRefund(int refundId);

}
