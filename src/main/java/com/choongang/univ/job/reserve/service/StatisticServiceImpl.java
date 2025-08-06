package com.choongang.univ.job.reserve.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.reserve.dto.DailyAmountDto;
import com.choongang.univ.job.reserve.dto.DailyCountDto;
import com.choongang.univ.job.reserve.dto.DailyReserveStatsDto;
import com.choongang.univ.job.reserve.dto.HourlyVacancyDto;
import com.choongang.univ.job.reserve.dto.ReservationStatsDto;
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

    public List<DailyCountDto> getDailyStatics() {
        return statisticSqlMapper.getStatisticsDailyCounts();
    }

    public List<VacancyRateDto> getVacancyRates() {
        return statisticSqlMapper.getVacancyRates();
    }

    public List<HourlyVacancyDto> getHourlyVacancyRates() {
        return statisticSqlMapper.getHourlyVacancyRates();
    }

    public List<WeeklyVacancyRateDto> getWeeklyVacancyRates() {
        return statisticSqlMapper.getWeeklyVacancyRates();
    }

    public List<DailyReserveStatsDto> getProcessedDailyReservationStats() {
        List<ReservationStatsDto> rawList = statisticSqlMapper.getDailyReservationStats();
        List<DailyReserveStatsDto> result = new ArrayList<>();

        for (int i = 1; i < rawList.size(); i++) {
            ReservationStatsDto prev = rawList.get(i - 1);
            ReservationStatsDto curr = rawList.get(i);

            DailyReserveStatsDto dto = new DailyReserveStatsDto();
            dto.setDate(curr.getDate());
            dto.setTotalAmount(curr.getTotalAmount());
            dto.setReserveCount(curr.getReserveCount());

            // 평균
            dto.setAvgAmount(
                    curr.getReserveCount() == 0 ? 0 : curr.getTotalAmount() / curr.getReserveCount());

            // 증감률
            double changeRate = 0.0;
            if (prev.getTotalAmount() != 0) {
                changeRate = ((double) (curr.getTotalAmount() - prev.getTotalAmount()) / prev.getTotalAmount()) * 100;
            }
            dto.setChangeRate(changeRate);

            result.add(dto);
        }

        return result;
    }
}
