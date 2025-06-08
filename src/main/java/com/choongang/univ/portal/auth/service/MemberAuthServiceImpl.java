package com.choongang.univ.portal.auth.service;

import com.choongang.univ.portal.auth.mapper.MemberAuthSqlMapper;
import com.choongang.univ.portal.dto.*;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class MemberAuthServiceImpl implements MemberAuthService {

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    private final MemberAuthSqlMapper memberAuthSqlMapper;



//    @Override
//    public List<DepartmentDto> getDepartmentList() {
//        return memberAuthSqlMapper.selectDepartmentList();
//    }
//
//    @Override
//    public void registerProf(ProfessorDto professorDto) {
//        MultipartFile multipartFile = professorDto.getIdPhotoFile();
//        String IdPhotoLoc = "";
//        try {
//            IdPhotoLoc = makePhotoLocation(multipartFile.getBytes(), multipartFile.getOriginalFilename(), professorDto.getProfessorId(), "prof");
//        } catch (IOException e) {
//            e.fillInStackTrace();
//        }
//        professorDto.setIdPhotoLoc(IdPhotoLoc);
//
//        memberAuthSqlMapper.insertProf(professorDto);
//    }

//    @Override
//    public ProfessorDto validateProfIdDuplicate(ProfessorDto professorDto) {
//        return memberAuthSqlMapper.findProfIdByAdminId(professorDto);
//    }

    @Override
    public ExRelationDto loginExRelation(ExRelationDto exRelationDto) {
        return memberAuthSqlMapper.findExRelationDtoForLogin(exRelationDto);
    }


//    @Override
//    public StudentDto validateStdIdDuplicate(StudentDto studentDto) {
//        return memberAuthSqlMapper.findStudentDtoByAdminId(studentDto);
//    }
//
//    @Override
//    public void registerStd(StudentDto studentDto) {
//        MultipartFile multipartFile = studentDto.getIdPhotoFile();
//        String IdPhotoLoc = "";
//        try {
//            IdPhotoLoc = makePhotoLocation(multipartFile.getBytes(), multipartFile.getOriginalFilename(), studentDto.getStudentId(), "std");
//        } catch (IOException e) {
//            e.fillInStackTrace();
//        }
//        studentDto.setIdPhotoLoc(IdPhotoLoc);
//
//        memberAuthSqlMapper.insertStudent(studentDto);
//        calcGrade(studentDto);
//        randomSemesterGPA(studentDto);
//    }

    @Override
    public StudentDto loginStdDto(StudentDto studentDto) {
        System.out.println("studentDto = " + studentDto);
        studentDto = memberAuthSqlMapper.findStudentDtoForLogin(studentDto);
        System.out.println("studentDto = " + studentDto);
        return studentDto;
    }

//    @Override
//    public AdminDto validateAdminIdDuplicate(AdminDto adminDto) {
//        return memberAuthSqlMapper.findAdminDtoByAdminId(adminDto);
//    }

//    @Override
//    public void registerAdmin(AdminDto adminDto) {
//        MultipartFile multipartFile = adminDto.getIdPhotoFile();
//        String IdPhotoLoc = "";
//        try {
//            IdPhotoLoc = makePhotoLocation(multipartFile.getBytes(), multipartFile.getOriginalFilename(), adminDto.getAdminId(), "admin");
//        } catch (IOException e) {
//            e.fillInStackTrace();
//        }
//        adminDto.setIdPhotoLoc(IdPhotoLoc);
//
//        memberAuthSqlMapper.insertAdmin(adminDto);
//    }

    @Override
    public AdminDto loginAdmin(AdminDto adminDto) {
        return memberAuthSqlMapper.findAdminDtoForLogin(adminDto);
    }
//
//    private String makePhotoLocation(byte[] buffer, String originalFilename, String id, String actorCate) {
//
//        String fileDirPathString = fileRootPath + "/" + actorCate + "/" + id + "/";
//
//        File fileDirPath = new File(fileDirPathString);
//        if (!fileDirPath.exists()) {
//            fileDirPath.mkdirs();
//        }
//
//        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd");
//        String fileNameByDate = simpleDateFormat.format(new Date());
//
//        String uuid = UUID.randomUUID().toString();
//        long currentTime = System.currentTimeMillis();
//        String fileNameByUUIDAndTime = uuid + "_" + currentTime;
//
//        String fileName = fileNameByDate + "_" + fileNameByUUIDAndTime;
//        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
//        fileName += ext;
//
//        ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer);
//        try {
//            Thumbnails.of(inputStream).scale(1.0)
//                    .toFile(fileDirPathString + fileName);
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//        return fileName;
//    }
//
//    private void calcGrade(StudentDto studentDto) {
//        int entranceYear = studentDto.getEntranceYear();
//        int thisYear = LocalDate.now().getYear();
//
//        int grade = thisYear - entranceYear + 1;
//        if (grade > 4) {
//            calcGraduateDate(studentDto);
//            studentDto.setStatus("grad");
//            grade = 4;
//        } else {
//            studentDto.setStatus("enrolled");
//        }
//        studentDto.setGrade(grade);
//        memberAuthSqlMapper.updateStudent(studentDto);
//    }
//
//    private void calcGraduateDate(StudentDto studentDto) {
//        int entranceYear = studentDto.getEntranceYear();
//        int graduateYear = entranceYear + 4;
//        LocalDate graduateDate = LocalDate.of(graduateYear, 2, 1);
//
//        GraduatedDto graduatedDto = new GraduatedDto();
//        graduatedDto.setStudentId(studentDto.getId());
//        graduatedDto.setDate(graduateDate);
//
//        memberAuthSqlMapper.insertGraduated(graduatedDto);
//    }
//
//    private void randomSemesterGPA(StudentDto studentDto) {
//        int entranceYear = studentDto.getEntranceYear();
//        int thisYear = LocalDate.now().getYear();
//        int thisMonth = LocalDate.now().getMonth().getValue();
//
//        int thisYearSemester = thisMonth > 7 ? 1 : 0;
//        // 1학기 수료
//
//        List<SemesterDto> semesterDtoList;
//        if (studentDto.getStatus().equals("grad")) {
//            semesterDtoList = memberAuthSqlMapper.selectSemesterListByCertainPeriod(
//                    entranceYear, entranceYear + 3, 2);
//        } else {
//            if (thisYearSemester == 1) {
//                semesterDtoList = memberAuthSqlMapper.selectSemesterListByCertainPeriod(
//                        entranceYear, thisYear, 1
//                );
//            } else {
//                semesterDtoList = memberAuthSqlMapper.selectSemesterListByCertainPeriod(
//                        entranceYear, thisYear - 1, 2
//                );
//            }
//        }
//
//        for (SemesterDto semesterDto : semesterDtoList) {
//            StudentEnrollSemester studentEnrollSemester = new StudentEnrollSemester();
//            studentEnrollSemester.setSemesterId(semesterDto.getId());
//            studentEnrollSemester.setStudentId(studentDto.getId());
//            studentEnrollSemester.setCredit(18);
//            studentEnrollSemester.setGpa(makeGPA());
//            memberAuthSqlMapper.insertStDEnrollSemester(studentEnrollSemester);
//        }
//    }
//
//    private double makeGPA() {
//        Random rand = new Random();
//        double mean = 3.2;
//        double stdDev = 1.0; // 표준편차 조절: 분포의 퍼짐 정도, 0.8~1.2 정도로 조절 가능
//        double min = 0.0;
//        double max = 4.5;
//
//        double value;
//        while (true) {
//            // 정규분포 난수 생성
//            value = mean + stdDev * rand.nextGaussian();
//            // 범위 내면 break
//            if (value >= min && value <= max)
//                break;
//            // 아니면 다시 추출(재시도)
//        }
//        // 소수점 1자리로 반올림
//        value = Math.round(value * 10) / 10.0;
//
//        return value;
//    }
}

