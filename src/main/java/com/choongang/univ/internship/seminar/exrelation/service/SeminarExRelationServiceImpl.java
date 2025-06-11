package com.choongang.univ.internship.seminar.exrelation.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.choongang.univ.internship.seminar.dto.InternshipCategoryDto;
import com.choongang.univ.internship.seminar.dto.InternshipSeminarDto;
import com.choongang.univ.internship.seminar.exrelation.mapper.SeminarSqlMapper;

import net.coobird.thumbnailator.Thumbnails;

@Service
public class SeminarExRelationServiceImpl {
    @Autowired
    private SeminarSqlMapper seminarSqlMapper;

    @Autowired
    @Qualifier("fileRootPath")
    private String rootPath;

    public void addSeminar(InternshipSeminarDto internshipSeminarDto){
        seminarSqlMapper.createSeminar(internshipSeminarDto);
    }

    public List<InternshipCategoryDto> findCategory(){
        return seminarSqlMapper.findCategory();
    }

    
}
