package com.choongang.univ.hospital.std.service;

import com.choongang.univ.hospital.dto.HospResDetailDto;

import java.util.List;

public interface HospStdService {
    List<HospResDetailDto> getReservationListForStudent();

}
