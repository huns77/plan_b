package com.choongang.univ.residence.convenience.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.RequestParam;

import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceArticleCommentDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceArticleDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConveniencePictureDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceReviewDto;

@Mapper
public interface ResidenceConvenienceSqlMapper {
    public void uploadConvenience(@Param("adminId") int adminId, @Param("params") ResidenceConvenienceDto params);

    public void insertFacilityImage(ResidenceConveniencePictureDto imageDto);

    public void saveImage(@Param("itemId") int itemId, @Param("params") ResidenceConveniencePictureDto imageDto);

    public List<String> getNameByCate(int id);

    public String getCateNameById(int id);

    public int getIdByName(String name);

    public String getFirstImageByConvenienceId(int id);

    public List<Map<String, Object>>getConvenienceListByCategory(int categoryId);

    public Map<String, Object> findDetailById(int id);

    public List<String> getImagesByConvenienceId(int id);

    public List<ResidenceConvenienceReviewDto> getReviewsByConvenienceId(int convenienceId);

    public List<String> getReviewPicturesByReviewId(int reviewId);

    public void insertReview(Map<String, Object> params);

    public void insertReviewPicture(Map<String, Object> params);

    public int getCategoryIdByConvenienceId(int convenienceId);

    public String getStudentNameById(int studentId);

    public List<String> getTopImagesByConvenienceId(int id);

    public ResidenceConvenienceReviewDto getLatestReviewByConvenienceId(int id);

    public List<ResidenceConvenienceDto> getConveniencesByCategory(int categoryId);

    public double getAverageRateByConvenienceId(int id);

    public List<ResidenceConvenienceDto> getAllConveniences();

    public void deleteConvenience(int id);

    public void updateConvenience(ResidenceConvenienceDto dto);

    public int getReviewCountByConvenienceId(int id);

    public void insertArticle(ResidenceConvenienceArticleDto dto);

    public List<ResidenceConvenienceArticleDto> selectAllArticles();

    public ResidenceConvenienceArticleDto findById(int id);

    public List<ResidenceConvenienceArticleCommentDto> findCommentsByArticleId(int articleId);

    public void insertComment(ResidenceConvenienceArticleCommentDto comment);

    public String getNameById(int id);

    public List<ResidenceConvenienceArticleDto> findArticlesByAdminId(@Param("adminId") int adminId);

    public List<ResidenceConvenienceArticleDto> selectArticlesByPage(@Param("offset") int offset, @Param("limit") int limit);
    
    public int countArticles();

    public List<ResidenceConvenienceArticleDto> searchArticles(
    @Param("type") String type,
    @Param("keyword") String keyword,
    @Param("offset") int offset,
    @Param("size") int size
);


    public int countSearchArticles(@Param("type") String type,
                        @Param("keyword") String keyword);

    public String getAdminNameById(int id);

    public void updateReadCount(int id);

    public int getReadCount(int id);
}
