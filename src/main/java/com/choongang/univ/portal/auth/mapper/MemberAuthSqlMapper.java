package com.choongang.univ.portal.auth.mapper;

import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityStudentDto;
import com.choongang.univ.lifeedu.edu.dto.LeLecturerDto;
import com.choongang.univ.lifeedu.edu.dto.LeStudentDto;
import com.choongang.univ.portal.dto.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MemberAuthSqlMapper {
    ExRelationDto findExRelationDtoForLogin(ExRelationDto exRelationDto);

    LeLecturerDto selectLeLecturerDtoByExRelDto(ExRelationDto exRelationDto);
    LeStudentDto selectLeStudentDtoByExRelDto(ExRelationDto exRelationDto);

    AdministrationDto findDuplicatedAdminNo(AdministrationDto administrationDto);
    void insertAdmin(AdministrationDto administrationDto);
    AdministrationDto findAdminDtoForLogin(AdministrationDto administrationDto);

    StudentDto findStudentDtoForLogin(StudentDto studentDto);

    BfRegisterDisabilityStudentDto selectBfStdDtoByStudentDto(StudentDto studentDto);

    StudentDto findDuplicatedStdNo(StudentDto studentDto);
    void insertStudent(StudentDto studentDto);

    void updateStudentGradeAndStatus(StudentDto studentDto);
    void insertGraduated(GraduatedDto graduatedDto);

    StudentDto findStudentDtoByNickName(@Param("nickname") String nickname);
    //    StudentDto findStudentDtoByEmail(@Param("email") String email);
    void updateStudentKakaoId(StudentDto studentDto);


    List<SemesterDto> selectSemesterListByCertainPeriod(
            @Param("startYear") int startYear,
            @Param("endYear") int endYear,
            @Param("semester") int semester
    );

    void insertStDEnrollSemester(StudentEnrollSemester studentEnrollSemester);

    List<DepartmentDto> selectDepartmentList();

    ProfessorDto findDuplicatedProfNo(ProfessorDto professorDto);
    void insertProf(ProfessorDto professorDto);
    ProfessorDto findProfDtoForLogin(ProfessorDto professorDto);

    /**
     * ① student_no 로 kakao_id 조회
     *    -- XML: <select id="findKakaoIdByStudentNo" ...>
     */
    String findKakaoIdByStudentNo(@Param("studentNo") String studentNo);

    /**
     * ② 세션 로그인 학생의 kakao_id 저장
     *    -- XML: <update id="updateStudentKakaoId" parameterType="StudentDto">
     */
//    void updateStudentKakaoId(StudentDto studentDto);

    /**
     * ③ kakao_id 로 StudentDto 조회 (카카오 로그인)
     *    -- XML: <select id="findByKakaoId" ... resultType="StudentDto">
     */
    StudentDto findByKakaoId(@Param("kakaoId") String kakaoId);

    StudentDto findById(@Param("id") int id);

}
