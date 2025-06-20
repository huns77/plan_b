package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.ResidenceApplicationCancelDto;
import com.choongang.univ.residence.main.dto.search.ResidenceApplicationCancelSearchDto;
import com.choongang.univ.residence.main.mapper.ResidenceApplicationCancelMapper;
import com.choongang.univ.residence.main.mapper.ResidenceApplicationMapper;
import com.choongang.univ.residence.main.mapper.ResidenceAssignmentMapper;
import com.choongang.univ.residence.main.mapper.ResidencePaymentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class ResidenceApplicationCancelServiceImpl {
    @Autowired
    private ResidenceApplicationCancelMapper applicationCancelMapper;

    @Autowired
    private ResidenceApplicationMapper applicationMapper;

    @Autowired
    private ResidencePaymentMapper paymentMapper;

    @Autowired
    private ResidenceAssignmentMapper assignmentMapper;

    public static final int PAGE_COUNT = 10;

    public int countApplicationCancels(ResidenceApplicationCancelSearchDto searchDto) {
        return applicationCancelMapper.countAllApplicationCancels(searchDto);
    }

    public List<Map<String, Object>> getApplicationCancels(ResidenceApplicationCancelSearchDto searchDto, int page) {
        searchDto.setIndex((page - 1) * PAGE_COUNT);
        searchDto.setLimit(PAGE_COUNT);
        return applicationCancelMapper.findAllApplicationCancels(searchDto);
    }

    @Transactional
    public void doApplicationCancels(List<ResidenceApplicationCancelDto> cancels) {
        for (ResidenceApplicationCancelDto cancel : cancels) {
            processSingleApplicationCancel(cancel);
        }
    }

    public void processSingleApplicationCancel(ResidenceApplicationCancelDto cancel) {
        int applicationId = applicationMapper.findApplicationIdByApplicationCancelId(cancel.getId());

        // 입사신청 취소시 그에 해당하는 데이터도 제거 되어야함 (납부내역, 방배정)
        paymentMapper.deletePaymentHistoryByApplicationId(applicationId);
        assignmentMapper.deleteRoomAssignment(applicationId);

        // TODO: 입사신청 내역 삭제를 어떻게 처리할지?
        // 입사신청 내역은 실제로 삭제하지 않아야 문제가 안생김 (조인 불가능)
        // manageSqlMapper.deleteApplicationById(applicationId);

        applicationCancelMapper.updateApplicationCancel(cancel);
    }
}
