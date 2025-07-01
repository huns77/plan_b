package com.choongang.univ.internship.isp.exrelation.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.choongang.univ.internship.isp.dto.*;
import com.choongang.univ.internship.isp.student.mapper.IspApplicationSqlMapper;
import com.choongang.univ.internship.isp.student.service.IspApplicationServiceImpl;
import com.choongang.univ.internship.isp.student.service.IspStudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.exrelation.mapper.InternshipSqlMapper;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.ProfessorDto;
import com.choongang.univ.portal.dto.StudentDto;

@Service
public class InternshipServiceImpl {
    @Autowired
    private InternshipSqlMapper internshipSqlMapper;
    @Autowired
    private IspApplicationSqlMapper ispApplicationSqlMapper;

    // 실습모집글 등록
    public void createRecruit(IspRecruitDto ispRecruitDto){
        internshipSqlMapper.createRecruitInfo(ispRecruitDto);
    }

    // 전공 리스트 가져오기
    public List<String> departmentNameList(){
        return internshipSqlMapper.getDepartmentNameList();
    }

    // 실습모집글 수정
    public void updateRecruit(IspRecruitDto ispRecruitDto){
//        if(ispRecruitDto.getState().contains("반려")){
//            ispRecruitDto.setState("승인대기");
//        }
        internshipSqlMapper.updateRecruitInfo(ispRecruitDto);
    }

    // 실습모집글 리스트 불러오기 (교수까지)
    public List<Map<String, Object>> getMyRecruit(int exRelationId){
        List<Map<String, Object>> list = new ArrayList<>();
        List<IspRecruitDto> recruitList = internshipSqlMapper.getMyRecruitByExRelationId(exRelationId);
        for(IspRecruitDto recruit : recruitList){
            Map<String, Object> map = new HashMap<>();
            IspRecruitDto ispRecruitDto = internshipSqlMapper.getRecruitInfoById(recruit.getId());
            ProfessorDto professorDto = internshipSqlMapper.getProfessorDtoByRecruitId(recruit.getId());
            String department = internshipSqlMapper.getProfessorDepartmentByRecruitId(recruit.getId());
            List<StudentDto> studentList = internshipSqlMapper.getInternshipStudentListByRecruitId(recruit.getId());
            int applyCount = internshipSqlMapper.getRecruitPeopleByRecruitId(recruit.getId());
            map.put("studentList", studentList);
            map.put("ispRecruitDto", ispRecruitDto);
            map.put("professorDto", professorDto);
            map.put("department", department);
            map.put("applyCount", applyCount);
            list.add(map);
        }
        return list;
    }

    // 실습모집글 리스트 불러오기
    public List<IspRecruitDto> getMyRecruitInfo(int exRelationId){
        return internshipSqlMapper.getMyRecruitByExRelationId(exRelationId);
    }

    // 아이디로 실습글 정보 가져오기
    public IspRecruitDto getRecruitInfo(int id){
        return internshipSqlMapper.getRecruitInfoById(id);
    }

    // 아이디로 기관정보 가져오기
    public InternshipExRelationDto getExRelationInfo(int exRelationId){
        return internshipSqlMapper. getExRelationInfoById(exRelationId);
    }

    // recruitId로 기관정보랑 학생정보 가져오기
    public List<Map<String, Object>> getRecruitDtoAndStudentList(int recruitId){
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> map = new HashMap<>();
        IspRecruitDto ispRecruitDto = internshipSqlMapper.getRecruitInfoById(recruitId);
        List<StudentDto> studentDtos = internshipSqlMapper.getInternshipStudentListByRecruitId(recruitId);
        InternshipExRelationDto internshipExRelationDto = internshipSqlMapper.getExRelationInfoById(ispRecruitDto.getExRelationId());
        // String department = internshipSqlMapper.getStudentDepartmentByStudentId(recruitId)
        // internshipSqlMapper.getStudentDepartmentByStudentId(recruitId, recruitId)

        map.put("ispRecruitDto", ispRecruitDto);
        map.put("studentList", studentDtos);
        map.put("internshipExRelationDto", internshipExRelationDto);
        list.add(map);
        return list;
    }

    // 전공때문에 다시한다ㅠ
    public List<Map<String,Object>> getStudentListAndDepartmentDto(int recruit){
        List<Map<String, Object>> list = new ArrayList<>();
        List<StudentDto> studentDtos = internshipSqlMapper.getInternshipStudentListByRecruitId(recruit);
        for(StudentDto student : studentDtos){
            Map<String, Object> map = new HashMap<>();
            StudentDto studentDto = internshipSqlMapper.getStudentDtoByStudentId(student.getId());
            String major = internshipSqlMapper.getStudentDepartmentByStudentId(student.getId(), recruit);
            map.put("studentDto", studentDto);
            map.put("major", major);
            list.add(map);
        }
        return list;
    }


