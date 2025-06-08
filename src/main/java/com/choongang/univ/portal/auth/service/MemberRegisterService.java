package com.choongang.univ.portal.auth.service;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.ProfessorDto;
import com.choongang.univ.portal.dto.StudentDto;

import java.util.List;

public interface MemberRegisterService {
    AdministrationDto validateAdminIdDuplicate(AdministrationDto administrationDto);
    void registerAdmin(AdministrationDto administrationDto);

    StudentDto validateStdIdDuplicate(StudentDto studentDto);
    void registerStd(StudentDto studentDto);


    ProfessorDto validateProfIdDuplicate(ProfessorDto professorDto);
    void registerProf(ProfessorDto professorDto);

    List<DepartmentDto> getDepartmentList();
}
