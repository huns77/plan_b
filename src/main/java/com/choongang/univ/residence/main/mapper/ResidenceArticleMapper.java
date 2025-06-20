package com.choongang.univ.residence.main.mapper;

import com.choongang.univ.residence.main.dto.ResidenceArticleDto;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ResidenceArticleMapper {
    public void createArticle(ResidenceArticleDto residenceArticleDto);

    public ResidenceArticleDto findArticleByCategoryId(int categoryId);
}
