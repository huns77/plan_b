package com.choongang.univ.job.program.dto;

import lombok.Data;

@Data
public class JobProgramAttendanceDetailDto {

    // 프로그램 & 회차 정보
    private int programId;                    // 프로그램 번호
    private int dailyLectureId;               // 회차 계획 번호 (job_program_daily_lecture_plan PK)
    private int lectureRound;                 // 회차 번호
    private String attendanceDate;                 // 해당 날짜 (DATE)

    private String detailLectureTitle;        // 강의 제목
    private String detailLectureDescription;  // 강의 설명

    // 학생 정보
    private int studentId;                    // 학생 번호
    private String studentName;               // 학생 이름 (student 테이블 name 컬럼)
    private String studentNo;                 // 학번 (student.student_number 또는 student_id)
    private String departmentName;            // 학과 이름 (department.department_name)

    // 출석 정보
    private String statusCode;                // 출석 상태 코드 (Y/N/L 등)
    private String statusName;                // 출석 상태 이름 (출석, 결석, 지각 등)
    private String attendanceNote;            // 출석 비고

    // 수료/출석률 정보 (계산용)
    private String isAbsent;                  // 계산된 결석 여부
    private int attendanceRate;               // 계산된 출석률 (ex. 80)
    private String isCompleted;               // 계산된 수료 여부 ('Y' = 수료, 'N' = 미수료)

}
