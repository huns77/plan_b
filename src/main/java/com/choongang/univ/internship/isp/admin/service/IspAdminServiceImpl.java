package com.choongang.univ.internship.isp.admin.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.choongang.univ.internship.isp.dto.IspApplicationDto;
import com.choongang.univ.internship.isp.dto.IspStudentApplicationDto;
import com.choongang.univ.internship.isp.exrelation.mapper.InternshipSqlMapper;
import com.choongang.univ.internship.isp.student.mapper.IspStudentSqlMapper;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.ProfessorDto;
import com.choongang.univ.portal.dto.StudentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.admin.mapper.IspAdminSqlMapper;
import com.choongang.univ.internship.isp.dto.InternshipExRelationDto;
import com.choongang.univ.internship.isp.dto.IspRecruitDto;

@Service
public class IspAdminServiceImpl {
    @Autowired
    private IspAdminSqlMapper ispAdminSqlMapper;
    @Autowired
    private InternshipSqlMapper internshipSqlMapper;
    @Autowired
    private IspStudentSqlMapper ispStudentSqlMapper;

    

    public List<InternshipExRelationDto> getExRelationInfoList(){
        return ispAdminSqlMapper.getExRelationInfoList();
    }

    // 실습대기중인 리스트
    public List<IspRecruitDto> getWaitingRequestsList(){
        return ispAdminSqlMapper.getWaitingRequestsList();
    }

    // 승인된 리스트
    public List<Map<String, Object>> getAgreeRequestsList(){
        List<Map<String, Object>> list = new ArrayList<>();
        List<IspRecruitDto> recruitDtos = ispAdminSqlMapper.getAgreeRequestsList();
        for(IspRecruitDto recruit : recruitDtos){
            Map<String, Object> map = new HashMap<>();
            List<Integer> applicationIds = ispAdminSqlMapper.getApplicationIdsByRecruitId(recruit.getId());
            map.put("applicationIds", applicationIds);

            IspRecruitDto ispRecruitDto = internshipSqlMapper.getRecruitInfoById(recruit.getId());
            map.put("ispRecruitDto", ispRecruitDto);
            list.add(map);
        }
        return list;
    }

    // 반려된 리스트
    public List<IspRecruitDto> getExceptRequestsList(){
        return ispAdminSqlMapper.getExceptRequestsList();
    }


    // 지도교수 선택 및 승인
    public void updateStateAndProf(int professorId, int recruitId){
        ispAdminSqlMapper.updateStateAndProfByRecruitId(professorId, recruitId);
    }

    // 실습모집글 상태변경
    public void changeRecruitState(String state, int recruitId){
        ispAdminSqlMapper.changeRecruitState(state, recruitId);
    }

    // 실습모집글 진행상태변경
    public void changeRecruitProgress(String progress, int recruitId){
        ispAdminSqlMapper.changeRecruitProgress(progress, recruitId);
    }

    // 모집글 승인 선택 시 지도교수 선택
    public void selectProfLeader(int professorId, int recruitId){
        ispAdminSqlMapper.selectProfLeader(professorId, recruitId);
    }



    // 지도교수 전공값 가져오기
    public List<DepartmentDto> getProfDepartmentDto(){
        return ispAdminSqlMapper.getProfDepartmentDto();
    }

    // 전공별 지도교수 리스트
    public List<ProfessorDto> getProfList(int departmentId){
        return ispAdminSqlMapper.getProfListByDepartmentId(departmentId);
    }








    // 한 실습글에서 신청한 학생정보 다담자
    public List<Map<String, Object>> applyStudentInfo(int recruitId){
        List<Map<String, Object>> list = new ArrayList<>();
        List<IspApplicationDto> ispApplicationDtos = ispAdminSqlMapper.getApplicationListByRecruitId(recruitId);
        for(IspApplicationDto application : ispApplicationDtos){
            Map<String, Object> map = new HashMap<>();
            StudentDto studentDto = ispAdminSqlMapper.getStudentDtoByApplicationId(application.getId());
            map.put("studentDto", studentDto);

            IspStudentApplicationDto ispStudentApplicationDto = ispAdminSqlMapper.getStudentApplicationDtoByApplicationId(application.getId());
            map.put("ispStudentApplicationDto", ispStudentApplicationDto);

            IspApplicationDto ispApplicationDto = ispAdminSqlMapper.getApplicationDtoByApplicationId(application.getId());
            map.put("ispApplicationDto", ispApplicationDto);

            // String major = internshipSqlMapper.getStudentDepartmentByStudentId(studentDto.getId(), recruitId);
            String major = ispAdminSqlMapper.getDepartmentNameByStudentId(studentDto.getId());

            

            map.put("major", major);

            list.add(map);
        }
        return list;
    }

