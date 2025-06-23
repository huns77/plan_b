package com.choongang.univ.hospital.std.service;

import com.choongang.univ.hospital.dto.HospResDetailDto;
import com.choongang.univ.hospital.std.mapper.HospStdSqlMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class HospStdServiceImpl implements  HospStdService{

    private final HospStdSqlMapper hospStdSqlMapper;

    @Override
    public List<HospResDetailDto> getReservationListForStudent() {
        return hospStdSqlMapper.selectReservationListForStudent();
    }
}
