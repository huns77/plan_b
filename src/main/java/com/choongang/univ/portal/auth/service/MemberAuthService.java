package com.choongang.univ.portal.auth.service;

import com.choongang.univ.portal.dto.*;


public interface MemberAuthService {
    ExRelationDto loginExRelation(ExRelationDto exRelationDto);

//    AdminDto validateAdminIdDuplicate(AdminDto adminDto);
//    void registerAdmin(AdminDto adminDto);
    AdministrationDto loginAdmin(AdministrationDto administrationDto);

//    StudentDto validateStdIdDuplicate(StudentDto studentDto);
//    void registerStd(StudentDto studentDto);
    StudentDto loginStdDto(StudentDto studentDto);


//    List<DepartmentDto> getDepartmentList();

//    ProfessorDto validateProfIdDuplicate(ProfessorDto professorDto);
//    void registerProf(ProfessorDto professorDto);

}
