package com.choongang.univ.portal.auth.service;

import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.portal.auth.mapper.MemberAuthSqlMapper;
import com.choongang.univ.portal.dto.*;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class MemberAuthServiceImpl implements MemberAuthService {

    private final MemberAuthSqlMapper memberAuthSqlMapper;

    @Override
    public ExRelationDto loginExRelation(ExRelationDto exRelationDto) {
        return memberAuthSqlMapper.findExRelationDtoForLogin(exRelationDto);
    }

    @Override
    public StudentDto loginStdDto(StudentDto studentDto) {
        return memberAuthSqlMapper.findStudentDtoForLogin(studentDto);
    }

    @Override
    public AdministrationDto loginAdmin(AdministrationDto administrationDto) {
        return memberAuthSqlMapper.findAdminDtoForLogin(administrationDto);
    }

    @Override
    public ProfessorDto loginProf(ProfessorDto professorDto) {
        return memberAuthSqlMapper.findProfDtoForLogin(professorDto);
    }

    @Override
    public BfRegisterDisabilityStudentDto bfStdInfoWithStdLogin(StudentDto studentDto) {
//        System.out.println("studentDto = " + studentDto);
        return memberAuthSqlMapper.selectBfStdDtoByStudentDto(studentDto);
    }

    @Override
    public LeLecturerDto leLecturerInfoWithExRelLogin(ExRelationDto exRelationDto) {
        return memberAuthSqlMapper.selectLeLecturerDtoByExRelDto(exRelationDto);
    }

    @Override
    public LeStudentDto leStudentInfoWithExRelLogin(ExRelationDto exRelationDto) {
        return memberAuthSqlMapper.selectLeStudentDtoByExRelDto(exRelationDto);
    }
}

