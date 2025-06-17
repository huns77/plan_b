package com.choongang.univ.barrierfree.linku.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.choongang.univ.barrierfree.linku.dto.LinkuArticleDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuCommentDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuNoticeDto;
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

    // public List<Map<String, Object>> getArticleList() {

    //     //게시글, 작성자 정보를 저장할 리스트
    //     List<Map<String, Object>> dataList = new ArrayList<>();

    //     //DB에서 모든 게시글을 조회
    //     List<LinkuArticleDto> linkuArticleDtoList = linkuSqlMapper.findAll();

    //     for(LinkuArticleDto linkuArticleDto : linkuArticleDtoList) {
    //         Map<String, Object> map = new HashMap<>(); // HashMap에 게시글, 작성자정보 저장
    //         LinkuStudentDto linkuStudentDto = linkuSqlMapper.findStudentById(linkuArticleDto.getLinkuStudentId());
    //         int commentCount = linkuSqlMapper.getCommentCountByArticleId(linkuArticleDto.getId());
    //         int articleCount = linkuSqlMapper.getArticleLikeCountByArticleId(linkuArticleDto.getId());

    //         map.put("linkuStudentDto", linkuStudentDto);
    //         // System.out.println("ListstuDto : "+linkuStudentDto);
    //         map.put("linkuArticleDto", linkuArticleDto);
    //         map.put("commentCount", commentCount);
    //         map.put("articleCount", articleCount);
    //         dataList.add(map);

    //     }

    //     return dataList;
    // }

    public List<Map<String, Object>> getArticleListBySort(String sort) {
        List<LinkuArticleDto> articles;
        if ("oldest".equals(sort)) {
            //DB에서 모든 게시글을 조회(내림차순)
            articles = linkuSqlMapper.findAllAsc();
        } else {
            //DB에서 모든 게시글을 조회(오름차순)
            articles = linkuSqlMapper.findAll();
        }
        //게시글, 작성자 정보를 저장할 리스트
        List<Map<String, Object>> dataList = new ArrayList<>();

        for(LinkuArticleDto linkuArticleDto : articles) {
            Map<String, Object> map = new HashMap<>();
            LinkuStudentDto linkuStudentDto = linkuSqlMapper.findStudentById(linkuArticleDto.getLinkuStudentId());
            int commentCount = linkuSqlMapper.getCommentCountByArticleId(linkuArticleDto.getId());
            int articleCount = linkuSqlMapper.getArticleLikeCountByArticleId(linkuArticleDto.getId());

            map.put("linkuStudentDto", linkuStudentDto);
            map.put("linkuArticleDto", linkuArticleDto);
            map.put("commentCount", commentCount);
            map.put("articleCount", articleCount);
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

    public void deleteArticle(int id) {
        linkuSqlMapper.deleteArticleById(id);
    }

    public void updateArticle(LinkuArticleDto linkuArticleDto) {
        linkuSqlMapper.updateArticleById(linkuArticleDto);
    }

    public void getInsertArticleLike(int linkuStudentId, int articleId) {

        linkuSqlMapper.insertArticleLike(linkuStudentId, articleId);

    }

    public int getArticleLikeCount(int articleId) {

        return linkuSqlMapper.selectArticleLikeCount(articleId);
    }

    public boolean insertArticleLikeIfNotExists(int linkuStudentId, int articleId) {
        int count = linkuSqlMapper.isArticleLikedByStudent(linkuStudentId, articleId);
        if (count == 0) {
            linkuSqlMapper.insertArticleLike(linkuStudentId, articleId);
            return true; // 성공적으로 좋아요 등록됨
        } else {
            return false; // 이미 눌렀음
        }
    }

    public void writeComment(LinkuCommentDto linkuCommentDto) {
        
        linkuSqlMapper.insertComment(linkuCommentDto);

    }

    public List<Map<String, Object>> getLinkuCommentListByArticleId(int articleId) {
        // 댓글 정보를 저장할 리스트
        List<Map<String, Object>> dataList = new ArrayList<>();
        //DB에서 모든 댓글을 조회
        List<LinkuCommentDto> linkuCommentDtoList = linkuSqlMapper.findCommentByArticleId(articleId);

        for(LinkuCommentDto linkuCommentDto : linkuCommentDtoList) {
            Map<String, Object> map = new HashMap<>();
            LinkuStudentDto linkuStudentDto = linkuSqlMapper.findStudentById(linkuCommentDto.getLinkuStudentId());
            map.put("linkuCommentDto", linkuCommentDto);
            map.put("linkuStudentDto", linkuStudentDto);
            dataList.add(map);
        }
    
        return dataList;    
    }

    public String getNicknameByStudentId(int dsStudentId) {
        return linkuSqlMapper.selectNicknameByUserId(dsStudentId);
    }

    public LinkuStudentDto getByDsStudentId(int dsStudentId) {

        LinkuStudentDto linkuStudentInfo = linkuSqlMapper.findStudentByDsStudentId(dsStudentId);

        return linkuStudentInfo;
    }

    public void deleteComment(int id) {
        linkuSqlMapper.deleteCommentById(id);
    }

    public List<LinkuArticleDto> findAllArticlesBySort(String sort) {
        if ("oldest".equals(sort)) {
            return linkuSqlMapper.findAllAsc();
        } else {
            return linkuSqlMapper.findAll();
        }
    }

    public List<Map<String, Object>> getArticleListByStudentId(int studentId, String sort) {
        List<LinkuArticleDto> articleList = linkuSqlMapper.findArticlesByStudentId(studentId);
        // 댓글수, 좋아요수 맵에 추가해서 반환 (기존 로직과 동일)
        List<LinkuArticleDto> articles = articleList;
        if ("oldest".equals(sort)) {
            // 오래된 순 정렬
        articleList.sort(Comparator.comparing(LinkuArticleDto::getId));
        } else {
            // 최신순 (기본)
        articleList.sort(Comparator.comparing(LinkuArticleDto::getId).reversed());
        }
        //게시글, 작성자 정보를 저장할 리스트
        List<Map<String, Object>> dataList = new ArrayList<>();

        for(LinkuArticleDto linkuArticleDto : articles) {
            Map<String, Object> map = new HashMap<>();
            LinkuStudentDto linkuStudentDto = linkuSqlMapper.findStudentById(linkuArticleDto.getLinkuStudentId());
            int commentCount = linkuSqlMapper.getCommentCountByArticleId(linkuArticleDto.getId());
            int articleCount = linkuSqlMapper.getArticleLikeCountByArticleId(linkuArticleDto.getId());

            map.put("linkuStudentDto", linkuStudentDto);
            map.put("linkuArticleDto", linkuArticleDto);
            map.put("commentCount", commentCount);
            map.put("articleCount", articleCount);
            dataList.add(map);
        }

        return dataList;
        }

        public List<Map<String, Object>> getLikedArticlesByStudentId(int studentId) {
            List<LinkuArticleDto> likedArticles = linkuSqlMapper.findLikedArticlesByStudentId(studentId);
        
            List<Map<String, Object>> dataList = new ArrayList<>();
        
            for (LinkuArticleDto article : likedArticles) {
                Map<String, Object> map = new HashMap<>();
                LinkuStudentDto student = linkuSqlMapper.findStudentById(article.getLinkuStudentId());
                int commentCount = linkuSqlMapper.getCommentCountByArticleId(article.getId());
                int articleCount = linkuSqlMapper.getArticleLikeCountByArticleId(article.getId());
        
                map.put("linkuStudentDto", student);
                map.put("linkuArticleDto", article);
                map.put("commentCount", commentCount);
                map.put("articleCount", articleCount);
        
                dataList.add(map);
            }
        
            return dataList;
        }

        public List<LinkuArticleDto> getTop3PopularArticlesByLikes() {
            return linkuSqlMapper.findTop3PopularArticlesByLikes();
        }

        // 전체 게시글 수 반환
        public int getTotalArticleCount() {
            return linkuSqlMapper.getTotalArticleCount();
        }

        // 페이징 처리된 게시글 목록 반환
        public List<Map<String, Object>> getArticleListByPaging(int page, int pageSize) {
            int offset = (page - 1) * pageSize;

            List<LinkuArticleDto> articles = linkuSqlMapper.findArticlesByPaging(offset, pageSize);

            List<Map<String, Object>> dataListP = new ArrayList<>();

            for (LinkuArticleDto linkuArticleDto : articles) {
                Map<String, Object> map = new HashMap<>();
                LinkuStudentDto linkuStudentDto = linkuSqlMapper.findStudentById(linkuArticleDto.getLinkuStudentId());
                int commentCount = linkuSqlMapper.getCommentCountByArticleId(linkuArticleDto.getId());
                int articleCount = linkuSqlMapper.getArticleLikeCountByArticleId(linkuArticleDto.getId());

                map.put("linkuStudentDto", linkuStudentDto);
                map.put("linkuArticleDto", linkuArticleDto);
                map.put("commentCount", commentCount);
                map.put("articleCount", articleCount);

                dataListP.add(map);
            }

            return dataListP;
        }

        public void registerLinkuNotice(LinkuNoticeDto noticeDto) {
            linkuSqlMapper.insertLinkuNotice(noticeDto);
        }

        public List<LinkuNoticeDto> getAllLinkuNotices() {
            return linkuSqlMapper.findAllLinkuNotices();
        }

        public LinkuNoticeDto getNoticeById(int id) {
            return linkuSqlMapper.findNoticeById(id);
        }

        public void NoticeReadCount (int id) {
            linkuSqlMapper.increaseNoticeReadCount(id);
        }

        public List<Map<String, Object>> getArticlesByCategoryPaging(int categoryId, int page, int pageSize, String sort) {
    int offset = (page - 1) * pageSize;

    List<LinkuArticleDto> articles = linkuSqlMapper.findArticlesByCategoryPaging(categoryId, offset, pageSize, sort);

    List<Map<String, Object>> dataList = new ArrayList<>();
    for (LinkuArticleDto article : articles) {
        Map<String, Object> map = new HashMap<>();
        LinkuStudentDto student = linkuSqlMapper.findStudentById(article.getLinkuStudentId());
        int commentCount = linkuSqlMapper.getCommentCountByArticleId(article.getId());
        int articleCount = linkuSqlMapper.getArticleLikeCountByArticleId(article.getId());

        map.put("linkuStudentDto", student);
        map.put("linkuArticleDto", article);
        map.put("commentCount", commentCount);
        map.put("articleCount", articleCount);
        dataList.add(map);
    }
    return dataList;
}

public List<Map<String, Object>> getTop3PopularArticlesByCategory(int categoryId) {
    List<LinkuArticleDto> topArticles = linkuSqlMapper.findTop3PopularArticlesByCategory(categoryId);
    List<Map<String, Object>> dataList = new ArrayList<>();
    for (LinkuArticleDto article : topArticles) {
        Map<String, Object> map = new HashMap<>();
        LinkuStudentDto student = linkuSqlMapper.findStudentById(article.getLinkuStudentId());
        int commentCount = linkuSqlMapper.getCommentCountByArticleId(article.getId());
        int articleCount = linkuSqlMapper.getArticleLikeCountByArticleId(article.getId());

        map.put("linkuStudentDto", student);
        map.put("linkuArticleDto", article);
        map.put("commentCount", commentCount);
        map.put("articleCount", articleCount);
        dataList.add(map);
    }
    return dataList;
}

public int getTotalArticleCountByCategory(int categoryId) {
    return linkuSqlMapper.getTotalArticleCountByCategory(categoryId);
}





        

}

    






