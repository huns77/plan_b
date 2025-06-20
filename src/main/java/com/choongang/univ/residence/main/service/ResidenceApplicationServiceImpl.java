package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.ResidenceApplicationDto;
import com.choongang.univ.residence.main.dto.ResidenceApplicationScheduleDto;
import com.choongang.univ.residence.main.dto.ResidenceRoomRecruitDto;
import com.choongang.univ.residence.main.mapper.ResidenceApplicationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ResidenceApplicationServiceImpl {
    @Autowired
    private ResidenceApplicationMapper applicationMapper;

    public static final int PAGE_COUNT = 10;

    public void addApplicationSchedule(ResidenceApplicationScheduleDto applicationSchedule) {
        applicationMapper.createApplicationSchedule(applicationSchedule);
    }

    public List<ResidenceApplicationScheduleDto> getApplicationSchedules(int page) {
        return applicationMapper.findAllApplicationSchedule((page - 1) * PAGE_COUNT, PAGE_COUNT);
    }

    public List<Integer> getApplicationScheduleYears() {
        return applicationMapper.findAllApplicationScheduleDistinctYear();
    }

    public int deleteApplicationSchedule(int id) {
        return applicationMapper.deleteApplicationScheduleById(id);
    }

    public void addRoomRecruit(ResidenceRoomRecruitDto applicationRoom) {
        applicationMapper.createRoomRecruit(applicationRoom);
    }

    public List<Map<String, Object>> getRoomRecruits() {
        return applicationMapper.findAllRoomRecruits();
    }

    public int deleteRoomRecruit(int id) {
        return applicationMapper.deleteRoomRecruitById(id);
    }

    public void addApplication(ResidenceApplicationDto application) {
        applicationMapper.createApplication(application);
    }

    public List<Map<String, Object>> getApplications(int year, String term, int scheduleId, int roomTypeId, String applicationStatus, int page) {
        return applicationMapper.findAllApplications(year, term, scheduleId, roomTypeId, applicationStatus, (page - 1) * PAGE_COUNT, PAGE_COUNT);
    }

    public Map<String, Object> getApplication(int id) {
        return applicationMapper.findApplicationById(id);
    }

    public int editApplication(ResidenceApplicationDto application) {
        return applicationMapper.updateApplication(application);
    }

    public int deleteApplication(int id) {
        return applicationMapper.deleteApplicationById(id);
    }

    public List<Map<String, Object>> getAllRoomByApplicationRoomId(int applicationScheduleId, int roomTypeId) {
        return applicationMapper.findAllRoomByApplicationScheduleIdAndRoomTypeId(applicationScheduleId, roomTypeId);
    }

    public List<Map<String, Object>> getAllRoomRecruitApplication(int applicationScheduleId, int roomTypeId) {
        return applicationMapper.findAllRoomRecruitApplicationByApplicationScheduleIdAndRoomTypeId(applicationScheduleId, roomTypeId);
    }
}
