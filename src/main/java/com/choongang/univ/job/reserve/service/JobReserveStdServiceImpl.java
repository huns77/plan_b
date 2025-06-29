package com.choongang.univ.job.reserve.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.reserve.dto.JobBuildingDto;
import com.choongang.univ.job.reserve.dto.JobReservationViewDto;
import com.choongang.univ.job.reserve.dto.JobRoomDto;
import com.choongang.univ.job.reserve.dto.JobStudentInfoDto;
import com.choongang.univ.job.reserve.mapper.JobReserveSqlMapper;
import com.choongang.univ.job.reserve.mapper.JobReserveStudentInfoSqlMapper;
import com.choongang.univ.portal.dto.StudentDto;

@Service
public class JobReserveStdServiceImpl {

    @Autowired
    private JobReserveStudentInfoSqlMapper jobReserveStudentInfoSqlMapper;

    @Autowired
    private JobReserveSqlMapper jobReserveSqlMapper;

    public List<JobReservationViewDto> getByMonthAndUser(int userId, String startDate, String endDate) {
        List<JobReservationViewDto> a = jobReserveStudentInfoSqlMapper.selectByUserAndDateRange(userId, startDate, endDate);
                        System.out.println("예약 리스트: " + a);
    return a;
}

    // 학생 정보 가져오기
    public StudentDto getStudentInfo(int id){
       return jobReserveStudentInfoSqlMapper.getStudentInfoById(id);
    }

    // 예약실의 정보를 가져오기
    public JobRoomDto getRoomDto (int roomId){
        return jobReserveSqlMapper.getRoomDto(roomId);
    }

    // 예약실의 건물 정보 가져오기
    public JobBuildingDto getBuildingDto (int buildingId){
        return jobReserveSqlMapper.getBuildingDto(buildingId);
    }

    // 예약실의 단과대 이름 가져오기
    public String getCollegeDto (int collegeId){
        return jobReserveSqlMapper.getCollegeDto(collegeId);
    }

    // 정보 가져오기 
    public Map<String,Object> combineInfo(int studentId, int roomId){
        Map<String,Object> map = new HashMap<>();

        StudentDto studentDto = getStudentInfo(studentId);
        JobRoomDto jobRoomDto = getRoomDto(roomId);
        JobBuildingDto jobBuildingDto = getBuildingDto(roomId);
        String collegeName = getCollegeDto(jobBuildingDto.getId());

        map.put("studentDto", studentDto);
        map.put("jobRoomDto", jobRoomDto);
        map.put("jobBuildingDto", jobBuildingDto);
        map.put("collegeName", collegeName);

        return map;
    }

    public List<JobReservationViewDto> getViewInfo(){
        return jobReserveStudentInfoSqlMapper.getReservationInfo();
    }

    public List<JobReservationViewDto> getStudentViewInfo(int studentId){
        return jobReserveStudentInfoSqlMapper.getReservationStudentInfo(studentId);
    }

    public String getDepartmentName(int id){
        return jobReserveStudentInfoSqlMapper.getDepartmentNameById(id);
    }

    // 학생의 강의실 예약정보 가져오기
    public JobReservationViewDto getReservationInfo(int studentId, int roomId, LocalDate date) {
        JobReservationViewDto param = new JobReservationViewDto();
        param.setStudentId(studentId);
        param.setRoomId(roomId);
        param.setReserveDate(date);

        return jobReserveStudentInfoSqlMapper.getReservationInfoByParams(param);
    }

    // 학생의 마이페이지 예약정보 가져오기
    public JobReservationViewDto getNearestReservation(int studentId){
        return jobReserveStudentInfoSqlMapper.getNearestReservation(studentId);
    }

    // 학생의 예약일자 조회
    public List<LocalDate> getReservedDatesForStudentService(int studentId){
        return jobReserveStudentInfoSqlMapper.getReservedDatesForStudent(studentId);
    }

    // 학생의 특정 날짜에 대한 예약 기록 조회
    public List<JobReservationViewDto> getReservationInfoByDateServoce(int studentId, LocalDate reserveDate){
        return jobReserveStudentInfoSqlMapper.getReservationInfoByDate(studentId, reserveDate);
    }

    // 학생 정보
    public JobStudentInfoDto getStudentInfoService(int id){
        return jobReserveStudentInfoSqlMapper.getStudentInfoByStudentId(id);
    }

    public JobReservationViewDto getReservation(int id){
        return jobReserveStudentInfoSqlMapper.getReservationFullInfo(id);
    }
}
