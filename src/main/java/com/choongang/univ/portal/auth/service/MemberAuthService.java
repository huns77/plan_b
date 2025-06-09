package com.choongang.univ.portal.auth.service;

import com.choongang.univ.portal.dto.*;


public interface MemberAuthService {
    ExRelationDto loginExRelation(ExRelationDto exRelationDto);

    AdministrationDto loginAdmin(AdministrationDto administrationDto);

    StudentDto loginStdDto(StudentDto studentDto);

    ProfessorDto loginProf(ProfessorDto professorDto);
}
