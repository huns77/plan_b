package com.choongang.univ.internship.mentoring.student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.mentoring.dto.InternshipMentoringDto;
import com.choongang.univ.internship.mentoring.student.mapper.MentoringSqlMapper;

@Service
public class MentoringService {

    @Autowired
    private MentoringSqlMapper mentoringSqlMapper;

    public void writeArticle(InternshipMentoringDto internshipMentoringDto){
       mentoringSqlMapper.createArticle(internshipMentoringDto);
    }
}
