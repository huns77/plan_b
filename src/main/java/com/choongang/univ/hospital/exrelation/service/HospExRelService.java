package com.choongang.univ.hospital.exrelation.service;

import com.choongang.univ.hospital.dto.HospPTDto;

import java.util.List;

public interface HospExRelService {
    List<HospPTDto> getWaitingPTList();
}
