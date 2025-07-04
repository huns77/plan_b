package com.choongang.univ.barrierfree.consult.mapper;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.barrierfree.consult.dto.CounselorDto;
import com.choongang.univ.barrierfree.consult.dto.CounselorTypeDto;
import com.choongang.univ.barrierfree.consult.dto.EducationDto;
import com.choongang.univ.barrierfree.consult.dto.ExperienceDto;
import com.choongang.univ.barrierfree.consult.dto.RealScheduleDto;
import com.choongang.univ.barrierfree.consult.dto.RepeatScheduleDto;
import com.choongang.univ.barrierfree.consult.dto.ReservationDto;
import com.choongang.univ.barrierfree.consult.dto.ReviewDto;

@Mapper
public interface consultSqlMapper {
    // 상담사 관련
    public void createCounselor(CounselorDto counselorDto);

    public void createdCounselorEdu(EducationDto educationDto);

    public void createCounselorExp(ExperienceDto experienceDto);

    public List<CounselorDto> findAllCounselor();

    // 취미관련
    public List<CounselorTypeDto> selectType();

    public CounselorTypeDto findTypeById(int id);

    // 상담사선택
    public List<CounselorDto> selectName(); //상담사 셀렉티드에 보여주기

    public CounselorDto choseCounselor(int id); //상담사 id값 가져오기

    // public ExperienceDto findCounselorExperience(int id);
    public List<ExperienceDto> findCounselorExperience(int id);

    public EducationDto findCounselorEdu(int id);

    public void updateCounselor(CounselorDto counselorDto);

    // 시간 등록
    public void createSingle(RealScheduleDto RealScheduleDto);
    public void createRepeat(RepeatScheduleDto repeatScheduleDto);
    // 단일 일정 중복 확인
    public int isScheduleDuplicated(@Param("counselorId") int counselorId,
                            @Param("date") LocalDate date,
                            @Param("startTime") LocalTime startTime);

    //상담사 일정 보여주기 학생 & 관리자
    public List<RealScheduleDto> findScheduleById(int counselorId);
    public List<RealScheduleDto> findAllSchedules();
    public List<RealScheduleDto> findScheduleAndDateById(@Param("counselorId") int counselorId, @Param("date") LocalDate date);
    public List<Integer> findReservedScheduleIds(
        @Param("counselorId")int counselorId, @Param("date")LocalDate date);


    //일정 삭제 및 여부
    public int deleteSchedule(int scheduleId);
    public int isScheduleReserved(int scheduleId);
    public int updateRealSchedule(RealScheduleDto dto);

    //예약 등록
    public void reservationRegisterById(ReservationDto reservationDto);
    //예약 리스트 학생
    public List<Map<String, Object>> reservationListById(int registerDisabilityStudentId);
    //관리자
    public List<Map<String, Object>> findReservationByCounselor(@Param("counselorId") int counselorId);
    public List<Map<String, Object>> findReservationAll();
    public List<Map<String, Object>> getReservationStatusList();
    public int updateReservationStatus(@Param("reservationId") int reservationId, @Param("reservationStatus") String reservationStatus); // ✅ 이렇게!

    //예약 취소
    public  int cancelReservation(@Param("reservationId") int reservationId);


    //리뷰관련
    public void createReivew(ReviewDto reviewDto);
    public List<Map<String, Object>> findAllReviews();
    public boolean existsByReservationId(int reservationId);

    public List<Map<String, Object>> findReviewsByCounselor(@Param("counselorId") int counselorId);
    //리뷰삭제
    public int deleteReview(@Param("id")int id);


    //대시보드
    public List<Map<String, Object>> countDisabilityByCounselor(@Param("counselorId") int counselorId);
    public List<Map<String, Object>> countMonthlyCounselingByCounselor(@Param("counselorId") int counselorId);
    public List<Map<String,Object>> reviewAvgById();

    public int countTotalConsulting();
    public int countNoShowConsulting();
    public int countReviews();
    public int countCansleConsulting();
    public int countSucessConsulting();
}   
