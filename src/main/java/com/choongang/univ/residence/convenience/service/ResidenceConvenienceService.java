package com.choongang.univ.residence.convenience.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.portal.dto.AdministrationDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceArticleCommentDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceArticleDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConveniencePictureDto;
import com.choongang.univ.residence.convenience.dto.ResidenceConvenienceReviewDto;
import com.choongang.univ.residence.convenience.mapper.ResidenceConvenienceSqlMapper;

import net.coobird.thumbnailator.Thumbnails;

@Service
public class ResidenceConvenienceService {
    @Autowired
    ResidenceConvenienceSqlMapper repo;

    public void uploadConvenience(AdministrationDto administrationDto, ResidenceConvenienceDto params) {
        int adminId = administrationDto.getId();
        repo.uploadConvenience(adminId, params);
    }

   public List<Map<String, Object>> findAll() {
    List<Map<String, Object>> lMap = new ArrayList<>();

    for (int i = 1; i <= 3; i++) {
        Map<String, Object> map = new HashMap<>();

        List<String> nameList = repo.getNameByCate(i);
        List<String> imageList = new ArrayList<>();
        List<Integer> facilityIdList = new ArrayList<>(); // ✅ 위치 이동

        for (String name : nameList) {
            int facilityId = repo.getIdByName(name); // 편의시설 id 가져오기
            String imagePath = repo.getFirstImageByConvenienceId(facilityId); // 첫 번째 이미지 가져오기
            imageList.add(imagePath != null ? imagePath : "/img/default.png");
            facilityIdList.add(facilityId);
        }

        map.put("NameList", nameList);
        map.put("ImageList", imageList);
        map.put("CateName", repo.getCateNameById(i));
        map.put("CateId", i);
        map.put("FacilityIdList", facilityIdList); // ✅ 정확한 값만 들어감
        lMap.add(map);
    }

    return lMap;
}


    public List<Map<String, Object>> getConvenienceListByCategory(int categoryId) {
        List<Map<String, Object>> resultList = new ArrayList<>();

        List<ResidenceConvenienceDto> list = repo.getConveniencesByCategory(categoryId);
        for (ResidenceConvenienceDto dto : list) {
            Map<String, Object> map = new HashMap<>();
            int id = dto.getId();

            int reviewCount = repo.getReviewCountByConvenienceId(id);
            
            map.put("reviewCount", reviewCount);
            map.put("id", id);
            map.put("name", dto.getName());
            map.put("address", dto.getAddress());
            map.put("latitude", dto.getLatitude());
            map.put("longitude", dto.getLongitude());

            List<String> images = repo.getTopImagesByConvenienceId(id);
            map.put("images", images);

            ResidenceConvenienceReviewDto review = repo.getLatestReviewByConvenienceId(id);
            map.put("latestReview", review);

            // ⭐ 평균 평점 추가
            Double avgRate = repo.getAverageRateByConvenienceId(id);
            map.put("avgRate", avgRate != null ? avgRate : 0.0);


            resultList.add(map);
        }

        return resultList;
    }


    public Map<String, Object> getFacilityDetailById(int id) {
        Map<String, Object> result = repo.findDetailById(id);
        List<String> images = repo.getImagesByConvenienceId(id); // 최대 2개
        result.put("images", images);
        return result;
    }

    public List<Map<String, Object>> getReviewListByConvenienceId(int convenienceId) {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<ResidenceConvenienceReviewDto> reviewList = repo.getReviewsByConvenienceId(convenienceId);

        for (ResidenceConvenienceReviewDto review : reviewList) {
            Map<String, Object> map = new HashMap<>();
            map.put("rate", review.getRate());
            map.put("content", review.getContent());
            map.put("createdAt", new SimpleDateFormat("yyyy-MM-dd").format(review.getCreatedAt()));

            // ✅ studentName 추가
            String studentName = repo.getStudentNameById(review.getStudentId());
            map.put("studentName", studentName);

            List<String> pictureList = repo.getReviewPicturesByReviewId(review.getId());
            map.put("pictureList", pictureList);

            resultList.add(map);
        }

        return resultList;
    }

