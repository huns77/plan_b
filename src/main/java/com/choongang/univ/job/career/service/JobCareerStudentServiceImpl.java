package com.choongang.univ.job.career.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.choongang.univ.job.career.dto.JobCareerRecruitmentPostingDto;
import com.choongang.univ.job.career.dto.JobCareerResumeDto;
import com.choongang.univ.job.career.mapper.JobCareerStudentMapper;
import com.choongang.univ.portal.dto.StudentDto;

import net.coobird.thumbnailator.Thumbnails;

@Service
public class JobCareerStudentServiceImpl {
    @Autowired
    private JobCareerStudentMapper jobCareerStudentMapper;

    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;

    // @Value("${OPEN_AI_SOHEE_KEY:80}")
    // private String resumeSummary;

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
        // System.out.println(jobCareerStudentMapper.findResumeListByStudentId(studentId));
        return jobCareerStudentMapper.findResumeListByStudentId(studentId);
    }

    // 학생이 지원한 모든 내역 가져오기
    public List<Map<String,Object>> findApplicationByStudentId(int studentId) {
        // List<Map<String, Object>> applicationList = jobCareerStudentMapper.findApplicationByStudentId(studentId);

        // // 현재 날짜
        // LocalDate currentDate = LocalDate.now();

        // for (Map<String, Object> application : applicationList) {
        //     // major_cate_name > middle_cate_name
        //     String majorCateName = (String) application.get("major_cate_name");
        //     application.put("middle_cate_name", majorCateName);

        //     // is_read 값 변경 (Y -> 열람, N -> 미열람)
        //     String isRead = (String) application.get("is_read");
        //     if ("Y".equals(isRead)) {
        //         application.put("is_read", "열람");
        //     } else if ("N".equals(isRead)) {
        //         application.put("is_read", "미열람");
        //     }

        //     // 공고 진행상태 (apply_deadline 비교)
        //     String applyDeadline = (String) application.get("apply_deadline");
        //     LocalDate deadline = LocalDate.parse(applyDeadline); // apply_deadline을 LocalDate로 변환
        //     if (currentDate.isAfter(deadline)) {
        //         application.put("recruitment_status", "마감");
        //     } else {
        //         String isEnd = (String) application.get("is_end");
        //         if ("Y".equals(isEnd)) {
        //             application.put("recruitment_status", "마감");
        //         } else {
        //             application.put("recruitment_status", "진행중");
        //         }
        //     }

        //     // 서류합격여부 (is_resume_pass)
        //     String applyResult = (String) application.get("apply_result");
        //     if ("서류합격".equals(applyResult)) {
        //         application.put("is_resume_pass", "서류합격");
        //     } else if ("불합격".equals(applyResult)) {
        //         application.put("is_resume_pass", "불합격");
        //     } else if ("지원완료".equals(applyResult)) {
        //         if (currentDate.isBefore(deadline)) {
        //             application.put("is_resume_pass", "지원완료");
        //         } else {
        //             application.put("is_resume_pass", "불합격");
        //         }
        //     }
        // }

        // return applicationList;

        List<Map<String, Object>> applicationList = jobCareerStudentMapper.findApplicationByStudentId(studentId);
        System.out.println(applicationList);

        // 현재 날짜
        LocalDate currentDate = LocalDate.now();

        for (Map<String, Object> application : applicationList) {
            // major_cate_name > middle_cate_name
            String majorCateName = (String) application.get("major_cate_name");
            application.put("middle_cate_name", majorCateName);

            // is_read 값 변경 (Y -> 열람, N -> 미열람)
            String isRead = (String) application.get("is_read");
            if ("Y".equals(isRead)) {
                application.put("is_read", "열람");
            } else if ("N".equals(isRead)) {
                application.put("is_read", "미열람");
            }
            System.out.println(application.get("major_region_name"));


            // 공고 진행상태 (apply_deadline 비교)
            Object applyDeadline = application.get("apply_deadline");
            LocalDate deadline = null;

            // apply_deadline이 String일 경우 처리
            if (applyDeadline instanceof String) {
                String applyDeadlineStr = (String) applyDeadline;
                try {
                    deadline = LocalDate.parse(applyDeadlineStr);  // apply_deadline을 LocalDate로 변환
                } catch (Exception e) {
                    System.err.println("Invalid date format for apply_deadline: " + applyDeadlineStr);
                }
            } else if (applyDeadline instanceof Date) {
                // apply_deadline이 java.sql.Date일 경우 처리
                Date sqlDate = (Date) applyDeadline;
                deadline = sqlDate.toLocalDate();  // sqlDate를 LocalDate로 변환
            } else if (applyDeadline instanceof Timestamp) {
                // apply_deadline이 Timestamp일 경우 처리
                Timestamp timestamp = (Timestamp) applyDeadline;
                deadline = timestamp.toLocalDateTime().toLocalDate();  // Timestamp를 LocalDate로 변환
            }

            // deadline이 null이 아니면 공고 진행 상태 업데이트
            if (deadline != null) {
                if (currentDate.isAfter(deadline)) {
                    application.put("recruitment_status", "마감");
                } else {
                    String isEnd = (String) application.get("is_end");
                    if ("Y".equals(isEnd)) {
                        application.put("recruitment_status", "마감");
                    } else {
                        application.put("recruitment_status", "진행중");
                    }
                }
            }

            // 공고 근무 지역
            String majorRegionName = (String) application.get("major_region_name");
            String middleRegionName = (String) application.get("middle_region_name");

            String fullRegionName = "";
            if (majorRegionName != null && !majorRegionName.isEmpty()) {
                fullRegionName += majorRegionName;
            }
            if (middleRegionName != null && !middleRegionName.isEmpty()) {
                if (!fullRegionName.isEmpty()) {
                    fullRegionName += " "; // 이미 광역 지역명이 있으면 공백 추가
                }
                fullRegionName += middleRegionName;
            }
            application.put("full_region_name", fullRegionName);


            // 서류합격여부 (is_resume_pass)
            String applyResult = (String) application.get("apply_result");
            if ("서류합격".equals(applyResult)) {
                application.put("is_resume_pass", "서류합격");
            } else if ("불합격".equals(applyResult)) {
                application.put("is_resume_pass", "불합격");
            } else if ("지원완료".equals(applyResult) && deadline != null) {
                if (currentDate.isBefore(deadline)) {
                    application.put("is_resume_pass", "지원완료");
                } else {
                    application.put("is_resume_pass", "불합격");
                }
            }

            if (application.get("created_at") instanceof Timestamp) {
                Timestamp timestamp = (Timestamp) application.get("created_at");
                LocalDateTime createdAt = timestamp.toLocalDateTime();
                String formattedCreatedAt = createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                application.put("created_at", formattedCreatedAt); // 날짜를 포맷팅된 문자열로 변경
            }
        }
        System.out.println(applicationList);

        return applicationList;
    }

    public JobCareerResumeDto findResumeById(int resumeId) {
        return jobCareerStudentMapper.findResumeById(resumeId);
    }

    public void updateResume(JobCareerResumeDto jobCareerResumeDto) {
        jobCareerStudentMapper.updateResume(jobCareerResumeDto);
    }

    public List<Map<String,Object>> findAllRecruitment(int pageIndex, int selectId, String selectOption) {
        // System.out.println(jobCareerStudentMapper.findAllRecruitment());
        int offset = (pageIndex - 1) * 10;
        List<Map<String, Object>> list = jobCareerStudentMapper.findAllRecruitment(offset, selectId, selectOption);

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
                map.put("job_category_full_name", major +  "  >  " + middle );

                // 근무 지역
                String majorRegionName = (String) map.get("major_region_name");
                String middleRegionName = (String) map.get("middle_region_name");
                String fullRegionName = "";
                if (majorRegionName != null && !majorRegionName.isEmpty()) {
                    fullRegionName += majorRegionName;
                }
                if (middleRegionName != null && !middleRegionName.isEmpty()) {
                    if (!fullRegionName.isEmpty()) {
                        fullRegionName += " "; // 이미 광역 지역명이 있으면 공백 추가
                    }
                    fullRegionName += middleRegionName;
                }
                map.put("full_region_name", fullRegionName);

                // 급여 조건
                String salaryType = (String) map.get("salary_type");
                Object salaryObj = map.get("salary"); // int형일 수도 있고 null일 수도 있어서 Object로 받음

                String salaryDisplay;

                if ("연봉".equals(salaryType) || "월급".equals(salaryType)) {
                    salaryDisplay = salaryType + " " + salaryObj;
                } else {
                    // 예: "회사 내규에 따름", "면접 후 결정"
                    salaryDisplay = salaryType;
                }

                // 새로운 키로 저장
                map.put("salary_display", salaryDisplay);

            }
        }
        // System.out.println(list);



        return list;
    }

    // 페이지네이션 위한 코드
    public int countAllRecruitment() {
        return jobCareerStudentMapper.countAllRecruitment();
    }

    // 해당 이력서로 뭐라도 지원했는지 확인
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
        String resumePersonName = resumeDto.getName();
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
        Map<String, Object> map = jobCareerStudentMapper.findRecruitmentDetailInfoById(recruitmentId);
        // 주소값 처리
        Object addressObj = map.get("address");

        if (addressObj == null) {
            map.put("basicAddress", "");
            map.put("detailAddress", "");
        } else {
            String address = addressObj.toString();

            if (address.contains("detailAddrIdentifier")) {
                int idx = address.indexOf("detailAddrIdentifier");
                String before = address.substring(0, idx).trim(); // 기본 주소
                String after = address.substring(idx + "detailAddrIdentifier".length()).trim(); // 상세 주소
                map.put("basicAddress", before);
                map.put("detailAddress", after);
            } else {
                map.put("basicAddress", address);   // 전체 주소를 기본 주소로
                map.put("detailAddress", "");       // 상세 주소는 비움
            }
        }

        return map;
    }

    // 조회수 증가
    public void plusReadCount(int recruitmentId) {
        jobCareerStudentMapper.plusReadCount(recruitmentId);
    }

    // 지원 삭제
    public void cancleApply(int applicationId) {
        jobCareerStudentMapper.cancleApply(applicationId);
    }

    // 학생이 지원해서 서류합격 됐는데 아직 확인 처리 안한 공고 목록 다 끌고 오기
    public List<Map<String,Object>> findApplyPassDataByStudentId(int studentId) {
        return jobCareerStudentMapper.findApplyPassDataByStudentId(studentId);
    }

    // 서합 지원 아이디 배열 추출
    public List<Integer> extractApplyPassIdList(List<Map<String, Object>> dataList) {
        if (dataList == null || dataList.isEmpty()) {
            return Collections.emptyList();
        }
        return dataList.stream()
                .map(m -> ((Number) m.get("id")).intValue())
                .collect(Collectors.toList());
    }

    public void updateApplication(int applicationId) {
        jobCareerStudentMapper.updateApplication(applicationId);
    }

    // 주소 결합 메서드
    public String mergeAddress(String basic, String detail) {
        if (detail == null || detail.trim().isEmpty()) {
            return basic;
        }
        return basic + "detailAddrIdentifier" + detail;
    }


    public void deleteResume(int companyId) {
        jobCareerStudentMapper.deleteResume(companyId);
    }


    public Map<String,Object> saveFile(byte[] buffer, String originalFileName) {
        String uploadRootPath = "c:/uploadFiles/";

        String uuid = UUID.randomUUID().toString();
        long currentTime = System.currentTimeMillis();

        String filename = uuid + "_" + currentTime;

        String ext = originalFileName.substring(originalFileName.lastIndexOf("."));
        filename += ext;

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd/");
        String todayPath = simpleDateFormat.format(new java.util.Date());

        File fileTodayPath = new File(uploadRootPath + todayPath);

        if(!fileTodayPath.exists()) {
            fileTodayPath.mkdirs();
        }

        // 저장하는 코드
        File saveFile = new File(uploadRootPath + todayPath + filename);

        try (FileOutputStream fos = new FileOutputStream(saveFile)) {
            fos.write(buffer);
        } catch (IOException e) {
            e.printStackTrace();
        }


        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("originalFilename", originalFileName);
        resultMap.put("location", todayPath + filename);

        return resultMap;

    }

    public int countApplyByStdIdAndResumeId(int recruitmentId, int studentId) {
        return jobCareerStudentMapper.countApplyByStdIdAndResumeId(recruitmentId, studentId);
    }


















    // 증명사진 저장
    public Map<String,Object> saveImage(byte[] buffer, String originalImagename) {
        String uploadRootPath = "c:/uploadFiles/";

        String uuid = UUID.randomUUID().toString();
        long currentTime = System.currentTimeMillis();

        String filename = uuid + "_" + currentTime;

        String ext = originalImagename.substring(originalImagename.lastIndexOf("."));
        filename += ext;

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd/");
        String todayPath = simpleDateFormat.format(new java.util.Date());

        File fileTodayPath = new File(uploadRootPath + todayPath);

        if(!fileTodayPath.exists()) {
            fileTodayPath.mkdirs();
        }

        ByteArrayInputStream inputStream = new ByteArrayInputStream(buffer);
        try {
            // System.out.println(originalFileName);
            Thumbnails.of(inputStream)
                .scale(1.0)
                .toFile(uploadRootPath + todayPath + filename);
        } catch(Exception e) {
            e.printStackTrace();
        }

        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("originalImagename", originalImagename);
        resultMap.put("imageLink", todayPath + filename);


        return resultMap;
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
