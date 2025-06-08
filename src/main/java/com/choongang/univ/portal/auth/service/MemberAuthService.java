package com.choongang.univ.portal.auth.service;

import com.choongang.univ.portal.dto.*;

import java.util.List;


public interface MemberAuthService {
    ExRelationDto loginExRelation(ExRelationDto exRelationDto);

//    AdminDto validateAdminIdDuplicate(AdminDto adminDto);
//    void registerAdmin(AdminDto adminDto);
    AdminDto loginAdmin(AdminDto adminDto);

//    StudentDto validateStdIdDuplicate(StudentDto studentDto);
//    void registerStd(StudentDto studentDto);
    StudentDto loginStdDto(StudentDto studentDto);


//    List<DepartmentDto> getDepartmentList();

//    ProfessorDto validateProfIdDuplicate(ProfessorDto professorDto);
//    void registerProf(ProfessorDto professorDto);

}
