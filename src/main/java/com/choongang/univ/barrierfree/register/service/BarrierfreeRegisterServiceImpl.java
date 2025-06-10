package com.choongang.univ.barrierfree.register.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.barrierfree.register.mapper.BarrierfreeRegisterSqlMapper;

@Service
public class BarrierfreeRegisterServiceImpl {

    @Autowired
    private BarrierfreeRegisterSqlMapper barrierfreeRegisterSqlMapper;

}