    public int writeReview(int convenienceId, int studentId, String content, int rate) {
        Map<String, Object> params = new HashMap<>();
        params.put("convenienceId", convenienceId);
        params.put("studentId", studentId);
        params.put("content", content);
        params.put("rate", rate);

        repo.insertReview(params);
        System.out.println("💡 params after insertReview: " + params);

        // insertReview 실행 후 생성된 리뷰 ID 반환
        Object rawId = params.get("id");
        int reviewId = ((Number) rawId).intValue(); // 👍 안전하게 형변환
        return reviewId;

    }

    public int getCategoryIdByConvenienceId(int convenienceId) {
        return repo.getCategoryIdByConvenienceId(convenienceId);
    }

    public List<ResidenceConvenienceDto> getAllConveniencesWithThumbnail() {
        List<ResidenceConvenienceDto> list = repo.getAllConveniences();
        for (ResidenceConvenienceDto dto : list) {
            String thumb = repo.getFirstImageByConvenienceId(dto.getId());
            dto.setThumbnail(thumb != null ? thumb : "/img/default.png");
        }
        return list;
    }

    public void deleteConvenienceById(int id) {
        repo.deleteConvenience(id);
    }

    public void updateConvenience(ResidenceConvenienceDto dto) {
        repo.updateConvenience(dto);
    }

    public void writeArticle(ResidenceConvenienceArticleDto articleDto) {
        repo.insertArticle(articleDto);
    }


    public List<ResidenceConvenienceArticleDto> getAllArticles() {
        return repo.selectAllArticles();
    }

    public Map<String, Object> getArticleDetail(int articleId) {
        Map<String, Object> result = new HashMap<>();
        ResidenceConvenienceArticleDto article = repo.findById(articleId); // Mapper 필요
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        article.setFormattedCreatedAt(article.getCreatedAt().format(formatter));
        List<ResidenceConvenienceArticleCommentDto> comments = repo.findCommentsByArticleId(articleId); // Mapper 필요
        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (ResidenceConvenienceArticleCommentDto comment : comments) {
            String studentName = repo.getNameById(comment.getStuId()); // 학생 이름 조회
            comment.setStudentName(studentName);
            comment.setFormattedCreatedAt(comment.getCreatedAt().format(formatter2));
        }
        result.put("article", article);
        result.put("comments", comments);
        return result;
    }

    public void writeComment(int articleId, int studentId, String content) {
        ResidenceConvenienceArticleCommentDto comment = new ResidenceConvenienceArticleCommentDto();
        comment.setArtiId(articleId);
        comment.setStuId(studentId);
        comment.setContent(content);
        repo.insertComment(comment); // Mapper에 메서드 추가 필요
    }

    public List<ResidenceConvenienceArticleDto> getArticlesByAdminId(int adminId) {
        List<ResidenceConvenienceArticleDto> list = repo.findArticlesByAdminId(adminId);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        for (ResidenceConvenienceArticleDto dto : list) {
            dto.setFormattedCreatedAt(dto.getCreatedAt().format(formatter));
        }
    return list;
    }

    public List<ResidenceConvenienceArticleDto> getArticlesByPage(int offset, int limit) {
        return repo.selectArticlesByPage(offset, limit);
    }

    public int getTotalArticleCount() {
        return repo.countArticles();
    }

    public List<ResidenceConvenienceArticleDto> searchArticles(String type, String keyword, int offset, int size) {
        return repo.searchArticles(type, keyword, offset, size);
    }

    public int countSearchArticles(String type, String keyword) {
        return repo.countSearchArticles(type, keyword);
    }

    public String getAdminNameById(int id){
        return repo.getAdminNameById(id);
    }

    public double getAVG(int id){
        Double avgRate = repo.getAverageRateByConvenienceId(id);
        return avgRate;
    }

    // public boolean hasComment(int articleId) {
    //    return repo.countCommentByArticleId(articleId) > 0;
    // }

    public void increaseReadCount(int id) {
        repo.updateReadCount(id);
    }

    public int getReadCount(int id) {
        return repo.getReadCount(id);
    }
}
