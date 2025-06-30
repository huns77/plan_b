package com.choongang.univ.portal.auth.service;

import com.choongang.univ.portal.auth.mapper.MemberAuthSqlMapper;
import com.choongang.univ.portal.dto.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.coobird.thumbnailator.Thumbnails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberRegisterServiceImpl implements MemberRegisterService{

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    private final MemberAuthSqlMapper memberAuthSqlMapper;


    // 소속학과
    @Override
    public List<DepartmentDto> getDepartmentList() {
        return memberAuthSqlMapper.selectDepartmentList();
    }


    // 교수
    @Override
    public void registerProf(ProfessorDto professorDto) {
        MultipartFile multipartFile = professorDto.getIdPhotoFile();
        String IdPhotoLoc = "";
        try {
            IdPhotoLoc = makePhotoLocation(multipartFile.getBytes(), multipartFile.getOriginalFilename(), professorDto.getProfessorNo(), "prof");
        } catch (IOException e) {
            e.fillInStackTrace();
        }
        professorDto.setIdPhotoLoc(IdPhotoLoc);

        memberAuthSqlMapper.insertProf(professorDto);
    }

    @Override
    public ProfessorDto validateProfIdDuplicate(ProfessorDto professorDto) {
        return memberAuthSqlMapper.findDuplicatedProfNo(professorDto);
    }


    // 학생
    @Override
    public StudentDto validateStdIdDuplicate(StudentDto studentDto) {
        return memberAuthSqlMapper.findDuplicatedStdNo(studentDto);
    }

    @Override
    public void registerStd(StudentDto studentDto) {
        MultipartFile multipartFile = studentDto.getIdPhotoFile();
        String IdPhotoLoc = "";
        try {
            IdPhotoLoc = makePhotoLocation(multipartFile.getBytes(), multipartFile.getOriginalFilename(), studentDto.getStudentNo(), "std");
        } catch (IOException e) {
            e.fillInStackTrace();
        }
        studentDto.setIdPhotoLoc(IdPhotoLoc);

        memberAuthSqlMapper.insertStudent(studentDto);
        calcGrade(studentDto);
        randomSemesterGPA(studentDto);
    }


    // 관리자
    @Override
    public AdministrationDto validateAdminIdDuplicate(AdministrationDto administrationDto) {
        return memberAuthSqlMapper.findDuplicatedAdminNo(administrationDto);
    }

    @Override
    public void registerAdmin(AdministrationDto administrationDto) {
        MultipartFile multipartFile = administrationDto.getIdPhotoFile();
        String IdPhotoLoc = "";
        try {
            IdPhotoLoc = makePhotoLocation(multipartFile.getBytes(), multipartFile.getOriginalFilename(), administrationDto.getAdministrationNo(), "admin");
        } catch (IOException e) {
            e.fillInStackTrace();
        }
        administrationDto.setIdPhotoLoc(IdPhotoLoc);

        memberAuthSqlMapper.insertAdmin(administrationDto);
    }


    // 증명사진 경로 설정
    private String makePhotoLocation(byte[] buffer, String originalFilename, String id, String actorCate) {

        String fileDirPathString = fileRootPath + "/" + actorCate + "/" + id + "/";

        File fileDirPath = new File(fileDirPathString);
        if (!fileDirPath.exists()) {
            fileDirPath.mkdirs();
        }

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd");
        String fileNameByDate = simpleDateFormat.format(new Date());

        String uuid = UUID.randomUUID().toString();
        long currentTime = System.currentTimeMillis();
        String fileNameByUUIDAndTime = uuid + "_" + currentTime;

        String fileName = actorCate + "/" + id + "/" + fileNameByDate + "_" + fileNameByUUIDAndTime;
        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        fileName += ext;

        ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer);
        try {
            Thumbnails.of(inputStream).scale(1.0)
                    .toFile(fileDirPathString + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return fileName;
    }


    // 학생 재학상태/학년/학기/성적
    private void calcGrade(StudentDto studentDto) {
        int entranceYear = studentDto.getEntranceYear();
        int thisYear = LocalDate.now().getYear();

        int grade = thisYear - entranceYear + 1;
        if (grade > 4) {
            calcGraduateDate(studentDto);
            studentDto.setStatus("grad");
            grade = 4;
        } else {
            studentDto.setStatus("enrolled");
        }
        studentDto.setGrade(grade);
        memberAuthSqlMapper.updateStudentGradeAndStatus(studentDto);
    }

    // 학생 재학상태/학년/학기/성적
    private void calcGraduateDate(StudentDto studentDto) {
        int entranceYear = studentDto.getEntranceYear();
        int graduateYear = entranceYear + 4;
        LocalDate graduateDate = LocalDate.of(graduateYear, 2, 1);

        GraduatedDto graduatedDto = new GraduatedDto();
        graduatedDto.setStudentId(studentDto.getId());
        graduatedDto.setDate(graduateDate);

        memberAuthSqlMapper.insertGraduated(graduatedDto);
    }

    // 학생 재학상태/학년/학기/성적
    private void randomSemesterGPA(StudentDto studentDto) {
        int entranceYear = studentDto.getEntranceYear();
        int thisYear = LocalDate.now().getYear();
        int thisMonth = LocalDate.now().getMonth().getValue();

        int thisYearSemester = thisMonth > 7 ? 1 : 0;
        // 1학기 수료

        List<SemesterDto> semesterDtoList;
        if (studentDto.getStatus().equals("grad")) {
            semesterDtoList = memberAuthSqlMapper.selectSemesterListByCertainPeriod(
                    entranceYear, entranceYear + 3, 2);
        } else {
            if (thisYearSemester == 1) {
                semesterDtoList = memberAuthSqlMapper.selectSemesterListByCertainPeriod(
                        entranceYear, thisYear, 1
                );
            } else {
                semesterDtoList = memberAuthSqlMapper.selectSemesterListByCertainPeriod(
                        entranceYear, thisYear - 1, 2
                );
            }
        }

        for (SemesterDto semesterDto : semesterDtoList) {
            StudentEnrollSemester studentEnrollSemester = new StudentEnrollSemester();
            studentEnrollSemester.setSemesterId(semesterDto.getId());
            studentEnrollSemester.setStudentId(studentDto.getId());
            studentEnrollSemester.setCredit(18);
            studentEnrollSemester.setGpa(makeGPA());
            memberAuthSqlMapper.insertStDEnrollSemester(studentEnrollSemester);
        }
    }

    // 학생 재학상태/학년/학기/성적
    private double makeGPA() {
        Random rand = new Random();
        double mean = 3.2;
        double stdDev = 1.0;
        double min = 0.0;
        double max = 4.5;

        double value;
        while (true) {
            value = mean + stdDev * rand.nextGaussian();
            // 범위 내면 break
            if (value >= min && value <= max)
                break;
        }

        // 소수점 1자리로 반올림
        value = Math.round(value * 10) / 10.0;

        return value;
    }

}
