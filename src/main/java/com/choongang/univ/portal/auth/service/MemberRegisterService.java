package com.choongang.univ.portal.auth.service;

import com.choongang.univ.portal.dto.AdminDto;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.ProfessorDto;
import com.choongang.univ.portal.dto.StudentDto;

import java.util.List;

public interface MemberRegisterService {
    AdminDto validateAdminIdDuplicate(AdminDto adminDto);
    void registerAdmin(AdminDto adminDto);

    StudentDto validateStdIdDuplicate(StudentDto studentDto);
    void registerStd(StudentDto studentDto);


    ProfessorDto validateProfIdDuplicate(ProfessorDto professorDto);
    void registerProf(ProfessorDto professorDto);

    List<DepartmentDto> getDepartmentList();
}
