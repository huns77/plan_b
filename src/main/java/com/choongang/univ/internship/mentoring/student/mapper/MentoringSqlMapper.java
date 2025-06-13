package com.choongang.univ.internship.mentoring.student.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.choongang.univ.internship.mentoring.dto.InternshipMentoringDto;

@Mapper
public interface MentoringSqlMapper {
    
    public void createArticle(InternshipMentoringDto internshipMentoringDto);
}
