package com.choongang.univ.internship.isp.student.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.choongang.univ.internship.isp.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.isp.student.mapper.IspApplicationSqlMapper;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class IspApplicationServiceImpl {
    @Autowired
    private IspApplicationSqlMapper ispApplicationSqlMapper;
    @Autowired
    private IspStudentServiceImpl ispStudentService;
    @Autowired
    private OpenAiService openAiService;

    // 신청서 저장(통합)
    public void createApplicationAllData(
        IspStudentApplicationDto ispStudentApplicationDto,
        List<IspCertificationDto> ispCertificationDtos,
        List<IspLanguageDto> ispLanguageDtos
    ){

        // 기본 신청서
        ispApplicationSqlMapper.createStudentApplication(ispStudentApplicationDto);
        int studentApplicationId = ispStudentApplicationDto.getId();

        // 자격증 저장
        if(ispCertificationDtos != null){
            for(IspCertificationDto certi : ispCertificationDtos){
                certi.setStudentApplicationId(studentApplicationId);
                ispApplicationSqlMapper.createCertification(certi);
            }
        }


        // 어학 저장
        if(ispLanguageDtos != null){
            for(IspLanguageDto lang : ispLanguageDtos){
                lang.setStudentApplicationId(studentApplicationId);
                ispApplicationSqlMapper.createLanguage(lang);
            }
        }


    }


    // 신청서 수정
    public void updateStudentApplicationAllData(
        int studentApplicationId,
        IspStudentApplicationDto ispStudentApplicationDto,
        List<IspCertificationDto> ispCertificationDtos,
        List<IspLanguageDto> ispLanguageDtos
    ){
        
        // 기본 신청서 정보 업데이트
        ispApplicationSqlMapper.updateStudentApplicationByStudentApplicationId(ispStudentApplicationDto);

        // 기존 자격/어학정보 삭제
        ispApplicationSqlMapper.deleteCertiByStudentApplicationId(studentApplicationId);
        ispApplicationSqlMapper.deleteLangByStudentApplicationId(studentApplicationId);

        // 자격/어학정보 새로 생성
        if(ispCertificationDtos != null){
            for(IspCertificationDto certi : ispCertificationDtos){
                certi.setStudentApplicationId(studentApplicationId);
                ispApplicationSqlMapper.createCertification(certi);
            }
        }

        if(ispLanguageDtos != null){
            for(IspLanguageDto lang : ispLanguageDtos){
                lang.setStudentApplicationId(studentApplicationId);
                ispApplicationSqlMapper.createLanguage(lang);
            }
        }

    }






    // 학생 전공 가져오기
    public String getStudentMajor(int id){
        return ispApplicationSqlMapper.getStudentMajorById(id);
        
    }

    // 본인 신청서 리스트 가져오기
    public List<IspStudentApplicationDto> myApplicationList(int studentId){
        return ispApplicationSqlMapper.getMyApplicationList(studentId);
    }

    // 본인 신청서 개수세기
    public int myApplicationCount(int studentId){
        return ispApplicationSqlMapper.getMyApplicationCount(studentId);
    }

    // 해당 신청서로 몇군데 지원했는지 개수
    public int applicationSupportCount(int studentApplicationId){
        return ispApplicationSqlMapper.getApplicationSupportCount(studentApplicationId);
    }

    // 신청서로 실습신청
    public void applyToInternship(int recruitId, int studentApplicationId){
        ispApplicationSqlMapper.applyToInternship(recruitId, studentApplicationId);
    }

    // 한번에!!! //////
    // 학생아이디로 신청 정보. 그에 대한 모집공고, 신청서 정보
    public List<Map<String, Object>> getMyApplyListInfo(int studentId){
        List<Map<String, Object>> list = new ArrayList<>();
        List<IspApplicationDto> applyStateList = ispApplicationSqlMapper.getMyApplyListStateByStudentId(studentId);
        for(IspApplicationDto applyInfo : applyStateList){
            Map<String, Object> map = new HashMap<>();
            // 신청상태 정보
            IspApplicationDto ispApplicationDto = ispApplicationSqlMapper.getApplicationInfoByApplicationId(applyInfo.getId());
            map.put("ispApplicationDto", ispApplicationDto);

            // 모집글 정보
            IspRecruitDto ispRecruitDto = ispApplicationSqlMapper.getRecruitInfoByApplicationId(applyInfo.getId());
            map.put("ispRecruitDto", ispRecruitDto);

            // 학생신청서 정보
            IspStudentApplicationDto ispStudentApplicationDto = ispApplicationSqlMapper.getStudentApplicationInfoByStudentApplicationId(applyInfo.getStudentApplicationId());
            map.put("ispStudentApplicationDto", ispStudentApplicationDto);

            // 만족도 평가 여부
            int count = ispStudentService.getInternshipEvaluationCount(studentId, ispRecruitDto.getId());
            map.put("count", count);

            list.add(map);
        }
        return list;
    }
    // 한번에!!! 끝 //////

    // 신청서 정보들 담아오기
    public List<Map<String, Object>> getStudentApplicationInfoAllData(int studentApplicationId){
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> map = new HashMap<>();
        IspStudentApplicationDto ispStudentApplicationDto = ispApplicationSqlMapper.getStudentApplicationInfoByStudentApplicationId(studentApplicationId);
        List<IspCertificationDto> certificationList = ispApplicationSqlMapper.getCertificationListByStudentApplicationId(studentApplicationId);
        List<IspLanguageDto> languageList = ispApplicationSqlMapper.getLanguageListByStudentApplicationId(studentApplicationId);

        map.put("ispStudentApplicationDto", ispStudentApplicationDto);
        map.put("certificationList", certificationList);
        map.put("languageList", languageList);

        list.add(map);
        
        return list;
    }




    // 중복신청 방지
    public int countApplications(int studentId, int recruitId){
        return ispApplicationSqlMapper.countApplicationsByStudentIdAndRecruitId(studentId, recruitId);
    }

    // 신청서 삭제
    public void deleteStudentApplication(int studentApplicationId){
        ispApplicationSqlMapper.deleteStudentApplicationByStudentApplicationId(studentApplicationId);
    }






    // 실습신청취소
    public void cancelApplication(int applicationId){
        ispApplicationSqlMapper.deleteApplicationByApplicationId(applicationId);
    }

    // 실습신청했는지 여부
    public int isItApplyRecruit(int recruitId, int studentId){
        return ispApplicationSqlMapper.isItApplyRecruitByRecruitIdAndStudentId(recruitId, studentId);
    }







    // //////////////// AI ///////////////////////////////
    


    public String summarizeByRecruitId(int recruitId) {
        String description = ispApplicationSqlMapper.getDescriptionByRecruitId(recruitId);
    System.out.println("===========================");
    System.out.println("recruitId = " + recruitId);
    System.out.println("description = " + description);
    System.out.println("===========================");
        if (description == null || description.isBlank()) {
            return "모집요강이 존재하지 않습니다.";
        }
        return openAiService.summarizeInternship(description);
    }






}
