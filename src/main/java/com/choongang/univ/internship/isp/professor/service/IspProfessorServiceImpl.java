package com.choongang.univ.internship.isp.professor.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.dto.IspInternshipStudentDto;
import com.choongang.univ.internship.isp.dto.IspInternshipStudentScoreDto;
import com.choongang.univ.internship.isp.dto.IspProfessorStudentScoreDto;
import com.choongang.univ.internship.isp.dto.IspRecruitDto;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.StudentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.professor.mapper.IspProfessorSqlMapper;
import com.choongang.univ.portal.dto.ProfessorDto;

@Service
public class IspProfessorServiceImpl {
    @Autowired
    private IspProfessorSqlMapper ispProfessorSqlMapper;

    // 교수 목록 최신순으로 다 가져오기
    public List<ProfessorDto> getProfList(){
        return ispProfessorSqlMapper.getProfList();
    }

    // 본인에게 지정된 실습모집정보 확인(리스트)
    public List<Map<String, Object>> getMyRecruitList(int professorId){
        List<Map<String, Object>> list = new ArrayList<>();
        List<IspRecruitDto> recruitDtos = ispProfessorSqlMapper.getMyRecruitListByProfId(professorId);
        for(IspRecruitDto recruitDto : recruitDtos){
            Map<String, Object> map = new HashMap<>();
            IspRecruitDto ispRecruitDto = ispProfessorSqlMapper.getRecruitDtoByRecruitId(recruitDto.getId());
            map.put("ispRecruitDto", ispRecruitDto);

            InternshipExRelationDto internshipExRelationDto = ispProfessorSqlMapper.getExRelationDtoByRecruitId(recruitDto.getId());
            map.put("internshipExRelationDto", internshipExRelationDto);

            List<Map<String,Object>> studentMap = getStudentList(recruitDto.getId());
            map.put("studentMap", studentMap);

            List<Map<String,Object>> internList = getInternList(recruitDto.getId());
            map.put("internList", internList);

            list.add(map);
        }
        return list;
    }

    // 한 모집글에 신청한 학생 리스트
    public List<Map<String, Object>> getStudentList(int recruitId){
        List<Map<String, Object>> list = new ArrayList<>();
        List<StudentDto> studentDtos = ispProfessorSqlMapper.getStudentListByRecruitId(recruitId);
        for(StudentDto student : studentDtos){
            Map<String, Object> map = new HashMap<>();
            StudentDto studentDto = ispProfessorSqlMapper.getStudentDtoByStudentId(student.getId());
            map.put("studentDto", studentDto);

            DepartmentDto departmentDto = ispProfessorSqlMapper.getDepartmentDtoByStudentId(student.getId());
            map.put("departmentDto", departmentDto);

            list.add(map);
        }
        return list;
    }


    // //////////////////////////////////////// 학점 입력 //////////////////////////////////////////

    // 실습종료 모아보기
    // 본인에게 지정된 실습모집정보 확인(리스트)
    public List<Map<String, Object>> getMyRecruitListToFinish(int professorId){
        List<Map<String, Object>> list = new ArrayList<>();
        List<IspRecruitDto> recruitDtos = ispProfessorSqlMapper.getMyRecruitListToFinishByProfId(professorId);
        for(IspRecruitDto recruitDto : recruitDtos){
            Map<String, Object> map = new HashMap<>();
            IspRecruitDto ispRecruitDto = ispProfessorSqlMapper.getRecruitDtoByRecruitId(recruitDto.getId());
            map.put("ispRecruitDto", ispRecruitDto);

            InternshipExRelationDto internshipExRelationDto = ispProfessorSqlMapper.getExRelationDtoByRecruitId(recruitDto.getId());
            map.put("internshipExRelationDto", internshipExRelationDto);

            List<Map<String,Object>> studentMap = getStudentList(recruitDto.getId());
            map.put("studentMap", studentMap);

            List<Map<String,Object>> internList = getInternList(recruitDto.getId());
            map.put("internList", internList);

            list.add(map);
        }
        return list;
    }


    // 해당 실습에 실습생 리스트 가져오기
    public List<Map<String, Object>> getInternList(int recruitId){
        List<Map<String, Object>> list = new ArrayList<>();
        List<IspInternshipStudentDto> internList = ispProfessorSqlMapper.getInternListByRecruitId(recruitId);
        for(IspInternshipStudentDto intern : internList){
            Map<String, Object> map = new HashMap<>();
            StudentDto studentDto = ispProfessorSqlMapper.getStudentDtoByInternId(intern.getId());
            String department = ispProfessorSqlMapper.getDepartmentByInternId(intern.getId());
            IspInternshipStudentScoreDto internScore = ispProfessorSqlMapper.getInternStudentScoreByInternId(intern.getId());
            IspInternshipStudentDto internshipStudentDto = ispProfessorSqlMapper.getInternDtoByInternId(intern.getId());
            IspProfessorStudentScoreDto ispProfessorStudentScoreDto = ispProfessorSqlMapper.getStudentGradeByInternshipStudentIdAndRecruitId(intern.getId(), recruitId);
            map.put("studentDto", studentDto);
            map.put("department", department);
            map.put("internScoreDto", internScore);
            map.put("internshipStudentDto", internshipStudentDto);
            map.put("ispProfessorStudentScoreDto", ispProfessorStudentScoreDto);
            list.add(map);
        }
        return list;
    }

    // 점수 입력하기
    public void insertGrade (IspProfessorStudentScoreDto ispProfessorStudentScoreDto){
        ispProfessorSqlMapper.insertGrade(ispProfessorStudentScoreDto);
    }

}
