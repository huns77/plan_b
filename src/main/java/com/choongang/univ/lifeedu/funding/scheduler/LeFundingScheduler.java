package com.choongang.univ.lifeedu.funding.scheduler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.choongang.univ.lifeedu.funding.service.LeFundingAdminService;

@Component
public class LeFundingScheduler {

    @Autowired
    private LeFundingAdminService leFundingAdminService;

    // 승인된 펀딩 자동 오픈
    @Scheduled(cron = "0 0 * * * *") // 매시 정각
    public void autoOpenFunding() {
        leFundingAdminService.updateApprovedToOpened();
    }

    // 오픈된 펀딩 자동 마감
    @Scheduled(cron = "0 0 * * * *") // 매시 정각
    public void autoCloseFunding() {
        leFundingAdminService.updateOpenedToClosed();
    }

    // 마감된 펀딩 중 성공 처리
    @Scheduled(cron = "0 0 * * * *") // 매시 정각
    public void markFundingAsSuccess() {
        leFundingAdminService.updateClosedToSuccess();
    }

    // 마감된 펀딩 중 실패 처리
    @Scheduled(cron = "0 0 * * * *") // 매시 정각
    public void markFundingAsFail() {
        leFundingAdminService.updateClosedToFail();
    }
}
