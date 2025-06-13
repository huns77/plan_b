package com.choongang.univ.internship.isp.student.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.choongang.univ.internship.isp.dto.IspApplicationDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.admin.mapper.IspAdminSqlMapper;
import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.dto.IspRecruitDto;
import com.choongang.univ.internship.isp.dto.IspStudentApplicationDto;
import com.choongang.univ.internship.isp.student.mapper.IspStudentSqlMapper;
import com.choongang.univ.portal.dto.ProfessorDto;

@Service
public class IspStudentServiceImpl {
    @Autowired
    private IspAdminSqlMapper ispAdminSqlMapper;
    @Autowired
    private IspStudentSqlMapper ispStudentSqlMapper;


    // 승인된 (노출될) 현장실습목록 정보다발
    public List<Map<String, Object>> getAgreeRecruitAllData(){
        List<Map<String, Object>> list = new ArrayList<>();
        List<IspRecruitDto> recruit = ispAdminSqlMapper.getAgreeRequestsList();
        for (IspRecruitDto dto : recruit){
            Map<String, Object> map = new HashMap<>();

            IspRecruitDto ispRecruitDto = ispStudentSqlMapper.getRecruitInfoById(dto.getId());
            ProfessorDto professorDto = ispStudentSqlMapper.getProfInfoById(ispRecruitDto.getProfessorId());
            InternshipExRelationDto internshipExRelationDto = ispStudentSqlMapper.getExRelationInfoById(ispRecruitDto.getExRelationId());
            
            map.put("ispRecruitDto", ispRecruitDto);
            map.put("professorDto", professorDto);
            map.put("exRelationDto", internshipExRelationDto);
            
            list.add(map);
        }
        return list;
    }

    // 학생 신청서 리스트 가져오기
    public List<IspStudentApplicationDto> getMyApplicationList(int id){
        List<IspStudentApplicationDto> list =  ispStudentSqlMapper.getMyApplicationListById(id);
        return list;
    }

}
