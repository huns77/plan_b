package com.choongang.univ.job.reserve.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.reserve.dto.DailyAmountDto;
import com.choongang.univ.job.reserve.dto.DailyCountDto;
import com.choongang.univ.job.reserve.dto.HourlyVacancyDto;
import com.choongang.univ.job.reserve.dto.VacancyRateDto;
import com.choongang.univ.job.reserve.dto.WeeklyVacancyRateDto;
import com.choongang.univ.job.reserve.mapper.StatisticSqlMapper;

@Service
public class StatisticServiceImpl {

    @Autowired
    private StatisticSqlMapper statisticSqlMapper;

    public List<DailyAmountDto> getDailyAmounts() {
        return statisticSqlMapper.getStatisticsDailyAmounts();
    }

    public List<DailyCountDto> getDailyStatics(){
        return statisticSqlMapper.getStatisticsDailyCounts();
    }

    public List<VacancyRateDto> getVacancyRates() {
        return statisticSqlMapper.getVacancyRates();
    }

    public List<HourlyVacancyDto> getHourlyVacancyRates() {
        return statisticSqlMapper.getHourlyVacancyRates();
    }    

    public List<WeeklyVacancyRateDto> getWeeklyVacancyRates(){
        return statisticSqlMapper.getWeeklyVacancyRates();
    }
}
