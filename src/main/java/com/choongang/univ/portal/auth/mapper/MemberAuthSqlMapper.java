package com.choongang.univ.portal.auth.mapper;

import com.choongang.univ.portal.dto.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MemberAuthSqlMapper {
    ExRelationDto findExRelationDtoForLogin(ExRelationDto exRelationDto);

    AdminDto findAdminDtoByAdminId(AdminDto adminDto);
    void insertAdmin(AdminDto adminDto);
    AdminDto findAdminDtoForLogin(AdminDto adminDto);

    StudentDto findStudentDtoForLogin(StudentDto studentDto);
    StudentDto findStudentDtoByAdminId(StudentDto studentDto);
    void insertStudent(StudentDto studentDto);
    void updateStudent(StudentDto studentDto);

    void insertGraduated(GraduatedDto graduatedDto);

    List<SemesterDto> selectSemesterListByCertainPeriod(
            @Param("startYear") int startYear,
            @Param("endYear") int endYear,
            @Param("semester") int semester
    );

    void insertStDEnrollSemester(StudentEnrollSemester studentEnrollSemester);

    List<DepartmentDto> selectDepartmentList();

    ProfessorDto findProfIdByAdminId(ProfessorDto professorDto);
    void insertProf(ProfessorDto professorDto);

//    StudentDto findStudentDtoByEmail(@Param("email") String email);
    StudentDto findStudentDtoByNickName(@Param("nickname") String nickname);

    void updateKakaoIdInStudentDto(StudentDto studentDto);
}
