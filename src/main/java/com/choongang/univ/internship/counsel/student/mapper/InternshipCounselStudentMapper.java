package com.choongang.univ.internship.counsel.student.mapper;

import java.time.LocalDateTime;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.choongang.univ.internship.counsel.dto.InternshipCounselChangeReasonDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselDto;
import com.choongang.univ.internship.counsel.dto.InternshipCounselReviewDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.StudentDto;
import com.choongang.univ.portal.dto.StudentEnrollSemester;

@Mapper
public interface InternshipCounselStudentMapper {
 public void registerCounsel(InternshipCounselDto internshipCounselDto);
 public List<InternshipCounselDto> findCounselByStudentId(int studentId);
 public StudentDto findStudentDtoByStudentId(int studentId);
 public void updateCounsel(InternshipCounselDto internshipCounselDto);
 public void cancelCounsel(int counselId);
 public List<InternshipCounselDto> findWaitCounselByAdministratorId(int administratorId);
 public List<InternshipCounselDto> findSuccessCounselByAdministratorId(int administratorId);
 public Double findGpa(int studentId);
 public List<StudentDto> findallStudent();
 public List<InternshipCounselDto>findCounselByAdminId(int administratorId);
 public void registerReview(InternshipCounselReviewDto internshipCounselReviewDto);
 public InternshipCounselReviewDto findCounselReviewByCounselId(int counselId);
 public InternshipCounselDto selectCounsel(int counselId);
 public List<InternshipCounselDto> searchCounselByStudentId(@Param("studentId") int studentId,@Param("counselCategory") String counselCategory,@Param("process")String process,@Param("startTime")LocalDateTime startTime,@Param("endTime")LocalDateTime endTime);

 public DepartmentDto findpartmentByMajorId(int major);

 
}
