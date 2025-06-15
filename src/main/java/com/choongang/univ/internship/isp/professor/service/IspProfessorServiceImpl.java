package com.choongang.univ.internship.isp.professor.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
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

}