    // 어떤 실습의 어떤 실습생에게 점수를 줬는지
    public IspInternshipStudentScoreDto inputInternshipStudentScore(int recruitId, int studentId){
        return internshipSqlMapper.getIspInternshipStudentScoreByRecruitIdAndStudentId(recruitId, studentId);
    }

    // 실습업체에서 실습생 점수주기
    public void inputInternScore(int internshipStudentId, int score){
        internshipSqlMapper.inputInternshipStudentScoreByInternshipStudentIdAndScore(internshipStudentId, score);
    }

    // 실습번호와 학생 아이디로 인턴dto
    public IspInternshipStudentDto internInfo(int studentId, int recruitId){
        return internshipSqlMapper.getInternByStudentIdAndRecruitId(studentId, recruitId);
    }

    // 점수줬는지 확인
    public int isItScore(int recruitId, int studentId){
        return internshipSqlMapper.IsInputScoreByRecruitIdAndStudentId(recruitId, studentId);
    }



    // /////////////////////////////////////////////////////////// 만족도 평가 //////////////////////////////////////////////////////////////////////
    // 만족도 평가 리스트 가져오기
    public List<Map<String, Object>> getMyScoreList(int exRelationId){
        List<Map<String, Object>> list = new ArrayList<>();
        List<IspRecruitDto> recruitList = internshipSqlMapper.getMyRecruitListByExRelationId(exRelationId);
        for(IspRecruitDto recruit : recruitList){
            Map<String, Object> map = new HashMap<>();
            IspRecruitDto ispRecruitDto = internshipSqlMapper.getRecruitInfoById(recruit.getId());
            int internCount = internshipSqlMapper.getRecruitPeopleByRecruitId(recruit.getId());
            Integer scoreAvg = internshipSqlMapper.getRecruitAvgScoreByExRelationIdAndRecruitId(exRelationId, recruit.getId());
            ProfessorDto professorDto = internshipSqlMapper.getProfessorDtoByRecruitId(recruit.getId());
            String department = internshipSqlMapper.getProfessorDepartmentByRecruitId(recruit.getId());
            Boolean evaluationCheck = internshipSqlMapper.checkedHasEvaluationByExRelationIdAndRecruitId(exRelationId, recruit.getId());

            map.put("ispRecruitDto", ispRecruitDto);
            map.put("internCount", internCount);
            map.put("scoreAvg", scoreAvg);
            map.put("professorDto", professorDto);
            map.put("department", department);
            map.put("evaluationCheck", evaluationCheck);
            list.add(map);
        }
        return list;
    }





    // ////////////////////////////////////////// 학생 신청서보기 /////////////////////////////////////////////
    public IspStudentApplicationDto getStudentApplicationInfo(int recruitId, int studentId){
        return internshipSqlMapper.getStudentApplicationInfoByRecruitIdAndStudentId(recruitId, studentId);
    }
    public  StudentDto getStudentInfo(int studentId){
        return internshipSqlMapper.getStudentDtoByStudentId(studentId);
    }
    public Map<String, Object> getStudentApplication(int recruitId, int studentId){
        Map<String, Object> map = new HashMap<>();
        IspStudentApplicationDto ispStudentApplicationDto = internshipSqlMapper.getStudentApplicationInfoByRecruitIdAndStudentId(recruitId, studentId);
        List<IspLanguageDto> ispLanguageDtos = ispApplicationSqlMapper.getLanguageListByStudentApplicationId(ispStudentApplicationDto.getId());
        List<IspCertificationDto> ispCertificationDtos = ispApplicationSqlMapper.getCertificationListByStudentApplicationId(ispStudentApplicationDto.getId());

        map.put("ispStudentApplicationDto", ispStudentApplicationDto);
        map.put("ispLanguageDtos", ispLanguageDtos);
        map.put("ispCertificationDtos", ispCertificationDtos);

        return map;
    }


    // /////////////////////////////////////////// 실습 진행상태 변경 ///////////////////////////////////////////////
    // 실습 진행중으로
    public void updateProgress(int recruitId){
        internshipSqlMapper.updateProgressByRecruitId(recruitId);
        internshipSqlMapper.updateApplicationStateRetiredByRecruitId(recruitId);
        internshipSqlMapper.updateApplicationStateOnGoingByRecruitId(recruitId);
    }

    // 실습 종료
    public void updateProgressToFinish(int recruitId){
        internshipSqlMapper.updateProgressFinishByRecruitId(recruitId);
        internshipSqlMapper.updateApplicationStateFinishByRecruitId(recruitId);
    }










}
