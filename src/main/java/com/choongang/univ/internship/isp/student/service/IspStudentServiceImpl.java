package com.choongang.univ.internship.isp.student.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.choongang.univ.internship.isp.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.admin.mapper.IspAdminSqlMapper;
import com.choongang.univ.internship.isp.student.mapper.IspApplicationSqlMapper;
import com.choongang.univ.internship.isp.student.mapper.IspStudentSqlMapper;
import com.choongang.univ.portal.dto.ProfessorDto;

@Service
public class IspStudentServiceImpl {
    @Autowired
    private IspAdminSqlMapper ispAdminSqlMapper;
    @Autowired
    private IspStudentSqlMapper ispStudentSqlMapper;
    @Autowired
    private IspApplicationSqlMapper ispApplicationSqlMapper;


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

    // 만족도 평가 입력하기
    public void createInternshipEvaluation(int studentId, int recruitId, int score){
        IspInternshipStudentDto ispInternshipStudentDto = ispStudentSqlMapper.getInternshipStudentDtoByStudentIdAndRecruitId(studentId, recruitId);
        ispStudentSqlMapper.createInternshipEvaluationByInternshipStudentIdAndScore(ispInternshipStudentDto.getId(), score);
    }

    // 만족도 평가 입력시 재전송 방지
    public int getInternshipEvaluationCount(int studentId, int recruitId){
        return ispStudentSqlMapper.getInternshipEvaluationByStudentIdAndRecruitId(studentId, recruitId);
    }

    // ///////////////////////////////////////// 검색을 위해 ////////////////////////////////////////////////////////////
    // 승인된 리스트랑 정보 이것저것
    public List<Map<String, Object>> getAllRecruitListForSearch(String searchiOption, String searchWord, int page, int studentId){
        List<Map<String, Object>> list = new ArrayList<>();
        List<IspRecruitDto> recruitList = ispStudentSqlMapper.getAllRecruitListForSearch(searchiOption, searchWord, page);
        for(IspRecruitDto recruit : recruitList){
            Map<String, Object> map = new HashMap<>();
            IspRecruitDto ispRecruitDto = ispStudentSqlMapper.getRecruitInfoById(recruit.getId());
            ProfessorDto professorDto = ispStudentSqlMapper.getProfInfoById(ispRecruitDto.getProfessorId());
            InternshipExRelationDto internshipExRelationDto = ispStudentSqlMapper.getExRelationInfoById(ispRecruitDto.getExRelationId());
            int count = ispApplicationSqlMapper.isItApplyRecruitByRecruitIdAndStudentId(recruit.getId(), studentId);
            
            map.put("ispRecruitDto", ispRecruitDto);
            map.put("professorDto", professorDto);
            map.put("exRelationDto", internshipExRelationDto);
            map.put("count", count);
            list.add(map);
        }
        return list;
    }

    // 페이징을 위해
    public int getArticleTotalCount(String searchOption, String searchWord){
        return ispStudentSqlMapper.countArticle(searchOption, searchWord);
    }
    



    // ////////////////////////////////////////// 학점 ///////////////////////////////////////

    // 학점페이지에서 정보 다 담아오기
    public List<Map<String, Object>> getMyGradeInfo(int studentId){
        List<Map<String, Object>> list = new ArrayList<>();
        List<IspRecruitDto> recruitList = ispStudentSqlMapper.getMyInternshipList(studentId);
        for(IspRecruitDto recruit : recruitList){
            Map<String, Object> map = new HashMap<>();

            IspRecruitDto ispRecruitDto = ispStudentSqlMapper.getRecruitDtoByRecruitId(recruit.getId());
            InternshipExRelationDto internshipExRelationDto = ispStudentSqlMapper.getExRelationDtoByRecruitId(recruit.getId());
            ProfessorDto professorDto = ispStudentSqlMapper.getProfDtoByRecruitId(recruit.getId());
            String department = ispStudentSqlMapper.getProfMajorByRecruitId(recruit.getId());
            IspInternshipStudentDto ispInternshipStudentDto = ispStudentSqlMapper.getInternshipStudentDtoByStudentIdAndRecruitId(studentId, recruit.getId());
            IspProfessorStudentScoreDto ispProfessorStudentScoreDto = ispStudentSqlMapper.getGradeByRecruitId(recruit.getId(), ispInternshipStudentDto.getId());

            System.out.println(recruit.getId());
            System.out.println(ispRecruitDto.getId());
            int count = ispApplicationSqlMapper.isItEvaluationByRecruitIdAndStudentId(ispRecruitDto.getId(), studentId);
            map.put("count", count);
            System.out.println(count);
            System.out.println(studentId);

            map.put("ispRecruitDto", ispRecruitDto);
            map.put("internshipExRelationDto", internshipExRelationDto);
            map.put("professorDto", professorDto);
            map.put("department", department);
            map.put("ispProfessorStudentScoreDto", ispProfessorStudentScoreDto);
            
            list.add(map);
        }
        return list;
    }

    // 년도필터를 위한 년도추출
    public List<Integer> recruitEndYear (int studentId){
        return ispStudentSqlMapper.getAllRecruitEndYear(studentId);
    }

    // 실습글마다 종료년도
    // 학점페이지에서 정보 다 담아오기
    public List<Map<String, Object>> getMyGradeInfoToFilter(int studentId, int year){
        List<Map<String, Object>> list = new ArrayList<>();
        List<IspRecruitDto> recruitList = ispStudentSqlMapper.getRecruitEndYearByYearAndStudentId(studentId, year);
        for(IspRecruitDto recruit : recruitList){
            Map<String, Object> map = new HashMap<>();

            IspRecruitDto ispRecruitDto = ispStudentSqlMapper.getRecruitDtoByRecruitId(recruit.getId());
            InternshipExRelationDto internshipExRelationDto = ispStudentSqlMapper.getExRelationDtoByRecruitId(recruit.getId());
            ProfessorDto professorDto = ispStudentSqlMapper.getProfDtoByRecruitId(recruit.getId());
            String department = ispStudentSqlMapper.getProfMajorByRecruitId(recruit.getId());

            IspInternshipStudentDto ispInternshipStudentDto = ispStudentSqlMapper.getInternshipStudentDtoByStudentIdAndRecruitId(studentId, recruit.getId());
            IspProfessorStudentScoreDto ispProfessorStudentScoreDto = ispStudentSqlMapper.getGradeByRecruitId(recruit.getId(),ispInternshipStudentDto.getId());

            map.put("ispRecruitDto", ispRecruitDto);
            map.put("internshipExRelationDto", internshipExRelationDto);
            map.put("professorDto", professorDto);
            map.put("department", department);
            map.put("ispProfessorStudentScoreDto", ispProfessorStudentScoreDto);
            
            list.add(map);
        }
        return list;
    }















}