    public void updateStudentSelection(long recruitId, List<Integer> applicationId) {
        // 실습글에 신청한 신청번호...
        List<Integer> allAppIds = ispAdminSqlMapper.getApplicationIdsByRecruitId(recruitId);

        for (int appId : allAppIds) {
            if (applicationId.contains(appId)) {
                // System.out.println(" 선발완료 처리: " + appId + " → " + updated); 
                ispAdminSqlMapper.updateApplicationStateToComplete(appId);
                
                // progress 상태 변경
                // internshipSqlMapper.changeRecruitProgressToCompleted(recruitId); 여기가 실습종료...로 바뀌는 구간 ㅠ
                StudentDto studentDto = ispAdminSqlMapper.getStudentDtoByApplicationId(appId);
                ispAdminSqlMapper.createInternshipStudentByRecruitIdAndStudentId(recruitId, studentDto.getId());
            } else {
                // System.out.println(" 신청중 처리: " + appId + " → " + updated);
                ispAdminSqlMapper.updateApplicationStateToWaiting(appId);

                // progress 상태 변경 > 실습예정
                // internshipSqlMapper.changeRecruitProgressToWaiting(recruitId);
                StudentDto studentDto = ispAdminSqlMapper.getStudentDtoByApplicationId(appId);
                ispAdminSqlMapper.createInternshipStudentByRecruitIdAndStudentId(recruitId, studentDto.getId());
                ispAdminSqlMapper.deleteInternshipStudentByRecruitIdAndStudentId(recruitId, studentDto.getId());
            }
        }
    }

    // 반려일 때 코멘트 기입
    public void inputRejectComment(String comment, int recruitId){
        ispAdminSqlMapper.updateToRejectComment(comment, recruitId);
    }



    // /////////////////////////////////////////// 실습 현황 체크 /////////////////////////////////////
    // 학생 리스트
    public List<Map<String, Object>> getStudentList(int recruitId){
        List<Map<String, Object>> list = new ArrayList<>();
        List<StudentDto> studentList = ispAdminSqlMapper.getStudentListByRecruitId(recruitId);
        for(StudentDto student : studentList){
            Map<String, Object> map = new HashMap<>();
            StudentDto studentDto = ispAdminSqlMapper.getStudentDtoByStudentId(student.getId());
            String major = ispAdminSqlMapper.getDepartmentNameByStudentId(student.getId());
            IspStudentApplicationDto ispStudentApplicationDto = ispAdminSqlMapper.getStudentApplicationDtoByStudentIdAndRecruitId(student.getId(), recruitId);
            map.put("studentDto", studentDto);
            map.put("major", major);
            map.put("applicationDto", ispStudentApplicationDto);
            list.add(map);
        }
        return list;
    }

    // 오프캔버스 신청서 띄우기 용
    public IspStudentApplicationDto getStudentApplicationDto(int id){
        return ispAdminSqlMapper.getStudentApplicationDtoById(id);
    }


    // 전체 실습리스트
    public List<Map<String, Object>> allRecruit (){
        List<Map<String, Object>> list = new ArrayList<>();
        List<IspRecruitDto> recruitList = ispAdminSqlMapper.getRecruitList();
        for(IspRecruitDto recruit : recruitList){
            Map<String, Object> map = new HashMap<>();
            IspRecruitDto ispRecruitDto = ispAdminSqlMapper.getRecruitDtoById(recruit.getId());
            InternshipExRelationDto internshipExRelationDto = internshipSqlMapper.getExRelationInfoById(recruit.getExRelationId());
            map.put("exRelationId", ispRecruitDto.getExRelationId()); // ✅ 추가
            map.put("ispRecruitDto", ispRecruitDto);
            map.put("internshipExRelationDto", internshipExRelationDto);
            list.add(map);
        }
        return list;
    }



}
