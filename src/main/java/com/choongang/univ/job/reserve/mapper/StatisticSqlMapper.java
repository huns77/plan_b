package com.choongang.univ.job.reserve.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.job.reserve.dto.DailyAmountDto;
import com.choongang.univ.job.reserve.dto.DailyCountDto;
import com.choongang.univ.job.reserve.dto.HourlyVacancyDto;
import com.choongang.univ.job.reserve.dto.ReservationStatsDto;
import com.choongang.univ.job.reserve.dto.VacancyRateDto;
import com.choongang.univ.job.reserve.dto.WeeklyVacancyRateDto;

@Mapper
public interface StatisticSqlMapper {

    public List<DailyAmountDto> getStatisticsDailyAmounts();

    public List<DailyCountDto> getStatisticsDailyCounts();

    public List<VacancyRateDto> getVacancyRates();

    public List<HourlyVacancyDto> getHourlyVacancyRates();

    public List<WeeklyVacancyRateDto> getWeeklyVacancyRates();

    public List<ReservationStatsDto> getDailyReservationStats();

}
