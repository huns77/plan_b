package com.choongang.univ.residence.main.service;

import com.choongang.univ.residence.main.dto.ResidenceArticleDto;
import com.choongang.univ.residence.main.mapper.ResidenceArticleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ResidenceArticleServiceImpl {
    @Autowired
    private ResidenceArticleMapper articleMapper;

    public final Map<Integer, String> categoryMap = Map.of(
            1, "기숙사비",
            2, "입사포기",
            3, "선발 기준",
            4, "규정",
            5, "생활수칙",
            6, "시설 이용"
    );

    public ResidenceArticleDto getArticleByCategoryId(int categoryId) {
        return articleMapper.findArticleByCategoryId(categoryId);
    }

    public void createArticle(ResidenceArticleDto residenceArticleDto) {
        articleMapper.createArticle(residenceArticleDto);
    }
}
