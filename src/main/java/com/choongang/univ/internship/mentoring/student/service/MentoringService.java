package com.choongang.univ.internship.mentoring.student.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.mentoring.dto.InternshipMentoringDto;
import com.choongang.univ.internship.mentoring.dto.InternshipMentoringInfoDto;
import com.choongang.univ.internship.mentoring.student.mapper.MentoringSqlMapper;
import com.choongang.univ.portal.dto.DepartmentDto;
import com.choongang.univ.portal.dto.StudentDto;

@Service
public class MentoringService {

    @Autowired
    private MentoringSqlMapper mentoringSqlMapper;

    // 멘티/멘토 구인글 작성 
    public void writeArticle(InternshipMentoringDto internshipMentoringDto){
        mentoringSqlMapper.createArticle(internshipMentoringDto);
    }

    // 멘토링 추가정보 등록하기 
    public void registerMentoringInfo(InternshipMentoringInfoDto internshipMentoringInfoDto){
        mentoringSqlMapper.createMentoringInfo(internshipMentoringInfoDto);
    }

    // 멘토 구하는 글목록 가져오기 
    public List<Map<String,Object>> getMentorArticleList(){

        List<InternshipMentoringDto> articleList = mentoringSqlMapper.findMentorArticleList();

        List<Map<String,Object>> dataList = new ArrayList<>();

        for(InternshipMentoringDto article : articleList){

            if ("mentor".equals(article.getWriterType())) {
                continue;
            }

            InternshipMentoringInfoDto info = mentoringSqlMapper.findMentoringInfoById(article.getMentoringInfoId());
            if (info == null) continue;

            StudentDto thisStudent = mentoringSqlMapper.findStudentDtoById(info.getStudentId());
            if (thisStudent == null) continue;


            Map<String, Object> map = new HashMap<>();  
            
            // InternshipMentoringInfoDto info = mentoringSqlMapper.findMentoringInfoById(article.getMentoringInfoId());
            // StudentDto thisStudent = mentoringSqlMapper.findStudentDtoById(info.getStudentId());
            
            map.put("article", article);
            map.put("info", info);
            map.put("thisStudent", thisStudent);

            dataList.add(map);
        }

        return dataList;
    }

    // 멘티 구하는 글목록 가져오기 
    public List<Map<String,Object>> getMenteeArticleList(){

        List<InternshipMentoringDto> articleList = mentoringSqlMapper.findMenteeArticleList();

        List<Map<String,Object>> dataList = new ArrayList<>();

        for(InternshipMentoringDto article : articleList){

            if ("mentee".equals(article.getWriterType())) {
                continue;
            }

            InternshipMentoringInfoDto info = mentoringSqlMapper.findMentoringInfoById(article.getMentoringInfoId());
            if (info == null) continue;

            StudentDto thisStudent = mentoringSqlMapper.findStudentDtoById(info.getStudentId());
            if (thisStudent == null) continue;


            Map<String, Object> map = new HashMap<>();  
            
            // InternshipMentoringInfoDto info = mentoringSqlMapper.findMentoringInfoById(article.getMentoringInfoId());
            // StudentDto thisStudent = mentoringSqlMapper.findStudentDtoById(info.getStudentId());
            
            map.put("article", article);
            map.put("info", info);
            map.put("thisStudent", thisStudent);

            dataList.add(map);
        }

        return dataList;
    }


    // 학생 ID로 멘토링 추가정보 DTO 가져오기 / 대기.. 
    public InternshipMentoringInfoDto findMentoringInfoByStudentId(int id){

        InternshipMentoringInfoDto internshipMentoringInfoDto = mentoringSqlMapper.getMentoringInfoByStudentId(id);

        return internshipMentoringInfoDto;
    }

    // 내 멘토링 현황 페이지에서 사용할 정보 가져오기 
    // public List<Map<String,Object>> getMyInfoByStudentId(int id){

    //     List<InternshipMentoringDto> myArticleList = mentoringSqlMapper.getMyArticleNow(id);

    //     List<Map<String,Object>> dataList = new ArrayList<>();

    //     for(InternshipMentoringDto article : articleList){

    //         InternshipMentoringInfoDto info = mentoringSqlMapper.findMentoringInfoById(article.getMentoringInfoId());
    //         if (info == null) continue;

    //         StudentDto thisStudent = mentoringSqlMapper.findStudentDtoById(info.getStudentId());
    //         if (thisStudent == null) continue;

    //         Map<String, Object> map = new HashMap<>();  
            
    //         map.put("article", article);
    //         map.put("info", info);
    //         map.put("thisStudent", thisStudent);

    //         dataList.add(map);
    //     }

    //     return dataList;
    // }

    // 멘토링 추가정보 ID로 내가 쓴 '멘티구해요' 글목록 가져오기 
    public List<InternshipMentoringDto> getMyFindMenteeArticleListByMentoringId(int id){

        List<InternshipMentoringDto> aaa = mentoringSqlMapper.getMyFindMenteeArticleListByMentoringId(id);

        return aaa;
    }

    // 멘토링 추가정보 ID로 내가 쓴 '멘토구해요' 글목록 가져오기 
    public List<InternshipMentoringDto> getMyFindMentorArticleListByMentoringId(int id){

        List<InternshipMentoringDto> aaa = mentoringSqlMapper.getMyFindMentorArticleListByMentoringId(id);

        return aaa;
    }

    // 내 멘토링 정보 수정할 때 사용 
    public void updateMyMentoringInfo(InternshipMentoringInfoDto params){

        mentoringSqlMapper.updateMyInfo(params);

    }

    public InternshipMentoringInfoDto getMentoringInfoByStudentId(int id){

        InternshipMentoringInfoDto aaa = mentoringSqlMapper.getMentoringInfoByStudentId(id);

        return aaa;
    }

    // 학생 ID로 전공 알아내기 
    public DepartmentDto getDepartmentByMajorId(int id){
       DepartmentDto aaa = mentoringSqlMapper.getDepartmentByMajorId(id);
       return aaa;
    }

}
