package com.choongang.univ.barrierfree.consult.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.choongang.univ.barrierfree.consult.dto.CounselorDto;
import com.choongang.univ.barrierfree.consult.dto.CounselorTypeDto;
import com.choongang.univ.barrierfree.consult.dto.EducationDto;
import com.choongang.univ.barrierfree.consult.dto.ExperienceDto;
import com.choongang.univ.barrierfree.consult.dto.RealScheduleDto;
import com.choongang.univ.barrierfree.consult.dto.RepeatScheduleDto;
import com.choongang.univ.barrierfree.consult.mapper.consultSqlMapper;

import net.coobird.thumbnailator.Thumbnails;

@Service
public class consultServiceImpl {

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    @Autowired
    private consultSqlMapper consultSqlMapper;

    // 상담사 등록
    // public void registerCounselor(
    // CounselorDto counselorDto,
    // EducationDto educationDto,
    // ExperienceDto experienceDto) {
    // consultSqlMapper.createCounselor(counselorDto);
    // // System.out.println(counselorDto.getId());
    // educationDto.setCounselorId(counselorDto.getId());
    // experienceDto.setCounselorId(counselorDto.getId());

    // consultSqlMapper.createdCounselorEdu(educationDto);
    // consultSqlMapper.createCounselorExp(experienceDto);
    // }

    public void registerCounselor(
            CounselorDto counselorDto,
            EducationDto educationDto,
            List<ExperienceDto> experienceList) {

        consultSqlMapper.createCounselor(counselorDto);
        educationDto.setCounselorId(counselorDto.getId());
        consultSqlMapper.createdCounselorEdu(educationDto);

        for (ExperienceDto experienceDto : experienceList) {
            experienceDto.setCounselorId(counselorDto.getId());
            consultSqlMapper.createCounselorExp(experienceDto);
        }
    }

    // 상담사 전문분야관련
    public List<CounselorTypeDto> getTypeList() {
        return consultSqlMapper.selectType();
    }

    // 이미지
    public CounselorDto saveImage(byte[] buffer, String originalFilename) {
        // Thumbnailator

        String fileDirPathString = fileRootPath;

        // 파일명 충돌 회피(만약 다른컴퓨터에서 똑같은 파일을 저장할시에 덮여쓰기 이런거 방지?!) : 랜덤 + 시간 조함
        String uuid = UUID.randomUUID().toString(); // 랜덤한 문자열을 굉장히 큰 문자를 만들어줌
        long currentTime = System.currentTimeMillis(); // 현재 시간을

        String filename = uuid + "_" + currentTime;
        // 확장자 붙이기
        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        filename += ext;

        // 날짜별 폴더 생성
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd/");
        String todayPath = simpleDateFormat.format(new Date());

        File fileTodayPath = new File(fileDirPathString + todayPath); // 이 파일 api는 폴더도 포함

        if (!fileTodayPath.exists()) {
            fileTodayPath.mkdirs();
        }

        ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer);
        try {
            Thumbnails.of(inputStream)
                    .scale(1.0)
                    .toFile(fileDirPathString + todayPath + filename);
            ;
        } catch (Exception e) {
            e.printStackTrace();
        }

        CounselorDto counselorDto = new CounselorDto();
        counselorDto.setProfileLink(todayPath + filename);

