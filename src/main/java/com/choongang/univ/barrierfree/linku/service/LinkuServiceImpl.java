package com.choongang.univ.barrierfree.linku.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.barrierfree.linku.dto.LinkuArticleDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuCategoryDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;
import com.choongang.univ.barrierfree.linku.mapper.LinkuSqlMapper;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityInfoDto;
import com.choongang.univ.barrierfree.register.mapper.BarrierfreeRegisterSqlMapper;

@Service
public class LinkuServiceImpl {

    @Autowired
    private LinkuSqlMapper linkuSqlMapper;

    @Autowired
    private BarrierfreeRegisterSqlMapper barrierfreeRegisterSqlMapper;

    public void disabilityInfoRegister(BfRegisterDisabilityInfoDto disabilityInfoDto){
        barrierfreeRegisterSqlMapper.createDisabilityInfo(disabilityInfoDto);
    }

    public int getDisabledStudentId(int findStdId) {

        return linkuSqlMapper.selectDisabledStudentIdByStudentId(findStdId);
    }

    public void linkuRegist(LinkuStudentDto linkuStudentDto) {
        linkuSqlMapper.insertLinkuNickname(linkuStudentDto);
    }

    public void writeArticle(LinkuArticleDto linkuArticleDto) {
        linkuSqlMapper.createArticle(linkuArticleDto);
    }

    public List<Map<String, Object>> getArticleList() {

        //게시글, 작성자 정보를 저장할 리스트
        List<Map<String, Object>> dataList = new ArrayList<>();

        //DB에서 모든 게시글을 조회
        List<LinkuArticleDto> linkuArticleDtoList = linkuSqlMapper.findAll();

        for(LinkuArticleDto linkuArticleDto : linkuArticleDtoList) {
            Map<String, Object> map = new HashMap<>(); // HashMap에 게시글, 작성자정보 저장
            LinkuStudentDto linkuStudentDto = linkuSqlMapper.findStudentById(linkuArticleDto.getLinkuStudentId());
            map.put("linkuStudentDto", linkuStudentDto);
            System.out.println("ListstuDto : "+linkuStudentDto);
            map.put("linkuArticleDto", linkuArticleDto);
            dataList.add(map);

        }

        return dataList;
    }

    public Map<String, Object> getArticle(int id) {
        Map<String, Object> map = new HashMap<>();

        linkuSqlMapper.increaseReadCount(id);

        LinkuArticleDto linkuArticleDto = linkuSqlMapper.findLinkuArticleDto(id);
        LinkuStudentDto linkuStudentDto = linkuSqlMapper.findStudentById(linkuArticleDto.getLinkuStudentId());
        map.put("linkuArticleDto", linkuArticleDto);
        map.put("linkuStudentDto", linkuStudentDto);
        return map;
    }

    

    





}
