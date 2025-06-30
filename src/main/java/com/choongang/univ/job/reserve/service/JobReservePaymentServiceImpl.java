package com.choongang.univ.job.reserve.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JobReservePaymentServiceImpl {

    @Value("${job.kakao.api.cid}")
    private String cid;

    @Value("${job.kakao.api.secret-key}")
    private String secretKey;

}