        return counselorDto;
    }

    // 상담사 가져오기
    public List<Map<String, Object>> getAllCounselors() {
        List<Map<String, Object>> dataList = new ArrayList<>();
        List<CounselorDto> counselorDtoList = consultSqlMapper.findAllCounselor();

        for (CounselorDto counselorDto : counselorDtoList) {
            Map<String, Object> map = new HashMap<>();
            map.put("counselorDto", counselorDto);

            CounselorTypeDto counselorTypeDto = consultSqlMapper.findTypeById(counselorDto.getCounselorTypeId());
            map.put("counselorTypeDto", counselorTypeDto);

            dataList.add(map);
        }

        return dataList;
    }

    public Map<String, Object> getCounselor(int id) {
        Map<String, Object> map = new HashMap<>();
        CounselorDto counselorDto = consultSqlMapper.choseCounselor(id);
        // ExperienceDto experienceDto = consultSqlMapper.findCounselorExperience(id);
        List<ExperienceDto> experienceList = consultSqlMapper.findCounselorExperience(id); // ✅
        EducationDto educationDto = consultSqlMapper.findCounselorEdu(id);
        // CounselorTypeDto counselorTypeDto = consultSqlMapper.findTypeById(id);
        CounselorTypeDto counselorTypeDto = consultSqlMapper.findTypeById(counselorDto.getCounselorTypeId());

        map.put("counselorDto", counselorDto);
        // map.put("experienceDto", experienceDto);
        map.put("experienceList", experienceList); // ✅
        map.put("educationDto", educationDto);
        map.put("counselorTypeDto", counselorTypeDto);

        return map;
    }

    // 상담사 수정
    public void updateCounselorById(CounselorDto counselorDto) {
        consultSqlMapper.updateCounselor(counselorDto);
    }

    // 상담사 이름만
    public List<CounselorDto> getNameList() {
        return consultSqlMapper.selectName();
    }

    // 실제 일정 등록(단일)
    public void registerSingle(RealScheduleDto realScheduledto) {
        LocalTime start = realScheduledto.getStartTime();
        LocalTime endtime = start.plusHours(1);
        realScheduledto.setEndTime(endtime);

        consultSqlMapper.createSingle(realScheduledto);
    }

    public CounselorDto choseCounselor(int id) {
        return consultSqlMapper.choseCounselor(id); // 상담사 선택
    }

    // 일정 중복 여부 확인
    public boolean isScheduleDuplicated(int counselorId, LocalDate date, LocalTime startTime) {
        int count = consultSqlMapper.isScheduleDuplicated(counselorId, date, startTime);
        return count > 0;
    }

    // 반복일정등록
    public void registerRepeat(RepeatScheduleDto repeatScheduleDto) {
        consultSqlMapper.createRepeat(repeatScheduleDto);

        LocalDate start = repeatScheduleDto.getStartDate();
        LocalDate end = repeatScheduleDto.getEndDate();

        for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
            DayOfWeek day = date.getDayOfWeek();

            boolean match = (day == DayOfWeek.MONDAY && repeatScheduleDto.getMon()) ||
                    (day == DayOfWeek.TUESDAY && repeatScheduleDto.getTue()) ||
                    (day == DayOfWeek.WEDNESDAY && repeatScheduleDto.getWed()) ||
                    (day == DayOfWeek.THURSDAY && repeatScheduleDto.getThu()) ||
                    (day == DayOfWeek.FRIDAY && repeatScheduleDto.getFri());

            if (match) {
                LocalTime startTime = repeatScheduleDto.getStartTime();
                LocalTime endTime = repeatScheduleDto.getEndTime();

                // 한 시간씩 쪼개서 저장
                for (LocalTime time = startTime; time.isBefore(endTime); time = time.plusHours(1)) {
                    if (!isScheduleDuplicated(repeatScheduleDto.getCounselorId(), date, time)) {
                        RealScheduleDto schedule = new RealScheduleDto();
                        schedule.setCounselorId(repeatScheduleDto.getCounselorId());
                        schedule.setDate(date);
                        schedule.setStartTime(time);
                        schedule.setEndTime(time.plusHours(1));

                        consultSqlMapper.createSingle(schedule);
                    } else {
                        // 생략하거나 로그로 남겨도 됨
                        System.out.println("중복된 일정 존재: " + date + " " + time);
                    }
                }
            }
        }
    }

    public List<Map<String, Object>> getAllSchedule() {
        List<Map<String, Object>> dataList = new ArrayList<>();
        List<RealScheduleDto> realScheduleDtoList = consultSqlMapper.findAllSchedules(); // ← DB에서 전체 일정 가져오기

        for (RealScheduleDto realScheduleDto : realScheduleDtoList) {
            Map<String, Object> map = new HashMap<>();
            map.put("realScheduleDto", realScheduleDto);

            // 상담사 정보 가져오기
            CounselorDto counselorDto = consultSqlMapper.choseCounselor(realScheduleDto.getCounselorId());
            CounselorTypeDto counselorTypeDto = consultSqlMapper.findTypeById(counselorDto.getCounselorTypeId());

            map.put("counselorDto", counselorDto);
            map.put("counselorTypeDto", counselorTypeDto);

            // 🔥 예약 여부 확인
            boolean hasReservation = consultSqlMapper.isScheduleReserved(realScheduleDto.getId()) > 0;
            map.put("hasReservation", hasReservation); // ✅ 프론트에서 이 값을 읽음

            dataList.add(map);
        }

        return dataList;
    }

    public List<Map<String, Object>> getScheduleByCounselorId(int counselorId) {
        List<Map<String, Object>> dataList = new ArrayList<>();
        List<RealScheduleDto> scheduleList = consultSqlMapper.findScheduleById(counselorId);

        CounselorDto counselorDto = consultSqlMapper.choseCounselor(counselorId);
        if (counselorDto == null) {
            throw new RuntimeException("Counselor not found for id: " + counselorId);
        }

        CounselorTypeDto counselorTypeDto = consultSqlMapper.findTypeById(counselorDto.getCounselorTypeId());
        if (counselorTypeDto == null) {
            throw new RuntimeException("CounselorType not found for id: " + counselorDto.getCounselorTypeId());
        }

        for (RealScheduleDto dto : scheduleList) {
            Map<String, Object> map = new HashMap<>();
            map.put("realScheduleDto", dto);
            map.put("counselorDto", counselorDto);
            map.put("counselorTypeDto", counselorTypeDto);

            // ✅ 예약 여부 추가
            boolean hasReservation = consultSqlMapper.isScheduleReserved(dto.getId()) > 0;
            map.put("hasReservation", hasReservation);
            dataList.add(map);
        }

        return dataList;
    }

    // 일정삭제
    public int deleteSchedule(int scheduleId) {
        return consultSqlMapper.deleteSchedule(scheduleId);
    }

    public boolean isScheduleReserved(int scheduleId) {
        return consultSqlMapper.isScheduleReserved(scheduleId) > 0;
    }

    //일정 수정
    public boolean updateRealSchedule(RealScheduleDto dto) {
        LocalTime start = dto.getStartTime();
        LocalTime end = start.plusHours(1);
        dto.setEndTime(end);

        return consultSqlMapper.updateRealSchedule(dto) > 0;
    }

    // 관리자 전체 에약 리스트
    public List<Map<String, Object>> getAllReservations() {
        return consultSqlMapper.findReservationAll();
    }

    public List<Map<String, Object>> getReservationsByCounselor(int counselorId) {
        return consultSqlMapper.findReservationByCounselor(counselorId);
    }

    public int updateReservationStatus(int reservationId, String reservationStatus) {
        return consultSqlMapper.updateReservationStatus(reservationId, reservationStatus);
    }

    public List<Map<String, Object>> getReservationStatusList() {
        return consultSqlMapper.getReservationStatusList();
    }

    public List<Map<String, Object>> getAllReviews() {
        return consultSqlMapper.findAllReviews();
    }

    public List<Map<String, Object>> getReviewsByCounselor(int counselorId) {
        return consultSqlMapper.findReviewsByCounselor(counselorId);
    }

    public int deleteReview(int id) {
        return consultSqlMapper.deleteReview(id);
    }

    // 대시보드
    public List<Map<String, Object>> countDisabilityTypeByCounselor(int counselorId) {
        return consultSqlMapper.countDisabilityByCounselor(counselorId);
    }

    public List<Map<String, Object>> countMonthlyCounselingByCounselor(int counselorId) {
        return consultSqlMapper.countMonthlyCounselingByCounselor(counselorId);
    }

    public List<Map<String,Object>> getAverageRatings(){
        return consultSqlMapper.reviewAvgById();
    }

    public int countTotalConsulting() {
        return consultSqlMapper.countTotalConsulting();
    }

    public int countNoShowConsulting() {
        return consultSqlMapper.countNoShowConsulting();
    }

    public int countReviews() {
        return consultSqlMapper.countReviews();
    }

    public int countCansle() {
        return consultSqlMapper.countCansleConsulting();
    }

    public int countSucess() {
        return consultSqlMapper.countSucessConsulting();
    }
}
