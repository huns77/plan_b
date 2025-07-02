package com.choongang.univ.barrierfree.linku.service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.choongang.univ.barrierfree.linku.dto.LinkuArticleDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuCategoryDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuCommentDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuFileArticleDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuNoticeDto;
import com.choongang.univ.barrierfree.linku.dto.LinkuStudentDto;
import com.choongang.univ.barrierfree.linku.mapper.LinkuSqlMapper;
import com.choongang.univ.barrierfree.register.dto.BfRegisterDisabilityInfoDto;
import com.choongang.univ.barrierfree.register.mapper.BarrierfreeRegisterSqlMapper;
import com.choongang.univ.portal.dto.StudentDto;

import jakarta.servlet.http.HttpSession;
import net.coobird.thumbnailator.Thumbnails;

@Service
public class LinkuServiceImpl {

    // 파일 업로드
    @Autowired
    @Qualifier("fileRootPath")
    private String fileRootPath;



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

    // public List<Map<String, Object>> getArticleListBySort(String sort, String searchOption, String searchWord) {
    //     List<LinkuArticleDto> articles;
    //     if ("oldest".equals(sort)) {
    //         //DB에서 모든 게시글을 조회(내림차순)
    //         articles = linkuSqlMapper.findAllAsc();
    //     } else {
    //         //DB에서 모든 게시글을 조회(오름차순)
    //         articles = linkuSqlMapper.findAll(searchOption, searchWord);
    //     }
    //     //게시글, 작성자 정보를 저장할 리스트
    //     List<Map<String, Object>> dataList = new ArrayList<>();

    //     for(LinkuArticleDto linkuArticleDto : articles) {
    //         Map<String, Object> map = new HashMap<>();
    //         LinkuStudentDto linkuStudentDto = linkuSqlMapper.findStudentById(linkuArticleDto.getLinkuStudentId());
    //         if (linkuStudentDto == null) {
    //             linkuStudentDto = new LinkuStudentDto();
    //             linkuStudentDto.setNickname("알수없음"); // 기본값
    //         }
    //         int commentCount = linkuSqlMapper.getCommentCountByArticleId(linkuArticleDto.getId());
    //         int articleCount = linkuSqlMapper.getArticleLikeCountByArticleId(linkuArticleDto.getId());
    //         LinkuCategoryDto linkuCategoryDto = linkuSqlMapper.findCategoryById(linkuArticleDto.getId());

    //         map.put("linkuStudentDto", linkuStudentDto);
    //         System.out.println("linkuStudentDto: " + linkuStudentDto);
    //         map.put("linkuArticleDto", linkuArticleDto);
    //         map.put("commentCount", commentCount);
    //         map.put("articleCount", articleCount);
    //         map.put("linkuCategoryDto", linkuCategoryDto);
    //         dataList.add(map);
    //     }

    //     return dataList;
    // }


    public Map<String, Object> getArticle(int id) {
        Map<String, Object> map = new HashMap<>();

        linkuSqlMapper.increaseReadCount(id);

        // 첨부 이미지 리스트도 같이 가져오기
        List<LinkuFileArticleDto> fileList = linkuSqlMapper.getLinkuFileArticleByArticleId(id);

        LinkuArticleDto linkuArticleDto = linkuSqlMapper.findLinkuArticleDto(id);
        LinkuStudentDto linkuStudentDto = linkuSqlMapper.findStudentById(linkuArticleDto.getLinkuStudentId());
        LinkuCategoryDto linkuCategoryDto = linkuSqlMapper.findCategoryById(linkuArticleDto.getCategoryId());
        map.put("linkuArticleDto", linkuArticleDto);
        map.put("linkuStudentDto", linkuStudentDto);
        map.put("fileList", fileList);
        map.put("linkuCategoryDto", linkuCategoryDto);
        

        return map;
    }

    public void deleteArticle(int id) {
        linkuSqlMapper.deleteArticleById(id);
    }

    public void updateArticle(LinkuArticleDto linkuArticleDto) {
        linkuSqlMapper.updateArticleById(linkuArticleDto);
    }

