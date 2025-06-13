package com.choongang.univ.internship.counsel.student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.counsel.dto.InternshipCounselDto;
import com.choongang.univ.internship.counsel.student.mapper.InternshipCounselStudentMapper;


@Service
public class InternshipCounselStudentService {

    @Autowired
    InternshipCounselStudentMapper internshipCounselStudentMapper;

    public void registerCounselService(InternshipCounselDto internshipCounselDto){
        internshipCounselStudentMapper.registerCounsel(internshipCounselDto);
    }

}
