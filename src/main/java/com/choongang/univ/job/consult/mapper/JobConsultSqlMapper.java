package com.choongang.univ.job.consult.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.job.consult.dto.CounselHistoryDto;
import com.choongang.univ.job.consult.dto.CounselProcessDto;
import com.choongang.univ.job.consult.dto.CounselRequestSaveDto;
import com.choongang.univ.job.consult.dto.CounselTypeDto;
import com.choongang.univ.job.consult.dto.JobCounselorDto;
import com.choongang.univ.job.consult.dto.StudentFeedbackDto;

@Mapper
public interface JobConsultSqlMapper {
    public void interestConsultSqlMapper(CounselRequestSaveDto counselRequestSaveDto);
    public List<CounselRequestSaveDto> findByStudentId(int studentId); //아이디 찾기용..
    public CounselProcessDto findProcessByRequestId(int requestId);
    public JobCounselorDto findCounselorById(int jobCounselorId);
    public CounselTypeDto findTypeById(int counselTypeId);
    public List<Map<String, Object>> selectStudentConsultList(int studentId);
    //학생피드백
    public void studentFeedbackSubmit(StudentFeedbackDto studentFeedbackDto);

    //피드백중복
    public int countFeedbackByRequestId(int requestId);

    //상담신청내역 카테고리별조회
    public List<Map<String, Object>> findReservationsByStudentIdAndType(@Param("studentId") int studentId,
                                                                        @Param("counselTypeId") int counselTypeId);

    //시간 완료
    public void updateCounselStateToComplete(@Param("id") int id);

    //메인홈 상담사 띠ㅡ우기..
    public List<JobCounselorDto> selectAllCounselors();

    public JobCounselorDto selectCounselorId(int id);

    public void saveRequest(CounselRequestSaveDto dto);

    public List<CounselHistoryDto> selectRecentCounsels(int studentId);

    public List<CounselHistoryDto> selectCompleteCounsels(int studentId);
}