    public void deleteFilesByArticleId(int articleId) {
        linkuSqlMapper.deleteFilesByArticleId(articleId);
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
            linkuSqlMapper.deleteArticleLike(linkuStudentId, articleId);
            return false; // 좋아요 취소
        }
    }

    public int getIsArticleLikedByStudent(int linkuStudentId, int articleId) {
        return linkuSqlMapper.isArticleLikedByStudent(linkuStudentId, articleId);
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
            // Use dsStudentId to fetch the nickname for the comment
            LinkuStudentDto linkuStudentDto = linkuSqlMapper.findStudentByDsStudentId(linkuCommentDto.getDsStudentId());
            if (linkuStudentDto == null) {
                linkuStudentDto = new LinkuStudentDto();
                linkuStudentDto.setNickname("알수없음");
                System.out.println("댓글 ds_student_id:" + linkuCommentDto.getDsStudentId());
            }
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

    // 댓글 수정
    public void updateComment(LinkuCommentDto linkuCommentDto) {
        linkuSqlMapper.updateComment(linkuCommentDto);
    }

    // 특정 댓글 조회
    public LinkuCommentDto getCommentById(int id) {
        return linkuSqlMapper.findCommentById(id);
    }
    

    // public List<LinkuArticleDto> findAllArticlesBySort(String sort, String searchOption, String searchWord) {
    //     if ("oldest".equals(sort)) {
    //         return linkuSqlMapper.findAllAsc();
    //     } else {
    //         return linkuSqlMapper.findAll(searchOption, searchWord);
    //     }
    // }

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

        public List<Map<String, Object>> getTop3PopularArticlesByLikes() {
            List<LinkuArticleDto> topArticles = linkuSqlMapper.findTop3PopularArticlesByLikes();
            List<Map<String, Object>> dataList = new ArrayList<>();
            for (LinkuArticleDto article : topArticles) {
                Map<String, Object> map = new HashMap<>();
                LinkuStudentDto student = linkuSqlMapper.findStudentById(article.getLinkuStudentId());
                int commentCount = linkuSqlMapper.getCommentCountByArticleId(article.getId());
                int articleCount = linkuSqlMapper.getArticleLikeCountByArticleId(article.getId());
                LinkuCategoryDto linkuCategoryDto = linkuSqlMapper.findCategoryById(article.getCategoryId());

                map.put("linkuStudentDto", student);
                map.put("linkuArticleDto", article);
                map.put("commentCount", commentCount);
                map.put("articleCount", articleCount);
                map.put("linkuCategoryDto", linkuCategoryDto);
                dataList.add(map);
            }
            return dataList;
        }

        // 전체 게시글 수 반환
        public int getTotalArticleCount(String searchOption, String searchWord) {
            return linkuSqlMapper.getTotalArticleCount(searchOption, searchWord);
        }
        

        // 페이징 처리된 게시글 목록 반환
       public List<Map<String, Object>> getArticleListByPaging(int page, int pageSize, String sort, String searchOption, String searchWord) {
            int offset = (page - 1) * pageSize;
            List<LinkuArticleDto> articles = linkuSqlMapper.findArticlesByPaging(offset, pageSize, sort, searchOption, searchWord);

                // if ("oldest".equals(sort)) {
                //     articles = linkuSqlMapper.findAllAsc();
                // } else {
                //     articles = linkuSqlMapper.findArticlesByPaging(offset, pageSize, searchOption, searchWord);
                // }

            List<Map<String, Object>> dataList = new ArrayList<>();
                for (LinkuArticleDto linkuArticleDto : articles) {
                    Map<String, Object> map = new HashMap<>();
                    LinkuStudentDto linkuStudentDto = linkuSqlMapper.findStudentById(linkuArticleDto.getLinkuStudentId());
                    int commentCount = linkuSqlMapper.getCommentCountByArticleId(linkuArticleDto.getId());
                    int articleCount = linkuSqlMapper.getArticleLikeCountByArticleId(linkuArticleDto.getId());
                    LinkuCategoryDto linkuCategoryDto = linkuSqlMapper.findCategoryById(linkuArticleDto.getCategoryId());
            

                map.put("linkuStudentDto", linkuStudentDto);
                map.put("linkuArticleDto", linkuArticleDto);
                map.put("commentCount", commentCount);
                map.put("articleCount", articleCount);
                map.put("linkuCategoryDto", linkuCategoryDto);

                dataList.add(map);
            }
            return dataList;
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

        public List<LinkuNoticeDto> findAllLinkuNoticesAsc() {
            return linkuSqlMapper.findAllLinkuNoticesAsc();
        }

        public void deleteNotice(int id) {
            linkuSqlMapper.deleteNoticeById(id);
        }

        public void updateNotice(LinkuNoticeDto linkuNoticeDto) {
            linkuSqlMapper.updateNoticeById(linkuNoticeDto);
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
                LinkuCategoryDto linkuCategoryDto = linkuSqlMapper.findCategoryById(article.getCategoryId());

                map.put("linkuStudentDto", student);
                map.put("linkuArticleDto", article);
                map.put("commentCount", commentCount);
                map.put("articleCount", articleCount);
                map.put("linkuCategoryDto", linkuCategoryDto);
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
            LinkuCategoryDto linkuCategoryDto = linkuSqlMapper.findCategoryById(article.getCategoryId());

            map.put("linkuStudentDto", student);
            map.put("linkuArticleDto", article);
            map.put("commentCount", commentCount);
            map.put("articleCount", articleCount);
            map.put("linkuCategoryDto", linkuCategoryDto);
            dataList.add(map);
    }
    return dataList;
    }

    public int getTotalArticleCountByCategory(int categoryId) {
        return linkuSqlMapper.getTotalArticleCountByCategory(categoryId);
    }

    public List<LinkuCategoryDto> getAllCategories() {
        return linkuSqlMapper.selectAllCategory();
    }

    public Map<String, String> saveImageWithThumbnail(MultipartFile uploadFile) {

        String originalFilename = uploadFile.getOriginalFilename();
    
        String uuid = UUID.randomUUID().toString();
        long currentTime = System.currentTimeMillis();
        String filename = uuid + "_" + currentTime;
    
        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        filename += ext;
    
        // 저장 경로 : 원본
        String todayPath = new SimpleDateFormat("yyyy/MM/dd/").format(new Date());
        String saveDirPath = fileRootPath + todayPath;
    
        File saveDir = new File(saveDirPath);
        if (!saveDir.exists()) {
            saveDir.mkdirs();
        }
    
        // 원본 저장
        String originalFullPath = saveDirPath + filename;
    
        try {
            ByteArrayInputStream inputStream = new ByteArrayInputStream(uploadFile.getBytes());
            Thumbnails.of(inputStream)
                      .scale(1.0)
                      .toFile(originalFullPath);
    
            // 썸네일 저장 경로: 별도 폴더
            String thumbDirPath = saveDirPath + "thumb/";
            File thumbDir = new File(thumbDirPath);
            if (!thumbDir.exists()) {
                thumbDir.mkdirs();
            }
    
            String thumbFullPath = thumbDirPath + filename;
    
            ByteArrayInputStream thumbInputStream = new ByteArrayInputStream(uploadFile.getBytes());
            Thumbnails.of(thumbInputStream)
                      .size(200, 200)  // 썸네일 크기 조절 예시
                      .toFile(thumbFullPath);
    
            // ✅ 원본 경로, 썸네일 경로 반환 (DB 저장용 상대경로)
            Map<String, String> resultMap = new HashMap<>();
            resultMap.put("original", todayPath + filename);
            resultMap.put("thumb", todayPath + "thumb/" + filename);
    
            return resultMap;
    
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("파일 업로드 실패!");
        }
    }

    public void saveLinkuFileArticle(LinkuFileArticleDto fileArticleDto) {
        linkuSqlMapper.insertLinkuFileArticle(fileArticleDto);
    }

    public List<Map<String, Object>> getMyFavoritesArticles(HttpSession session, int page, int pageSize, String sort) {

        // 세션에서 LinkuStudentDto 먼저 꺼내기
        LinkuStudentDto linkuStudentInfo = (LinkuStudentDto) session.getAttribute("linkuStudentInfo");
        // 없으면 StudentDto 로 다시 찾아서 세션에 세팅
        if (linkuStudentInfo == null) {
            StudentDto studentDto = (StudentDto) session.getAttribute("studentLoginInfo");
            if (studentDto != null) {
                linkuStudentInfo = getByDsStudentId(studentDto.getId());
                session.setAttribute("linkuStudentInfo", linkuStudentInfo);
            }
        }
        System.out.println("linkuStudentInfo: " + linkuStudentInfo);
        if (linkuStudentInfo == null) {
            return new ArrayList<>(); // 로그인 안된 경우
        }

        //  핵심: dsStudentId 를 사용해야 함
        int dsStudentId = linkuStudentInfo.getDsStudentId();

        int offset = (page - 1) * pageSize;
        Map<String, Object> param = new HashMap<>();
        param.put("studentId", dsStudentId);
        param.put("offset", offset);
        param.put("pageSize", pageSize);
        param.put("sort", sort);
        List<LinkuArticleDto> likedArticles = linkuSqlMapper.findLikedArticlesByStudentIdPaging(dsStudentId, offset, pageSize, sort);
        // if ("oldest".equals(sort)) {
        //     likedArticles.sort(Comparator.comparing(LinkuArticleDto::getId)); // id 기준 오래된 순
        // } else {
        //     likedArticles.sort(Comparator.comparing(LinkuArticleDto::getId).reversed()); // 최신순 (기본)
        // }
        List<Map<String, Object>> dataList = new ArrayList<>();

        for (LinkuArticleDto article : likedArticles) {
            Map<String, Object> map = new HashMap<>();
            LinkuStudentDto student = linkuSqlMapper.findStudentById(article.getLinkuStudentId());
            int commentCount = linkuSqlMapper.getCommentCountByArticleId(article.getId());
            int articleCount = linkuSqlMapper.getArticleLikeCountByArticleId(article.getId());
            LinkuCategoryDto linkuCategoryDto = linkuSqlMapper.findCategoryById(article.getCategoryId());

            map.put("linkuStudentDto", student);
            map.put("linkuArticleDto", article);
            map.put("commentCount", commentCount);
            map.put("articleCount", articleCount);
            map.put("linkuCategoryDto", linkuCategoryDto);

            dataList.add(map);
        }
        return dataList;
    }

    public int getTotalMyFavoritesCount(int studentId) {
        return linkuSqlMapper.getTotalLikedArticlesCountByStudentId(studentId);
    }


    public List<LinkuFileArticleDto> getAllLinkuPictures() {
        return linkuSqlMapper.selectAllLinkuPictures();
    }

    public int getTotalLinkuPicturesCount() {
        return linkuSqlMapper.getTotalLinkuPicturesCount();
    }

    public List<LinkuFileArticleDto> getLinkuPicturesByPaging(int page, int pageSize, String sort, String searchOption, String searchWord) {
        int offset = (page - 1) * pageSize;
        return linkuSqlMapper.selectLinkuPicturesByPaging(offset, pageSize);
    }

    public List<Map<String, Object>> getLinkuPictureListWithMeta(int page, int pageSize, String sort) {
        int offset = (page - 1) * pageSize;
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("offset", offset);
        paramMap.put("pageSize", pageSize);
        paramMap.put("sort", sort);
        return linkuSqlMapper.getFileArticleWithMetaByPaging(paramMap);
    }

    // 내 글 전체 수 반환
    public int getTotalMyArticlesCount(int studentId) {
        return linkuSqlMapper.findArticlesByStudentId(studentId).size();
    }

    // 내 글 페이징 + 정렬
    public List<Map<String, Object>> getMyArticlesByPaging(int studentId, int page, int pageSize, String sort) {
        int offset = (page - 1) * pageSize;
        List<LinkuArticleDto> articles;
        if ("oldest".equals(sort)) {
            articles = linkuSqlMapper.findArticlesByStudentId(studentId);
            articles.sort(Comparator.comparing(LinkuArticleDto::getId));
        } else {
            articles = linkuSqlMapper.findArticlesByStudentId(studentId);
            articles.sort(Comparator.comparing(LinkuArticleDto::getId).reversed());
        }
        // 페이징
        int fromIndex = Math.min(offset, articles.size());
        int toIndex = Math.min(offset + pageSize, articles.size());
        List<LinkuArticleDto> pagedArticles = articles.subList(fromIndex, toIndex);

        List<Map<String, Object>> dataList = new ArrayList<>();
        for (LinkuArticleDto linkuArticleDto : pagedArticles) {
            Map<String, Object> map = new HashMap<>();
            LinkuStudentDto linkuStudentDto = linkuSqlMapper.findStudentById(linkuArticleDto.getLinkuStudentId());
            int commentCount = linkuSqlMapper.getCommentCountByArticleId(linkuArticleDto.getId());
            int articleCount = linkuSqlMapper.getArticleLikeCountByArticleId(linkuArticleDto.getId());
            LinkuCategoryDto linkuCategoryDto = linkuSqlMapper.findCategoryById(linkuArticleDto.getCategoryId());
            map.put("linkuStudentDto", linkuStudentDto);
            map.put("linkuArticleDto", linkuArticleDto);
            map.put("commentCount", commentCount);
            map.put("articleCount", articleCount);
            map.put("linkuCategoryDto", linkuCategoryDto);
            dataList.add(map);
        }
        return dataList;
    }

    // 특정 학생이 작성한 글 수 반환
    public int getMyArticleCount(int studentId) {
        return linkuSqlMapper.getMyArticleCount(studentId);
    }

    // 특정 학생이 작성한 댓글 수 반환
    public int getMyCommentCount(int studentId) {
        return linkuSqlMapper.getMyCommentCount(studentId);
    }

    // 특정 학생이 찜한 글 수 반환
    public int getMyFavoriteCount(int studentId) {
        return linkuSqlMapper.getMyFavoriteCount(studentId);
    }

    

}

    






