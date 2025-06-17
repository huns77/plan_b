package com.choongang.univ.portal.auth.service;

import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.portal.dto.*;


public interface MemberAuthService {
    ExRelationDto loginExRelation(ExRelationDto exRelationDto);

    LeLecturerDto leLecturerInfoWithExRelLogin(ExRelationDto exRelationDto);
    LeStudentDto leStudentInfoWithExRelLogin(ExRelationDto exRelationDto);

    AdministrationDto loginAdmin(AdministrationDto administrationDto);

    StudentDto loginStdDto(StudentDto studentDto);
    BfRegisterDisabilityStudentDto bfStdInfoWithStdLogin(StudentDto studentDto);

    ProfessorDto loginProf(ProfessorDto professorDto);
}
