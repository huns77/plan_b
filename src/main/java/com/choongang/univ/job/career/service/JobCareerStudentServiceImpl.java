package com.choongang.univ.job.career.service;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.job.career.dto.JobCareerResumeDto;
import com.choongang.univ.job.career.mapper.JobCareerStudentMapper;
import com.choongang.univ.portal.dto.StudentDto;

@Service
public class JobCareerStudentServiceImpl {
    @Autowired
    private JobCareerStudentMapper jobCareerStudentMapper;

    public void registerResume(JobCareerResumeDto jobCareerResumeDto) {
        System.out.println(jobCareerResumeDto);
        jobCareerStudentMapper.registerResume(jobCareerResumeDto);
    }

    public StudentDto findStudentInfo(int studentId) {
        return jobCareerStudentMapper.findStudentInfo(studentId);
    }

    public Map<String,Object> findStudentMajorName(int studentId) {
        return jobCareerStudentMapper.findStudentMajorName(studentId);
    }

    public Map<String,Object> findStudentGradeAVG(int studentId) {
        return jobCareerStudentMapper.findStudentGradeAVG(studentId);
    }

    public Map<String,Object> findStudentGraduatedDate(int studentId) {
        return jobCareerStudentMapper.findStudentGraduatedDate(studentId);
    }

    // 학생의 모든 이력서 가져오기
    public List<JobCareerResumeDto> findResumeListByStudentId(int studentId) {
        return jobCareerStudentMapper.findResumeListByStudentId(studentId);
    }

    public JobCareerResumeDto findResumeById(int resumeId) {
        return jobCareerStudentMapper.findResumeById(resumeId);
    }

    public void updateResume(JobCareerResumeDto jobCareerResumeDto) {
        jobCareerStudentMapper.updateResume(jobCareerResumeDto);
    }

    public List<Map<String,Object>> findAllRecruitment() {
        // System.out.println(jobCareerStudentMapper.findAllRecruitment());
        List<Map<String, Object>> list = jobCareerStudentMapper.findAllRecruitment();

        // 공고 없을 경우 바로 빈 리스트 반환
        if (list != null) {
            // 공고 있을 경우 가공
            for (Map<String, Object> map : list) {
                // 날짜 변환
                Timestamp ts = (Timestamp) map.get("created_at");
                if (ts != null) {
                    map.put("created_date_only", ts.toLocalDateTime().toLocalDate().toString());
                } else {
                    map.put("created_date_only", "");
                }

                // 직무 대분류 > 중분류 조합
                String major = (String) map.get("major_cate_name");
                String middle = (String) map.get("middle_cate_name");
                map.put("job_category_full_name", major +  " > " + middle );
            }
        }
        // System.out.println(list);

        return list;
    }

    public int findApplyCountByResumeId(int resumeId) {
        return jobCareerStudentMapper.findApplyCountByResumeId(resumeId);
    }

    public JobCareerRecruitmentPostingDto findRecruitmetById(int recruitmentId) {
        return jobCareerStudentMapper.findRecruitmetById(recruitmentId);
    }

    public Map<String, Object> findResumeTitleAndRecruitmentTitle(int resumeId, int recruitmentId) {
        Map<String, Object> resultMap = new HashMap<>();

        JobCareerResumeDto resumeDto = jobCareerStudentMapper.findResumeById(resumeId);
        // StudentDto studentDto = jobCareerStudentMapper.findStudentInfo(resumeDto.getStudentId());
        JobCareerRecruitmentPostingDto recruitmentDto = jobCareerStudentMapper.findRecruitmetById(recruitmentId);

        String resumeTitle = resumeDto.getTitle();
        String recruitmentTitle = recruitmentDto.getTitle();

        resultMap.put("resumeTitle", shorten(resumeTitle));
        resultMap.put("recruitmentTitle", shorten(recruitmentTitle));
        // resultMap.put("studentDto", studentDto);
        resultMap.put("resumeDto", resumeDto);
        resultMap.put("recruitmentDto", recruitmentDto);

        return resultMap;
    }

    private String shorten(String text) {
        if (text == null) return "";
        return text.length() > 15 ? text.substring(0, 15) + "..." : text;
    }

    public void registerApplication(int resumeId, int recruitmentId) {
        System.out.println(resumeId);
        System.out.println(recruitmentId);
        jobCareerStudentMapper.registerApplication(resumeId, recruitmentId);
    }

    // 특정 공고 상세 조회
    public Map<String,Object> findRecruitmentDetailInfoById(int recruitmentId) {
        return jobCareerStudentMapper.findRecruitmentDetailInfoById(recruitmentId);
    }

    // 조회수 증가
    public void plusReadCount(int recruitmentId) {
        jobCareerStudentMapper.plusReadCount(recruitmentId);
    }



    // 이거는 날짜 T나오는거 삭제하려고 적어둠.. 파라미터로 날짜값 받는 코드 추가해야할 거 같음..
    // public List<String> getFormattedCreatedAtList(int studentId) {
    //     List<JobCareerResumeDto> resumeList = findResumeByStudentId(studentId); // 기존 메서드 호출

    //     List<String> formattedDates = new ArrayList<>();
    //     for (JobCareerResumeDto dto : resumeList) {
    //         if (dto.getCreatedAt() != null) {
    //             formattedDates.add(dto.getCreatedAt().format(FORMATTER));
    //         } else {
    //             formattedDates.add(null); // 또는 "" (빈 문자열)
    //         }
    //     }
    //     return formattedDates;
    // }



}
